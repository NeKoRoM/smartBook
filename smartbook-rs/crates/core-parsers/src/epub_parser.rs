//! EPUB 2/3 container parser with NCX/nav TOC, relative path resolution, and media extraction.

use crate::txt_parser::decode_xml_bytes;
use crate::zip_guard::validate_archive_entry_path;
use core_model::{BookDocument, BookFormat, Chapter, CoreError, CoreResult, MediaAsset, Paragraph};
use core_text::tokenize_words;
use quick_xml::events::Event;
use quick_xml::Reader;
use scraper::{Html, Selector};
use std::collections::{HashMap, HashSet};
use std::io::{Cursor, Read};
use std::path::Path;
use zip::ZipArchive;

/// Parse an `.epub` archive into a `BookDocument`.
pub fn parse_epub(filename: &str, bytes: &[u8]) -> CoreResult<BookDocument> {
    let mut archive =
        ZipArchive::new(Cursor::new(bytes)).map_err(|e| CoreError::InvalidFormat {
            format: "epub".to_string(),
            message: e.to_string(),
        })?;

    for i in 0..archive.len() {
        let entry = archive.by_index(i).map_err(|e| CoreError::InvalidFormat {
            format: "epub".to_string(),
            message: e.to_string(),
        })?;
        validate_archive_entry_path(entry.name())?;
    }

    let container_xml = read_zip_text(&mut archive, "META-INF/container.xml")?;
    let opf_path = extract_rootfile_path(&container_xml)?;
    let opf_dir = Path::new(&opf_path)
        .parent()
        .and_then(|p| p.to_str())
        .unwrap_or("");

    let opf_xml = read_zip_text(&mut archive, &opf_path)?;
    let opf = parse_opf(&opf_xml)?;

    let ncx_titles = load_ncx_titles(&mut archive, opf_dir, &opf);
    let mut referenced_media: HashSet<String> = HashSet::new();
    let mut chapters = Vec::new();

    for (idx, item_id) in opf.spine_ids.iter().enumerate() {
        let Some(item) = opf.manifest.get(item_id) else {
            continue;
        };
        let Ok(full_href) = resolve_zip_path(opf_dir, &item.href) else {
            continue;
        };
        let Ok(xhtml) = read_zip_text(&mut archive, &full_href) else {
            continue;
        };
        let chapter_dir = Path::new(&full_href)
            .parent()
            .and_then(|p| p.to_str())
            .unwrap_or("");

        let (xhtml_title, paragraphs) =
            extract_xhtml_paragraphs(&xhtml, chapter_dir, &mut referenced_media);
        if paragraphs.is_empty() {
            continue;
        }
        let toc_title = ncx_titles.get(&full_href).cloned();
        chapters.push(Chapter {
            path: chapters.len().to_string(),
            title: toc_title
                .or(xhtml_title)
                .unwrap_or_else(|| format!("Chapter {}", idx + 1)),
            description: None,
            paragraphs,
            sub_chapters: Vec::new(),
        });
    }

    if chapters.is_empty() {
        return Err(CoreError::InvalidFormat {
            format: "epub".to_string(),
            message: "No readable chapters in EPUB spine".to_string(),
        });
    }

    let cover_href = opf.cover_href.or_else(|| {
        opf.cover_id
            .and_then(|id| opf.manifest.get(&id).map(|m| m.href.clone()))
    });
    let cover_bytes = cover_href.and_then(|href| {
        let full_href = resolve_zip_path(opf_dir, &href).ok()?;
        read_zip_bytes(&mut archive, &full_href).ok()
    });

    let mut media = Vec::new();
    for item in opf.manifest.values() {
        let is_image = item
            .media_type
            .as_deref()
            .is_some_and(|mt| mt.starts_with("image/"));
        let Ok(full_href) = resolve_zip_path(opf_dir, &item.href) else {
            continue;
        };
        if !is_image && !referenced_media.contains(&full_href) {
            continue;
        }
        if let Ok(asset_bytes) = read_zip_bytes(&mut archive, &full_href) {
            media.push(MediaAsset {
                id: full_href,
                mime_type: item.media_type.clone(),
                bytes: asset_bytes,
            });
        }
    }

    let title = if opf.title.is_empty() {
        filename.to_string()
    } else {
        opf.title
    };

    Ok(BookDocument {
        title,
        author: opf.author,
        source_lang: if opf.language.is_empty() {
            "en".to_string()
        } else {
            opf.language
        },
        target_lang: "uk".to_string(),
        format: BookFormat::Epub,
        is_parallel: false,
        chapters,
        cover_bytes,
        media,
    })
}

