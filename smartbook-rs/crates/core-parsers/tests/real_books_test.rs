//! Integration tests exercising large realistic `.fb2`, `.fb2.zip`, `.epub`, `.sb2`, and `.txt` books.

use core_model::{BookFormat, CoreError};
use core_parsers::load_book_from_bytes;
use std::io::{Cursor, Write};
use zip::write::SimpleFileOptions;
use zip::ZipWriter;

fn build_large_fb2_xml(chapter_count: usize, paras_per_chapter: usize) -> String {
    let mut xml = String::from(
        r##"<?xml version="1.0" encoding="windows-1251"?>
<FictionBook xmlns="http://www.gribuser.ru/xml/fictionbook/2.0" xmlns:l="http://www.w3.org/1999/xlink">
  <description>
    <title-info>
      <author><first-name>Іван</first-name><last-name>Франко</last-name></author>
      <book-title>Велика книга &mdash; тест</book-title>
      <coverpage><image l:href="#cover.png"/></coverpage>
      <lang>uk</lang>
    </title-info>
  </description>
  <body>
"##,
    );

    for ch in 0..chapter_count {
        xml.push_str(&format!(
            "    <section><title><p>Розділ {}</p></title>\n",
            ch + 1
        ));
        xml.push_str(
            "      <section><title><p>Підрозділ A</p></title><p>Вкладений абзац із <strong>жирним</strong> текстом&nbsp;та &laquo;лапками&raquo;.</p></section>\n",
        );
        for p in 0..paras_per_chapter {
            xml.push_str(&format!(
                "      <p>Абзац номер {p} у розділі {ch} містить достатньо слів для повноцінного тестування токенізації та парсингу.</p>\n"
            ));
        }
        if ch == 0 {
            xml.push_str("      <image l:href=\"#plate1.png\"/>\n");
        }
        xml.push_str("    </section>\n");
    }

    xml.push_str(
        r#"  </body>
  <binary id="cover.png" content-type="image/png">iVBORw0KGgo=</binary>
  <binary id="plate1.png" content-type="image/png">iVBORw0KGgo=</binary>
</FictionBook>"#,
    );
    xml
}

#[test]
fn parses_large_windows1251_fb2_and_fb2_zip() {
    let xml = build_large_fb2_xml(12, 45);
    let (cp1251_bytes, _, had_errors) = encoding_rs::WINDOWS_1251.encode(&xml);
    assert!(!had_errors);

    let doc = load_book_from_bytes("big_book.fb2", &cp1251_bytes, "uk").expect("large cp1251 fb2");
    assert_eq!(doc.format, BookFormat::Fb2);
    assert_eq!(doc.title, "Велика книга — тест");
    assert_eq!(doc.author, "Іван Франко");
    assert_eq!(doc.chapters.len(), 12);
    assert_eq!(doc.chapters[0].sub_chapters.len(), 1);
    assert_eq!(
        doc.chapters[0].sub_chapters[0].paragraphs[0].original,
        "Вкладений абзац із жирним текстом та «лапками»."
    );
    assert_eq!(doc.media.len(), 2);
    assert!(doc.cover_bytes.is_some());

    let total_words: usize = doc
        .chapters
        .iter()
        .flat_map(|c| c.paragraphs.iter())
        .map(|p| p.words.len())
        .sum();
    assert!(
        total_words > 5000,
        "expected >5000 words, got {total_words}"
    );

    // Wrap the exact same CP1251 FB2 inside a .fb2.zip archive
    let mut zip_buf = Cursor::new(Vec::new());
    {
        let mut zw = ZipWriter::new(&mut zip_buf);
        zw.start_file("nested/big_book.fb2", SimpleFileOptions::default())
            .unwrap();
        zw.write_all(&cp1251_bytes).unwrap();
        zw.finish().unwrap();
    }
    let zip_doc = load_book_from_bytes("big_book.fb2.zip", zip_buf.get_ref(), "uk")
        .expect("large cp1251 fb2.zip");
    assert_eq!(zip_doc.chapters.len(), 12);
    assert_eq!(zip_doc.title, "Велика книга — тест");
}

