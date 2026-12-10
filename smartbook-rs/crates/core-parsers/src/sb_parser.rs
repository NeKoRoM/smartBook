//! SmartBook `.sb` (JSON) and `.sb2` (ZIP + `/sbt/*.sbt` translation layers + `/img/*` media) parsers.

use crate::txt_parser::decode_text_bytes;
use crate::zip_guard::validate_archive_entry_path;
use core_model::{BookDocument, BookFormat, Chapter, CoreError, CoreResult, MediaAsset, Paragraph};
use core_text::tokenize_words;
use serde::Deserialize;
use std::collections::HashMap;
use std::io::{Cursor, Read};
use std::path::Path;
use zip::ZipArchive;

#[derive(Debug, Deserialize)]
struct RawSb {
    #[serde(default)]
    name: String,
    #[serde(default)]
    author: String,
    #[serde(default)]
    direction: Option<String>,
    #[serde(default)]
    chapters: Vec<RawSbChapter>,
}

#[derive(Debug, Deserialize)]
struct RawSbChapter {
    #[serde(rename = "chapterName", default)]
    chapter_name: Option<String>,
    #[serde(rename = "chapterDescription", default)]
    chapter_description: Option<String>,
    #[serde(default)]
    paragraphs: Vec<RawSbParagraph>,
    #[serde(default)]
    chapters: Vec<RawSbChapter>,
}

#[derive(Debug, Deserialize)]
#[serde(untagged)]
enum RawSbParagraph {
    Object {
        #[serde(rename = "en", alias = "from", alias = "text", default)]
        from: Option<String>,
        #[serde(rename = "ru", alias = "to", alias = "translation", default)]
        to: Option<String>,
        #[serde(default)]
        img: Option<String>,
    },
    Plain(String),
}

#[derive(Debug, Deserialize)]
#[serde(untagged)]
enum RawSbtPayload {
    Book(RawSb),
    Chapters(Vec<RawSbChapter>),
    StringMatrix(Vec<Vec<String>>),
}

/// Parse a `.sb` JSON book payload.
pub fn parse_sb_json(bytes: &[u8], format: BookFormat) -> CoreResult<BookDocument> {
    let text = decode_text_bytes(bytes);
    let raw: RawSb = serde_json::from_str(&text).map_err(|e| CoreError::InvalidFormat {
        format: format.as_str().to_string(),
        message: format!("JSON parse error: {e}"),
    })?;

    let (source_lang, target_lang) = raw
        .direction
        .as_deref()
        .and_then(|d| d.split_once('-'))
        .map(|(f, t)| (f.to_ascii_lowercase(), t.to_ascii_lowercase()))
        .unwrap_or_else(|| ("en".to_string(), "uk".to_string()));

    let chapters = convert_chapters(&raw.chapters, "");
    let is_parallel = has_any_translation(&chapters);

    Ok(BookDocument {
        title: raw.name,
        author: raw.author,
        source_lang,
        target_lang,
        format,
        is_parallel,
        chapters,
        cover_bytes: None,
        media: Vec::new(),
    })
}