struct ManifestItem {
    href: String,
    media_type: Option<String>,
}

struct OpfData {
    title: String,
    author: String,
    language: String,
    manifest: HashMap<String, ManifestItem>,
    spine_ids: Vec<String>,
    spine_toc_id: Option<String>,
    cover_id: Option<String>,
    cover_href: Option<String>,
}

pub(crate) fn resolve_zip_path(base_dir: &str, raw_href: &str) -> CoreResult<String> {
    let without_fragment = raw_href.split('#').next().unwrap_or("");
    let decoded = urlencoding::decode(without_fragment)
        .map(|cow| cow.into_owned())
        .unwrap_or_else(|_| without_fragment.to_string());

    let mut segments: Vec<&str> = Vec::new();
    if !decoded.starts_with('/') && !base_dir.is_empty() {
        for seg in base_dir.split('/') {
            if !seg.is_empty() && seg != "." {
                segments.push(seg);
            }
        }
    }

    for seg in decoded.split(['/', '\\']) {
        match seg {
            "" | "." => {}
            ".." => {
                if segments.pop().is_none() {
                    return Err(CoreError::UnsafeArchivePath(raw_href.to_string()));
                }
            }
            part => segments.push(part),
        }
    }

    let normalized = segments.join("/");
    validate_archive_entry_path(&normalized)?;
    Ok(normalized)
}

fn read_zip_bytes(archive: &mut ZipArchive<Cursor<&[u8]>>, path: &str) -> CoreResult<Vec<u8>> {
    let mut file = archive
        .by_name(path)
        .map_err(|e| CoreError::InvalidFormat {
            format: "epub".to_string(),
            message: format!("Missing entry '{path}': {e}"),
        })?;
    let mut buf = Vec::new();
    file.read_to_end(&mut buf)
        .map_err(|e| CoreError::Io(e.to_string()))?;
    Ok(buf)
}

fn read_zip_text(archive: &mut ZipArchive<Cursor<&[u8]>>, path: &str) -> CoreResult<String> {
    let buf = read_zip_bytes(archive, path)?;
    Ok(decode_xml_bytes(&buf))
}

fn extract_rootfile_path(container_xml: &str) -> CoreResult<String> {
    let mut reader = Reader::from_str(container_xml);
    let mut buf = Vec::new();
    loop {
        match reader.read_event_into(&mut buf) {
            Ok(Event::Empty(e)) | Ok(Event::Start(e)) => {
                if e.name().as_ref().ends_with(b"rootfile") {
                    for attr in e.attributes().flatten() {
                        if attr.key.as_ref() == b"full-path" {
                            let val = String::from_utf8_lossy(&attr.value).into_owned();
                            return resolve_zip_path("", &val);
                        }
                    }
                }
            }
            Ok(Event::Eof) => break,
            Err(err) => {
                return Err(CoreError::InvalidFormat {
                    format: "epub".to_string(),
                    message: err.to_string(),
                });
            }
            _ => {}
        }
        buf.clear();
    }
    Err(CoreError::InvalidFormat {
        format: "epub".to_string(),
        message: "Missing rootfile full-path in container.xml".to_string(),
    })
}

