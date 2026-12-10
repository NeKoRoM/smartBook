//! Streaming FictionBook 2 (.fb2 / .fb2.zip) parser with entity, inline tag, and media support.

use crate::txt_parser::decode_xml_bytes;
use crate::zip_guard::validate_archive_entry_path;
use core_model::{BookDocument, BookFormat, Chapter, CoreError, CoreResult, MediaAsset, Paragraph};
use core_text::tokenize_words;
use quick_xml::events::Event;
use quick_xml::Reader;
use std::io::{Cursor, Read};
use zip::ZipArchive;

struct SectionBuilder {
    title: String,
    paragraphs: Vec<Paragraph>,
    sub_chapters: Vec<Chapter>,
}

struct ActiveBinary {
    id: String,
    mime_type: Option<String>,
}

#[derive(Default)]
struct AuthorBuffer {
    first: String,
    middle: String,
    last: String,
}

impl AuthorBuffer {
    fn into_full_name(self) -> Option<String> {
        let joined = [self.first.trim(), self.middle.trim(), self.last.trim()]
            .into_iter()
            .filter(|s| !s.is_empty())
            .collect::<Vec<_>>()
            .join(" ");
        (!joined.is_empty()).then_some(joined)
    }
}

/// Parse `.fb2` XML or `.fb2.zip` archive into a `BookDocument`.
pub fn parse_fb2(filename: &str, bytes: &[u8]) -> CoreResult<BookDocument> {
    let xml_str = if filename.to_ascii_lowercase().ends_with(".zip") {
        extract_fb2_from_zip(bytes)?
    } else {
        decode_xml_bytes(bytes)
    };

    let mut reader = Reader::from_str(&xml_str);
    reader.config_mut().trim_text(false);

    let mut title = String::new();
    let mut authors: Vec<String> = Vec::new();
    let mut current_author: Option<AuthorBuffer> = None;
    let mut source_lang = String::from("en");

    let mut in_title_info = false;
    let mut in_coverpage = false;
    let mut in_body = false;
    let mut in_section_title = false;
    let mut in_paragraph = false;
    let mut active_binary: Option<ActiveBinary> = None;
    let mut cover_binary_id: Option<String> = None;
    let mut media: Vec<MediaAsset> = Vec::new();
    let mut current_tag = String::new();
    let mut text_buf = String::new();

    let mut section_stack: Vec<SectionBuilder> = Vec::new();
    let mut root_chapters: Vec<Chapter> = Vec::new();
    let mut buf = Vec::new();

    loop {
        match reader.read_event_into(&mut buf) {
            Ok(Event::Empty(e)) => {
                let name = local_tag_name(e.name().as_ref());
                if name == "image" {
                    if let Some(href) = extract_fb2_href(&e) {
                        if in_coverpage && cover_binary_id.is_none() {
                            cover_binary_id = Some(href);
                        } else if in_body && !in_section_title {
                            ensure_section(&mut section_stack);
                            push_image_paragraph(section_stack.last_mut(), href);
                        }
                    }
                }
            }
            Ok(Event::Start(e)) => {
                let name = local_tag_name(e.name().as_ref());
                current_tag = name.clone();
                match name.as_str() {
                    "title-info" => in_title_info = true,
                    "coverpage" if in_title_info => in_coverpage = true,
                    "image" => {
                        if let Some(href) = extract_fb2_href(&e) {
                            if in_coverpage && cover_binary_id.is_none() {
                                cover_binary_id = Some(href);
                            } else if in_body && !in_section_title {
                                ensure_section(&mut section_stack);
                                push_image_paragraph(section_stack.last_mut(), href);
                            }
                        }
                    }
                    "binary" => {
                        let mut id = None;
                        let mut mime_type = None;
                        for attr in e.attributes().flatten() {
                            match attr.key.as_ref() {
                                b"id" => {
                                    id = Some(String::from_utf8_lossy(&attr.value).into_owned());
                                }
                                b"content-type" => {
                                    mime_type =
                                        Some(String::from_utf8_lossy(&attr.value).into_owned());
                                }
                                _ => {}
                            }
                        }
                        if let Some(id) = id {
                            active_binary = Some(ActiveBinary { id, mime_type });
                            text_buf.clear();
                        }
                    }
                    "author" if in_title_info => {
                        current_author = Some(AuthorBuffer::default());
                    }
                    "body" => {
                        let is_notes = e.attributes().flatten().any(|attr| {
                            attr.key.as_ref() == b"name" && attr.value.as_ref() == b"notes"
                        });
                        if !is_notes {
                            in_body = true;
                        }
                    }
                    "section" if in_body => {
                        section_stack.push(SectionBuilder {
                            title: String::new(),
                            paragraphs: Vec::new(),
                            sub_chapters: Vec::new(),
                        });
                    }
                    "title" if in_body && !section_stack.is_empty() => {
                        in_section_title = true;
                        text_buf.clear();
                    }
                    "p" | "subtitle" | "v" | "text-author" if in_body && !in_section_title => {
                        ensure_section(&mut section_stack);
                        in_paragraph = true;
                        text_buf.clear();
                    }
                    _ => {}
                }
            }
            Ok(Event::Text(e)) => {
                let decoded =
                    std::str::from_utf8(e.as_ref()).map_err(|err| CoreError::InvalidFormat {
                        format: "fb2".to_string(),
                        message: err.to_string(),
                    })?;
                let txt = quick_xml::escape::unescape_with(decoded, resolve_fb2_entity)
                    .map_err(|err| CoreError::InvalidFormat {
                        format: "fb2".to_string(),
                        message: err.to_string(),
                    })?
                    .into_owned();
                append_fb2_text(
                    &txt,
                    in_title_info,
                    in_body,
                    in_section_title,
                    in_paragraph,
                    active_binary.is_some(),
                    &current_tag,
                    &mut title,
                    &mut source_lang,
                    &mut current_author,
                    &mut text_buf,
                );
            }
            Ok(Event::End(e)) => {
                let name = local_tag_name(e.name().as_ref());
                match name.as_str() {
                    "title-info" => in_title_info = false,
                    "coverpage" => in_coverpage = false,
                    "binary" => {
                        if let Some(bin) = active_binary.take() {
                            if let Some(decoded) = decode_base64_str(&text_buf) {
                                media.push(MediaAsset {
                                    id: bin.id,
                                    mime_type: bin.mime_type,
                                    bytes: decoded,
                                });
                            }
                            text_buf.clear();
                        }
                    }
                    "author" => {
                        if let Some(buf_author) = current_author.take() {
                            if let Some(full) = buf_author.into_full_name() {
                                authors.push(full);
                            }
                        }
                    }
                    "body" => {
                        while let Some(finished) = section_stack.pop() {
                            if let Some(parent) = section_stack.last_mut() {
                                parent
                                    .sub_chapters
                                    .push(build_chapter(String::new(), finished));
                            } else {
                                root_chapters.push(build_chapter(String::new(), finished));
                            }
                        }
                        in_body = false;
                    }
                    "title" if in_section_title => {
                        in_section_title = false;
                        if let Some(sec) = section_stack.last_mut() {
                            sec.title = collapse_whitespace(&text_buf);
                        }
                        text_buf.clear();
                    }
                    "p" | "subtitle" | "v" | "text-author" if in_body && !in_section_title => {
                        in_paragraph = false;
                        let cleaned = collapse_whitespace(&text_buf);
                        text_buf.clear();
                        if !cleaned.is_empty() {
                            if let Some(sec) = section_stack.last_mut() {
                                let idx = sec.paragraphs.len() as u32;
                                sec.paragraphs.push(Paragraph {
                                    index: idx,
                                    words: tokenize_words(&cleaned),
                                    original: cleaned,
                                    translation: None,
                                    image_ref: None,
                                    is_heading: name == "subtitle",
                                });
                            }
                        }
                    }
                    "section" if in_body => {
                        if let Some(finished) = section_stack.pop() {
                            if let Some(parent) = section_stack.last_mut() {
                                parent
                                    .sub_chapters
                                    .push(build_chapter(String::new(), finished));
                            } else {
                                root_chapters.push(build_chapter(String::new(), finished));
                            }
                        }
                    }
                    _ => {}
                }
                if matches!(
                    name.as_str(),
                    "book-title" | "lang" | "first-name" | "middle-name" | "last-name"
                ) {
                    current_tag.clear();
                }
            }
            Ok(Event::Eof) => break,
            Err(err) => {
                return Err(CoreError::InvalidFormat {
                    format: "fb2".to_string(),
                    message: format!("XML parse error: {err}"),
                });
            }
            _ => {}
        }
        buf.clear();
    }

    if root_chapters.is_empty() {
        return Err(CoreError::InvalidFormat {
            format: "fb2".to_string(),
            message: "No <body>/<section> content found".to_string(),
        });
    }

    assign_chapter_paths(&mut root_chapters, "");

    let cover_bytes = cover_binary_id
        .as_deref()
        .and_then(|id| media.iter().find(|m| m.id == id))
        .map(|m| m.bytes.clone());

    let author = authors.join(", ");
    if title.is_empty() {
        title = filename.to_string();
    } else {
        title = collapse_whitespace(&title);
    }

    Ok(BookDocument {
        title,
        author,
        source_lang,
        target_lang: "uk".to_string(),
        format: BookFormat::Fb2,
        is_parallel: false,
        chapters: root_chapters,
        cover_bytes,
        media,
    })
}