/// Parse an `.sb2` ZIP container containing `.sb`, optional cover, `/sbt/*.sbt`, and `/img/*`.
pub fn parse_sb2(bytes: &[u8]) -> CoreResult<BookDocument> {
    let mut archive =
        ZipArchive::new(Cursor::new(bytes)).map_err(|e| CoreError::InvalidFormat {
            format: "sb2".to_string(),
            message: e.to_string(),
        })?;

    let mut sb_bytes: Option<Vec<u8>> = None;
    let mut cover_bytes: Option<Vec<u8>> = None;
    let mut sbt_layers: HashMap<String, Vec<u8>> = HashMap::new();
    let mut media: Vec<MediaAsset> = Vec::new();

    for i in 0..archive.len() {
        let mut entry = archive.by_index(i).map_err(|e| CoreError::InvalidFormat {
            format: "sb2".to_string(),
            message: e.to_string(),
        })?;
        let name = entry.name().to_string();
        validate_archive_entry_path(&name)?;
        if entry.is_dir() {
            continue;
        }
        let lower = name.to_ascii_lowercase();

        if lower.ends_with(".sb")
            && !lower.contains('#')
            && !lower.contains('/')
            && sb_bytes.is_none()
        {
            sb_bytes = Some(read_entry_bytes(&mut entry)?);
        } else if lower.starts_with("sbt/") && lower.ends_with(".sbt") {
            if let Some(lang) = Path::new(&lower).file_stem().and_then(|s| s.to_str()) {
                sbt_layers.insert(lang.to_ascii_lowercase(), read_entry_bytes(&mut entry)?);
            }
        } else if (lower.starts_with("img/") || lower.starts_with("images/"))
            && is_image_ext(&lower)
        {
            let img_bytes = read_entry_bytes(&mut entry)?;
            let id = name
                .strip_prefix("img/")
                .or_else(|| name.strip_prefix("images/"))
                .unwrap_or(&name)
                .to_string();
            media.push(MediaAsset {
                id,
                mime_type: mime_from_ext(&lower),
                bytes: img_bytes,
            });
        } else if is_image_ext(&lower) && !lower.contains('/') && cover_bytes.is_none() {
            cover_bytes = Some(read_entry_bytes(&mut entry)?);
        }
    }

    let payload = sb_bytes.ok_or_else(|| CoreError::InvalidFormat {
        format: "sb2".to_string(),
        message: "Missing .sb payload inside .sb2 archive".to_string(),
    })?;

    let mut doc = parse_sb_json(&payload, BookFormat::Sb2)?;
    doc.cover_bytes = cover_bytes;
    doc.media = media;

    if !sbt_layers.is_empty() {
        let chosen_lang = if sbt_layers.contains_key(&doc.target_lang) {
            Some(doc.target_lang.clone())
        } else {
            let mut keys: Vec<String> = sbt_layers.keys().cloned().collect();
            keys.sort();
            keys.into_iter().next()
        };

        if let Some(lang) = chosen_lang {
            if let Some(layer_bytes) = sbt_layers.get(&lang) {
                if apply_sbt_layer(&mut doc.chapters, layer_bytes)? {
                    doc.target_lang = lang;
                    doc.is_parallel = has_any_translation(&doc.chapters);
                }
            }
        }
    }

    Ok(doc)
}

fn read_entry_bytes<R: Read>(entry: &mut zip::read::ZipFile<'_, R>) -> CoreResult<Vec<u8>> {
    let mut buf = Vec::new();
    entry
        .read_to_end(&mut buf)
        .map_err(|e| CoreError::Io(e.to_string()))?;
    Ok(buf)
}

fn is_image_ext(lower: &str) -> bool {
    lower.ends_with(".jpg")
        || lower.ends_with(".jpeg")
        || lower.ends_with(".png")
        || lower.ends_with(".webp")
}

fn mime_from_ext(lower: &str) -> Option<String> {
    if lower.ends_with(".png") {
        Some("image/png".to_string())
    } else if lower.ends_with(".webp") {
        Some("image/webp".to_string())
    } else if lower.ends_with(".jpg") || lower.ends_with(".jpeg") {
        Some("image/jpeg".to_string())
    } else {
        None
    }
}

fn apply_sbt_layer(chapters: &mut [Chapter], layer_bytes: &[u8]) -> CoreResult<bool> {
    let text = decode_text_bytes(layer_bytes);
    let parsed: RawSbtPayload =
        serde_json::from_str(&text).map_err(|e| CoreError::InvalidFormat {
            format: "sbt".to_string(),
            message: format!("Invalid .sbt JSON: {e}"),
        })?;

    match parsed {
        RawSbtPayload::Book(book) => {
            merge_raw_chapters(chapters, &book.chapters);
        }
        RawSbtPayload::Chapters(raw_chapters) => {
            merge_raw_chapters(chapters, &raw_chapters);
        }
        RawSbtPayload::StringMatrix(matrix) => {
            for (chap, tr_list) in chapters.iter_mut().zip(matrix.iter()) {
                for (para, tr) in chap.paragraphs.iter_mut().zip(tr_list.iter()) {
                    let trimmed = tr.trim();
                    if !trimmed.is_empty() {
                        para.translation = Some(trimmed.to_string());
                    }
                }
            }
        }
    }
    Ok(true)
}

fn merge_raw_chapters(chapters: &mut [Chapter], raw: &[RawSbChapter]) {
    for (chap, src) in chapters.iter_mut().zip(raw.iter()) {
        for (para, raw_p) in chap.paragraphs.iter_mut().zip(src.paragraphs.iter()) {
            let tr = match raw_p {
                RawSbParagraph::Object { to, from, .. } => to.as_deref().or(from.as_deref()),
                RawSbParagraph::Plain(s) => Some(s.as_str()),
            };
            if let Some(t) = tr.map(str::trim).filter(|s| !s.is_empty()) {
                para.translation = Some(t.to_string());
            }
        }
        merge_raw_chapters(&mut chap.sub_chapters, &src.chapters);
    }
}