fn parse_opf(opf_xml: &str) -> CoreResult<OpfData> {
    let mut reader = Reader::from_str(opf_xml);
    reader.config_mut().trim_text(true);

    let mut title = String::new();
    let mut author = String::new();
    let mut language = String::new();
    let mut manifest = HashMap::new();
    let mut spine_ids = Vec::new();
    let mut spine_toc_id = None;
    let mut cover_id: Option<String> = None;
    let mut cover_href: Option<String> = None;
    let mut current_tag = String::new();
    let mut buf = Vec::new();

    loop {
        match reader.read_event_into(&mut buf) {
            Ok(Event::Start(e)) => {
                current_tag = String::from_utf8_lossy(e.name().as_ref()).into_owned();
                handle_opf_attrs(
                    &current_tag,
                    &e,
                    &mut manifest,
                    &mut spine_ids,
                    &mut spine_toc_id,
                    &mut cover_id,
                    &mut cover_href,
                );
            }
            Ok(Event::Empty(e)) => {
                let tag = String::from_utf8_lossy(e.name().as_ref()).into_owned();
                handle_opf_attrs(
                    &tag,
                    &e,
                    &mut manifest,
                    &mut spine_ids,
                    &mut spine_toc_id,
                    &mut cover_id,
                    &mut cover_href,
                );
            }
            Ok(Event::Text(e)) => {
                let txt = e.unescape().map_err(|err| CoreError::InvalidFormat {
                    format: "epub".to_string(),
                    message: err.to_string(),
                })?;
                if current_tag.ends_with("title") && title.is_empty() {
                    title = txt.trim().to_string();
                } else if current_tag.ends_with("creator") && author.is_empty() {
                    author = txt.trim().to_string();
                } else if current_tag.ends_with("language") && language.is_empty() {
                    language = txt
                        .trim()
                        .split(['-', '_'])
                        .next()
                        .unwrap_or("en")
                        .to_ascii_lowercase();
                }
            }
            Ok(Event::End(_)) => current_tag.clear(),
            Ok(Event::Eof) => break,
            Err(err) => {
                return Err(CoreError::InvalidFormat {
                    format: "epub".to_string(),
                    message: err.to_string(),
                });
            }
            _ => {}
        }
        buf.clear();
    }

    Ok(OpfData {
        title,
        author,
        language,
        manifest,
        spine_ids,
        spine_toc_id,
        cover_id,
        cover_href,
    })
}

fn handle_opf_attrs(
    tag: &str,
    e: &quick_xml::events::BytesStart<'_>,
    manifest: &mut HashMap<String, ManifestItem>,
    spine_ids: &mut Vec<String>,
    spine_toc_id: &mut Option<String>,
    cover_id: &mut Option<String>,
    cover_href: &mut Option<String>,
) {
    if tag.ends_with("item") {
        let mut id = None;
        let mut href = None;
        let mut media_type = None;
        let mut is_cover = false;
        for attr in e.attributes().flatten() {
            match attr.key.as_ref() {
                b"id" => id = Some(String::from_utf8_lossy(&attr.value).into_owned()),
                b"href" => href = Some(String::from_utf8_lossy(&attr.value).into_owned()),
                b"media-type" => {
                    media_type = Some(String::from_utf8_lossy(&attr.value).into_owned())
                }
                b"properties" => {
                    let props = String::from_utf8_lossy(&attr.value);
                    if props.split_whitespace().any(|p| p == "cover-image") {
                        is_cover = true;
                    }
                }
                _ => {}
            }
        }
        if is_cover && cover_href.is_none() {
            *cover_href = href.clone();
        }
        if let (Some(k), Some(v)) = (id, href) {
            manifest.insert(
                k,
                ManifestItem {
                    href: v,
                    media_type,
                },
            );
        }
        return;
    }
    if tag.ends_with("meta") {
        let mut name = None;
        let mut content = None;
        for attr in e.attributes().flatten() {
            match attr.key.as_ref() {
                b"name" => name = Some(String::from_utf8_lossy(&attr.value).into_owned()),
                b"content" => content = Some(String::from_utf8_lossy(&attr.value).into_owned()),
                _ => {}
            }
        }
        if name.as_deref() == Some("cover") && cover_id.is_none() {
            *cover_id = content;
        }
        return;
    }
    if tag.ends_with("spine") {
        for attr in e.attributes().flatten() {
            if attr.key.as_ref() == b"toc" && spine_toc_id.is_none() {
                *spine_toc_id = Some(String::from_utf8_lossy(&attr.value).into_owned());
            }
        }
        return;
    }
    if tag.ends_with("itemref") {
        for attr in e.attributes().flatten() {
            if attr.key.as_ref() == b"idref" {
                spine_ids.push(String::from_utf8_lossy(&attr.value).into_owned());
            }
        }
    }
}