#[allow(clippy::too_many_arguments)]
fn append_fb2_text(
    txt: &str,
    in_title_info: bool,
    in_body: bool,
    in_section_title: bool,
    in_paragraph: bool,
    in_binary: bool,
    current_tag: &str,
    title: &mut String,
    source_lang: &mut String,
    current_author: &mut Option<AuthorBuffer>,
    text_buf: &mut String,
) {
    if in_title_info && !in_body {
        match current_tag {
            "book-title" => title.push_str(txt),
            "lang" => {
                let trimmed = txt.trim();
                if !trimmed.is_empty() {
                    *source_lang = trimmed.to_ascii_lowercase();
                }
            }
            "first-name" => {
                if let Some(a) = current_author.as_mut() {
                    a.first.push_str(txt);
                }
            }
            "middle-name" => {
                if let Some(a) = current_author.as_mut() {
                    a.middle.push_str(txt);
                }
            }
            "last-name" => {
                if let Some(a) = current_author.as_mut() {
                    a.last.push_str(txt);
                }
            }
            _ => {}
        }
    } else if in_binary || (in_body && (in_section_title || in_paragraph)) {
        text_buf.push_str(txt);
    }
}

fn ensure_section(stack: &mut Vec<SectionBuilder>) {
    if stack.is_empty() {
        stack.push(SectionBuilder {
            title: String::from("Introduction"),
            paragraphs: Vec::new(),
            sub_chapters: Vec::new(),
        });
    }
}