fn has_any_translation(chapters: &[Chapter]) -> bool {
    chapters.iter().any(|c| {
        c.paragraphs
            .iter()
            .any(|p| p.translation.as_deref().is_some_and(|t| !t.is_empty()))
            || has_any_translation(&c.sub_chapters)
    })
}

fn convert_chapters(raw: &[RawSbChapter], prefix: &str) -> Vec<Chapter> {
    raw.iter()
        .enumerate()
        .map(|(idx, c)| {
            let path = if prefix.is_empty() {
                idx.to_string()
            } else {
                format!("{prefix}/{idx}")
            };
            let title = c
                .chapter_name
                .as_deref()
                .filter(|s| !s.is_empty())
                .map(|s| {
                    if let Some((_, rhs)) = s.split_once('#') {
                        rhs.to_string()
                    } else {
                        s.to_string()
                    }
                })
                .unwrap_or_else(|| format!("Chapter {}", idx + 1));

            let paragraphs = c
                .paragraphs
                .iter()
                .enumerate()
                .map(|(p_idx, p)| {
                    let (original, translation, img) = match p {
                        RawSbParagraph::Object { from, to, img } => (
                            from.clone().unwrap_or_default(),
                            to.clone().filter(|t| !t.trim().is_empty()),
                            img.as_deref().map(|s| {
                                s.trim_start_matches('/')
                                    .trim_start_matches("img/")
                                    .to_string()
                            }),
                        ),
                        RawSbParagraph::Plain(s) => (s.clone(), None, None),
                    };
                    Paragraph {
                        index: p_idx as u32,
                        words: tokenize_words(&original),
                        original,
                        translation,
                        image_ref: img,
                        is_heading: false,
                    }
                })
                .collect();

            Chapter {
                path: path.clone(),
                title,
                description: c.chapter_description.clone(),
                paragraphs,
                sub_chapters: convert_chapters(&c.chapters, &path),
            }
        })
        .collect()
}

#[cfg(test)]
mod tests {
    use super::*;
    use std::io::Write;
    use zip::write::SimpleFileOptions;
    use zip::ZipWriter;

    #[test]
    fn parses_parallel_sb_json() {
        let json = r#"{
            "name": "Parallel Demo",
            "author": "KursX",
            "direction": "en-uk",
            "chapters": [{
                "chapterName": "1#Intro",
                "paragraphs": [{"en": "Good morning.", "ru": "Доброго ранку."}]
            }]
        }"#
        .as_bytes();
        let doc = parse_sb_json(json, BookFormat::Sb).expect("valid sb");
        assert!(doc.is_parallel);
        assert_eq!(doc.source_lang, "en");
        assert_eq!(doc.target_lang, "uk");
        assert_eq!(doc.chapters[0].title, "Intro");
        assert_eq!(
            doc.chapters[0].paragraphs[0].translation.as_deref(),
            Some("Доброго ранку.")
        );
    }

    #[test]
    fn parses_sb2_with_sbt_layer_cover_and_img_assets() {
        let mut buf = Cursor::new(Vec::new());
        {
            let mut zw = ZipWriter::new(&mut buf);
            let opts = SimpleFileOptions::default();
            zw.start_file("book.sb", opts).unwrap();
            zw.write_all(
                br#"{
                  "name": "SB2 Demo",
                  "author": "Tester",
                  "direction": "en-uk",
                  "chapters": [{
                    "chapterName": "1#Harbor",
                    "paragraphs": [
                      {"en": "The ship arrived at dawn.", "img": "img/dawn.png"}
                    ]
                  }]
                }"#,
            )
            .unwrap();
            zw.start_file("book.jpg", opts).unwrap();
            zw.write_all(b"\xFF\xD8\xFF\xE0").unwrap();
            zw.start_file("img/dawn.png", opts).unwrap();
            zw.write_all(b"\x89PNG\r\n\x1a\n").unwrap();
            zw.start_file("sbt/uk.sbt", opts).unwrap();
            zw.write_all(
                r#"{"chapters":[{"paragraphs":[{"ru":"Корабель прибув на світанку."}]}]}"#
                    .as_bytes(),
            )
            .unwrap();
            zw.finish().unwrap();
        }

        let doc = parse_sb2(buf.get_ref()).expect("valid sb2");
        assert!(doc.is_parallel);
        assert!(doc.cover_bytes.is_some());
        assert_eq!(doc.media.len(), 1);
        assert_eq!(doc.media[0].id, "dawn.png");
        assert_eq!(
            doc.chapters[0].paragraphs[0].image_ref.as_deref(),
            Some("dawn.png")
        );
        assert_eq!(
            doc.chapters[0].paragraphs[0].translation.as_deref(),
            Some("Корабель прибув на світанку.")
        );
    }
}