fn load_ncx_titles(
    archive: &mut ZipArchive<Cursor<&[u8]>>,
    opf_dir: &str,
    opf: &OpfData,
) -> HashMap<String, String> {
    let ncx_href = opf
        .spine_toc_id
        .as_deref()
        .and_then(|id| opf.manifest.get(id))
        .or_else(|| {
            opf.manifest
                .values()
                .find(|m| m.media_type.as_deref() == Some("application/x-dtbncx+xml"))
        })
        .map(|m| m.href.as_str());

    let Some(href) = ncx_href else {
        return HashMap::new();
    };
    let Ok(full_ncx) = resolve_zip_path(opf_dir, href) else {
        return HashMap::new();
    };
    let Ok(ncx_xml) = read_zip_text(archive, &full_ncx) else {
        return HashMap::new();
    };
    let ncx_dir = Path::new(&full_ncx)
        .parent()
        .and_then(|p| p.to_str())
        .unwrap_or("");

    let mut titles = HashMap::new();
    let mut reader = Reader::from_str(&ncx_xml);
    reader.config_mut().trim_text(true);
    let mut in_nav_label = false;
    let mut in_text = false;
    let mut pending_label = String::new();
    let mut buf = Vec::new();

    loop {
        match reader.read_event_into(&mut buf) {
            Ok(Event::Start(e)) => {
                let tag = String::from_utf8_lossy(e.name().as_ref()).into_owned();
                if tag.ends_with("navLabel") {
                    in_nav_label = true;
                    pending_label.clear();
                } else if in_nav_label && tag.ends_with("text") {
                    in_text = true;
                } else if tag.ends_with("content") {
                    for attr in e.attributes().flatten() {
                        if attr.key.as_ref() == b"src" && !pending_label.is_empty() {
                            let src = String::from_utf8_lossy(&attr.value);
                            if let Ok(resolved) = resolve_zip_path(ncx_dir, &src) {
                                titles
                                    .entry(resolved)
                                    .or_insert_with(|| pending_label.clone());
                            }
                        }
                    }
                }
            }
            Ok(Event::Empty(e)) => {
                let tag = String::from_utf8_lossy(e.name().as_ref()).into_owned();
                if tag.ends_with("content") {
                    for attr in e.attributes().flatten() {
                        if attr.key.as_ref() == b"src" && !pending_label.is_empty() {
                            let src = String::from_utf8_lossy(&attr.value);
                            if let Ok(resolved) = resolve_zip_path(ncx_dir, &src) {
                                titles
                                    .entry(resolved)
                                    .or_insert_with(|| pending_label.clone());
                            }
                        }
                    }
                }
            }
            Ok(Event::Text(e)) if in_text => {
                if let Ok(txt) = e.unescape() {
                    pending_label.push_str(txt.trim());
                }
            }
            Ok(Event::End(e)) => {
                let tag = String::from_utf8_lossy(e.name().as_ref()).into_owned();
                if tag.ends_with("text") {
                    in_text = false;
                } else if tag.ends_with("navLabel") {
                    in_nav_label = false;
                }
            }
            Ok(Event::Eof) | Err(_) => break,
            _ => {}
        }
        buf.clear();
    }
    titles
}