fn push_image_paragraph(sec: Option<&mut SectionBuilder>, image_id: String) {
    if let Some(sec) = sec {
        let idx = sec.paragraphs.len() as u32;
        sec.paragraphs.push(Paragraph {
            index: idx,
            original: String::new(),
            translation: None,
            image_ref: Some(image_id),
            is_heading: false,
            words: Vec::new(),
        });
    }
}

fn local_tag_name(raw: &[u8]) -> String {
    let s = String::from_utf8_lossy(raw);
    s.rsplit(':').next().unwrap_or(&s).to_string()
}

fn collapse_whitespace(input: &str) -> String {
    input.split_whitespace().collect::<Vec<_>>().join(" ")
}

fn resolve_fb2_entity(name: &str) -> Option<&'static str> {
    match name {
        "amp" => Some("&"),
        "lt" => Some("<"),
        "gt" => Some(">"),
        "quot" => Some("\""),
        "apos" => Some("'"),
        "nbsp" => Some(" "),
        "mdash" => Some("—"),
        "ndash" => Some("–"),
        "laquo" => Some("«"),
        "raquo" => Some("»"),
        "hellip" => Some("…"),
        "lsquo" => Some("‘"),
        "rsquo" => Some("’"),
        "ldquo" => Some("“"),
        "rdquo" => Some("”"),
        "copy" => Some("©"),
        _ => None,
    }
}

fn extract_fb2_href(e: &quick_xml::events::BytesStart<'_>) -> Option<String> {
    e.attributes().flatten().find_map(|attr| {
        let key = attr.key.as_ref();
        if key == b"href" || key.ends_with(b":href") {
            let val = String::from_utf8_lossy(&attr.value);
            return Some(val.trim_start_matches('#').to_string());
        }
        None
    })
}

fn decode_base64_str(input: &str) -> Option<Vec<u8>> {
    let mut out = Vec::with_capacity(input.len() * 3 / 4);
    let mut val: u32 = 0;
    let mut bits: i32 = -8;
    for b in input.bytes() {
        let d = match b {
            b'A'..=b'Z' => b - b'A',
            b'a'..=b'z' => b - b'a' + 26,
            b'0'..=b'9' => b - b'0' + 52,
            b'+' => 62,
            b'/' => 63,
            b'=' => break,
            b' ' | b'\n' | b'\r' | b'\t' => continue,
            _ => return None,
        };
        val = (val << 6) | u32::from(d);
        bits += 6;
        if bits >= 0 {
            out.push(((val >> bits) & 0xFF) as u8);
            bits -= 8;
        }
    }
    (!out.is_empty()).then_some(out)
}