#[test]
fn parses_large_multi_chapter_epub_with_ncx_and_images() {
    let mut zip_buf = Cursor::new(Vec::new());
    {
        let mut zw = ZipWriter::new(&mut zip_buf);
        let opts = SimpleFileOptions::default();

        zw.start_file("META-INF/container.xml", opts).unwrap();
        zw.write_all(
            br#"<?xml version="1.0"?><container version="1.0" xmlns="urn:oasis:names:tc:opendocument:xmlns:container"><rootfiles><rootfile full-path="OPS/package.opf" media-type="application/oebps-package+xml"/></rootfiles></container>"#,
        ).unwrap();

        let mut manifest_xml = String::from(
            r#"<item id="ncx" href="toc.ncx" media-type="application/x-dtbncx+xml"/><item id="cov" href="Images/cover.png" media-type="image/png" properties="cover-image"/>"#,
        );
        let mut spine_xml = String::new();
        let mut ncx_points = String::new();

        for ch in 0..15 {
            let id = format!("ch{ch}");
            let href = format!("Text/part%20{ch}.xhtml");
            let entry_name = format!("OPS/Text/part {ch}.xhtml");
            manifest_xml.push_str(&format!(
                r#"<item id="{id}" href="{href}" media-type="application/xhtml+xml"/>"#
            ));
            spine_xml.push_str(&format!(r#"<itemref idref="{id}"/>"#));
            ncx_points.push_str(&format!(
                r#"<navPoint id="np{ch}"><navLabel><text>Book Chapter {}</text></navLabel><content src="{href}#start"/></navPoint>"#,
                ch + 1
            ));

            let mut xhtml = String::from("<html><body>");
            if ch == 0 {
                xhtml.push_str(r#"<img src="../Images/cover.png"/>"#);
            }
            for p in 0..30 {
                xhtml.push_str(&format!(
                    "<p>Chapter {ch} paragraph {p} explores maritime navigation across stormy oceans.</p>"
                ));
            }
            xhtml.push_str("</body></html>");

            zw.start_file(&entry_name, opts).unwrap();
            zw.write_all(xhtml.as_bytes()).unwrap();
        }

        zw.start_file("OPS/package.opf", opts).unwrap();
        zw.write_all(
            format!(
                r#"<package><metadata><dc:title>Large Maritime EPUB</dc:title><dc:creator>J. Conrad</dc:creator><dc:language>en-GB</dc:language></metadata><manifest>{manifest_xml}</manifest><spine toc="ncx">{spine_xml}</spine></package>"#
            )
            .as_bytes(),
        ).unwrap();

        zw.start_file("OPS/toc.ncx", opts).unwrap();
        zw.write_all(format!("<ncx><navMap>{ncx_points}</navMap></ncx>").as_bytes())
            .unwrap();

        zw.start_file("OPS/Images/cover.png", opts).unwrap();
        zw.write_all(b"\x89PNG\r\n\x1a\n").unwrap();
        zw.finish().unwrap();
    }

    let doc = load_book_from_bytes("maritime.epub", zip_buf.get_ref(), "en").expect("large epub");
    assert_eq!(doc.format, BookFormat::Epub);
    assert_eq!(doc.chapters.len(), 15);
    assert_eq!(doc.chapters[0].title, "Book Chapter 1");
    assert_eq!(doc.chapters[14].title, "Book Chapter 15");
    assert!(doc.cover_bytes.is_some());
    assert_eq!(doc.media.len(), 1);
    assert_eq!(
        doc.chapters[0].paragraphs[0].image_ref.as_deref(),
        Some("OPS/Images/cover.png")
    );
}

#[test]
fn parses_large_sb2_with_multiple_sbt_layers_and_rejects_zip_slip() {
    let mut zip_buf = Cursor::new(Vec::new());
    {
        let mut zw = ZipWriter::new(&mut zip_buf);
        let opts = SimpleFileOptions::default();

        let mut raw_chapters = Vec::new();
        let mut uk_chapters = Vec::new();
        for ch in 0..8 {
            let mut paras = Vec::new();
            let mut tr_paras = Vec::new();
            for p in 0..25 {
                paras.push(format!(
                    r#"{{"en":"Sentence {p} in chapter {ch} speaks of distant stars.","img":"img/star.png"}}"#
                ));
                tr_paras.push(format!(
                    r#"{{"ru":"Речення {p} у розділі {ch} розповідає про далекі зорі."}}"#
                ));
            }
            raw_chapters.push(format!(
                r#"{{"chapterName":"{}#Cosmos {}","paragraphs":[{}]}}"#,
                ch + 1,
                ch + 1,
                paras.join(",")
            ));
            uk_chapters.push(format!(r#"{{"paragraphs":[{}]}}"#, tr_paras.join(",")));
        }

        let sb_json = format!(
            r#"{{"name":"Cosmos SB2","author":"A. Astronomer","direction":"en-uk","chapters":[{}]}}"#,
            raw_chapters.join(",")
        );
        let uk_sbt = format!(r#"{{"chapters":[{}]}}"#, uk_chapters.join(","));

        zw.start_file("cosmos.sb", opts).unwrap();
        zw.write_all(sb_json.as_bytes()).unwrap();
        zw.start_file("sbt/uk.sbt", opts).unwrap();
        zw.write_all(uk_sbt.as_bytes()).unwrap();
        zw.start_file("sbt/de.sbt", opts).unwrap();
        zw.write_all(br#"{"chapters":[]}"#).unwrap();
        zw.start_file("img/star.png", opts).unwrap();
        zw.write_all(b"\x89PNG\r\n\x1a\n").unwrap();
        zw.finish().unwrap();
    }

    let doc = load_book_from_bytes("cosmos.sb2", zip_buf.get_ref(), "en").expect("large sb2");
    assert_eq!(doc.format, BookFormat::Sb2);
    assert!(doc.is_parallel);
    assert_eq!(doc.target_lang, "uk");
    assert_eq!(doc.chapters.len(), 8);
    assert_eq!(doc.media.len(), 1);
    assert_eq!(
        doc.chapters[7].paragraphs[24].translation.as_deref(),
        Some("Речення 24 у розділі 7 розповідає про далекі зорі.")
    );

    // Verify Zip-Slip protection rejects malicious archive entries
    let mut bad_zip = Cursor::new(Vec::new());
    {
        let mut zw = ZipWriter::new(&mut bad_zip);
        zw.start_file("../evil.sb", SimpleFileOptions::default())
            .unwrap();
        zw.write_all(b"{}").unwrap();
        zw.finish().unwrap();
    }
    let err = load_book_from_bytes("evil.sb2", bad_zip.get_ref(), "en").unwrap_err();
    assert!(matches!(err, CoreError::UnsafeArchivePath(_)));
}