fn extract_xhtml_paragraphs(
    xhtml: &str,
    chapter_dir: &str,
    referenced_media: &mut HashSet<String>,
) -> (Option<String>, Vec<Paragraph>) {
    let doc = Html::parse_document(xhtml);
    let sel = Selector::parse("h1, h2, h3, h4, p, li, blockquote, img").expect("valid selector");
    let p_sel = Selector::parse("p").expect("valid p selector");

    let mut chapter_title = None;
    let mut paragraphs = Vec::new();
    for el in doc.select(&sel) {
        let tag = el.value().name();
        if tag == "img" {
            if let Some(src) = el.value().attr("src") {
                if let Ok(resolved) = resolve_zip_path(chapter_dir, src) {
                    referenced_media.insert(resolved.clone());
                    let idx = paragraphs.len() as u32;
                    paragraphs.push(Paragraph {
                        index: idx,
                        original: String::new(),
                        translation: None,
                        image_ref: Some(resolved),
                        is_heading: false,
                        words: Vec::new(),
                    });
                }
            }
            continue;
        }
        if tag == "blockquote" && el.select(&p_sel).next().is_some() {
            continue;
        }

        let text: String = el.text().collect::<Vec<_>>().join(" ");
        let cleaned = text.split_whitespace().collect::<Vec<_>>().join(" ");
        if cleaned.is_empty() {
            continue;
        }
        let is_heading = matches!(tag, "h1" | "h2" | "h3" | "h4");
        if is_heading && chapter_title.is_none() {
            chapter_title = Some(cleaned.clone());
        }
        let idx = paragraphs.len() as u32;
        paragraphs.push(Paragraph {
            index: idx,
            words: tokenize_words(&cleaned),
            original: cleaned,
            translation: None,
            image_ref: None,
            is_heading,
        });
    }
    (chapter_title, paragraphs)
}

#[cfg(test)]
mod tests {
    use super::*;
    use std::io::Write;
    use zip::write::SimpleFileOptions;
    use zip::ZipWriter;

    #[test]
    fn parses_epub_with_ncx_relative_paths_and_images() {
        let mut buf = Cursor::new(Vec::new());
        {
            let mut zw = ZipWriter::new(&mut buf);
            let opts = SimpleFileOptions::default();
            zw.start_file("META-INF/container.xml", opts).unwrap();
            zw.write_all(
                br#"<?xml version="1.0"?><container version="1.0" xmlns="urn:oasis:names:tc:opendocument:xmlns:container"><rootfiles><rootfile full-path="OEBPS/content.opf" media-type="application/oebps-package+xml"/></rootfiles></container>"#,
            ).unwrap();
            zw.start_file("OEBPS/content.opf", opts).unwrap();
            zw.write_all(
                br#"<package><metadata><dc:title>Test EPUB</dc:title><dc:creator>Ada</dc:creator><dc:language>en-US</dc:language></metadata><manifest><item id="ncx" href="toc.ncx" media-type="application/x-dtbncx+xml"/><item id="c1" href="Text/ch%201.xhtml"/><item id="img1" href="Images/pic.png" media-type="image/png"/></manifest><spine toc="ncx"><itemref idref="c1"/></spine></package>"#,
            ).unwrap();
            zw.start_file("OEBPS/toc.ncx", opts).unwrap();
            zw.write_all(
                br#"<ncx><navMap><navPoint id="n1"><navLabel><text>NCX Chapter Title</text></navLabel><content src="Text/ch%201.xhtml#top"/></navPoint></navMap></ncx>"#,
            ).unwrap();
            zw.start_file("OEBPS/Text/ch 1.xhtml", opts).unwrap();
            zw.write_all(
                b"<html><body><blockquote><p>Quoted text once.</p></blockquote><img src=\"../Images/pic.png\"/><p>Hello Rust world.</p></body></html>",
            ).unwrap();
            zw.start_file("OEBPS/Images/pic.png", opts).unwrap();
            zw.write_all(b"\x89PNG\r\n\x1a\n").unwrap();
            zw.finish().unwrap();
        }

        let doc = parse_epub("test.epub", buf.get_ref()).expect("valid epub");
        assert_eq!(doc.title, "Test EPUB");
        assert_eq!(doc.author, "Ada");
        assert_eq!(doc.source_lang, "en");
        assert_eq!(doc.chapters.len(), 1);
        assert_eq!(doc.chapters[0].title, "NCX Chapter Title");
        // blockquote with nested <p> must NOT duplicate the paragraph
        assert_eq!(doc.chapters[0].paragraphs.len(), 3);
        assert_eq!(doc.chapters[0].paragraphs[0].original, "Quoted text once.");
        assert_eq!(
            doc.chapters[0].paragraphs[1].image_ref.as_deref(),
            Some("OEBPS/Images/pic.png")
        );
        assert_eq!(doc.media.len(), 1);
        assert_eq!(doc.media[0].id, "OEBPS/Images/pic.png");
    }
}