fn build_chapter(path: String, builder: SectionBuilder) -> Chapter {
    Chapter {
        path,
        title: if builder.title.is_empty() {
            "Chapter".to_string()
        } else {
            builder.title
        },
        description: None,
        paragraphs: builder.paragraphs,
        sub_chapters: builder.sub_chapters,
    }
}

fn assign_chapter_paths(chapters: &mut [Chapter], prefix: &str) {
    for (idx, chapter) in chapters.iter_mut().enumerate() {
        let path = if prefix.is_empty() {
            idx.to_string()
        } else {
            format!("{prefix}/{idx}")
        };
        chapter.path = path.clone();
        assign_chapter_paths(&mut chapter.sub_chapters, &path);
    }
}

fn extract_fb2_from_zip(bytes: &[u8]) -> CoreResult<String> {
    let mut archive =
        ZipArchive::new(Cursor::new(bytes)).map_err(|e| CoreError::InvalidFormat {
            format: "fb2.zip".to_string(),
            message: e.to_string(),
        })?;
    for i in 0..archive.len() {
        let mut entry = archive.by_index(i).map_err(|e| CoreError::InvalidFormat {
            format: "fb2.zip".to_string(),
            message: e.to_string(),
        })?;
        validate_archive_entry_path(entry.name())?;
        if entry.name().to_ascii_lowercase().ends_with(".fb2") {
            let mut content = Vec::new();
            entry
                .read_to_end(&mut content)
                .map_err(|e| CoreError::Io(e.to_string()))?;
            return Ok(decode_xml_bytes(&content));
        }
    }
    Err(CoreError::InvalidFormat {
        format: "fb2.zip".to_string(),
        message: "No .fb2 entry inside zip".to_string(),
    })
}

#[cfg(test)]
mod tests {
    use super::*;

    const SAMPLE_FB2: &str = r#"<?xml version="1.0" encoding="utf-8"?>
<FictionBook xmlns="http://www.gribuser.ru/xml/fictionbook/2.0">
  <description>
    <title-info>
      <author><first-name>Arthur</first-name><middle-name>Conan</middle-name><last-name>Doyle</last-name></author>
      <book-title>Sherlock Holmes</book-title>
      <lang>en</lang>
    </title-info>
  </description>
  <body>
    <section>
      <title><p>Chapter 1</p></title>
      <p>To Sherlock <strong>Holmes</strong> she is <em>always</em> the woman&mdash;never forgotten!</p>
      <p>Un<emphasis>believe</emphasis>able clarity.</p>
    </section>
  </body>
</FictionBook>"#;

    #[test]
    fn parses_fb2_metadata_entities_and_inline_tags() {
        let doc = parse_fb2("sherlock.fb2", SAMPLE_FB2.as_bytes()).expect("valid fb2");
        assert_eq!(doc.title, "Sherlock Holmes");
        assert_eq!(doc.author, "Arthur Conan Doyle");
        assert_eq!(doc.source_lang, "en");
        assert_eq!(doc.chapters.len(), 1);
        assert_eq!(doc.chapters[0].title, "Chapter 1");
        assert_eq!(
            doc.chapters[0].paragraphs[0].original,
            "To Sherlock Holmes she is always the woman—never forgotten!"
        );
        assert_eq!(
            doc.chapters[0].paragraphs[1].original,
            "Unbelieveable clarity."
        );
    }

    #[test]
    fn rejects_empty_fb2() {
        let err = parse_fb2("bad.fb2", b"<FictionBook></FictionBook>").unwrap_err();
        assert!(matches!(err, CoreError::InvalidFormat { .. }));
    }

    #[test]
    fn extracts_fb2_cover_and_inline_media() {
        let xml = r##"<?xml version="1.0" encoding="utf-8"?>
<FictionBook xmlns:l="http://www.w3.org/1999/xlink">
  <description><title-info>
    <book-title>Cover Book</book-title>
    <coverpage><image l:href="#cover.png"/></coverpage>
  </title-info></description>
  <body><section><title><p>One</p></title><p>Hello world.</p><image l:href="#scene.png"/></section></body>
  <binary id="cover.png" content-type="image/png">iVBORw0KGgo=</binary>
  <binary id="scene.png" content-type="image/png">iVBORw0KGgo=</binary>
</FictionBook>"##;
        let doc = parse_fb2("cover.fb2", xml.as_bytes()).expect("fb2 with cover");
        assert_eq!(
            doc.cover_bytes.as_deref(),
            Some(b"\x89PNG\r\n\x1a\n".as_slice())
        );
        assert_eq!(doc.media.len(), 2);
        assert_eq!(
            doc.chapters[0].paragraphs[1].image_ref.as_deref(),
            Some("scene.png")
        );
    }
}
