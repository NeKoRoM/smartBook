//! Plain-text (.txt) book parser with encoding detection, CRLF normalization, and chapter detection.

use core_model::{BookDocument, BookFormat, Chapter, CoreError, CoreResult, Paragraph};
use core_text::{split_into_segments, tokenize_words};
use encoding_rs::UTF_8;

/// Decode raw text bytes into UTF-8 using BOM, UTF-8 validation, or CP1251 fallback.
pub fn decode_text_bytes(bytes: &[u8]) -> String {
    if let Some((encoding, bom_len)) = encoding_rs::Encoding::for_bom(bytes) {
        let (decoded, _, _) = encoding.decode(&bytes[bom_len..]);
        return decoded.into_owned();
    }
    let (decoded, _, had_errors) = UTF_8.decode(bytes);
    if !had_errors {
        return decoded.into_owned();
    }
    // Fallback to Windows-1251 (common for legacy Cyrillic .txt/.fb2 files).
    let (cp1251, _, _) = encoding_rs::WINDOWS_1251.decode(bytes);
    cp1251.into_owned()
}

/// Decode XML bytes respecting BOM and `<?xml ... encoding="..."?>` declarations.
pub fn decode_xml_bytes(bytes: &[u8]) -> String {
    if let Some((encoding, bom_len)) = encoding_rs::Encoding::for_bom(bytes) {
        let (decoded, _, _) = encoding.decode(&bytes[bom_len..]);
        return decoded.into_owned();
    }
    let head_len = bytes.len().min(512);
    let head_ascii = String::from_utf8_lossy(&bytes[..head_len]);
    if let Some(label) = extract_xml_encoding_label(&head_ascii) {
        if let Some(enc) = encoding_rs::Encoding::for_label(label.as_bytes()) {
            let (decoded, _, _) = enc.decode(bytes);
            return decoded.into_owned();
        }
    }
    decode_text_bytes(bytes)
}

fn extract_xml_encoding_label(head: &str) -> Option<&str> {
    let decl_end = head.find("?>")?;
    let decl = &head[..decl_end];
    let enc_pos = decl.find("encoding")?;
    let after = decl[enc_pos + "encoding".len()..].trim_start();
    let after_eq = after.strip_prefix('=')?.trim_start();
    let quote = after_eq.chars().next()?;
    if quote != '"' && quote != '\'' {
        return None;
    }
    let rest = &after_eq[1..];
    let end = rest.find(quote)?;
    Some(rest[..end].trim())
}

/// Parse a plain-text file into chapters using heading detection or 60-segment chunking.
pub fn parse_txt(filename: &str, bytes: &[u8], source_lang: &str) -> CoreResult<BookDocument> {
    if bytes.is_empty() {
        return Err(CoreError::InvalidFormat {
            format: "txt".to_string(),
            message: "Empty text file".to_string(),
        });
    }

    let raw_text = decode_text_bytes(bytes)
        .replace("\r\n", "\n")
        .replace('\r', "\n");
    let title = std::path::Path::new(filename)
        .file_stem()
        .and_then(|s| s.to_str())
        .unwrap_or("Untitled")
        .to_string();

    let blocks = split_blank_line_blocks(&raw_text);
    if blocks.is_empty() {
        return Err(CoreError::InvalidFormat {
            format: "txt".to_string(),
            message: "No readable text found".to_string(),
        });
    }

    let chapters = if blocks.iter().any(|b| is_chapter_heading(b)) {
        build_heading_chapters(&blocks, source_lang)
    } else {
        build_chunked_chapters(&blocks, source_lang)
    };

    if chapters.is_empty() {
        return Err(CoreError::InvalidFormat {
            format: "txt".to_string(),
            message: "No readable text found".to_string(),
        });
    }

    Ok(BookDocument {
        title,
        author: String::new(),
        source_lang: source_lang.to_string(),
        target_lang: "uk".to_string(),
        format: BookFormat::Txt,
        is_parallel: false,
        chapters,
        cover_bytes: None,
        media: Vec::new(),
    })
}

fn split_blank_line_blocks(text: &str) -> Vec<String> {
    let mut blocks = Vec::new();
    let mut current = String::new();
    for line in text.lines() {
        let trimmed = line.trim();
        if trimmed.is_empty() {
            if !current.is_empty() {
                blocks.push(std::mem::take(&mut current));
            }
        } else {
            if !current.is_empty() {
                current.push(' ');
            }
            current.push_str(trimmed);
        }
    }
    if !current.is_empty() {
        blocks.push(current);
    }
    blocks
}

fn is_chapter_heading(block: &str) -> bool {
    let trimmed = block.trim();
    if trimmed.is_empty() || trimmed.len() > 80 {
        return false;
    }
    let lower = trimmed.to_ascii_lowercase();
    lower.starts_with("chapter ")
        || lower.starts_with("part ")
        || lower == "prologue"
        || lower == "epilogue"
        || trimmed.starts_with("Глава ")
        || trimmed.starts_with("Розділ ")
        || trimmed.starts_with("Частина ")
        || is_roman_numeral_heading(trimmed)
}

fn is_roman_numeral_heading(s: &str) -> bool {
    let clean = s.trim_end_matches('.');
    !clean.is_empty()
        && clean.len() <= 8
        && clean
            .chars()
            .all(|c| matches!(c, 'I' | 'V' | 'X' | 'L' | 'C' | 'D' | 'M'))
}

fn build_heading_chapters(blocks: &[String], source_lang: &str) -> Vec<Chapter> {
    let mut chapters: Vec<Chapter> = Vec::new();
    let mut current_title = String::from("Introduction");
    let mut current_segments: Vec<String> = Vec::new();

    for block in blocks {
        if is_chapter_heading(block) {
            if !current_segments.is_empty() {
                chapters.push(make_chapter(
                    chapters.len(),
                    &current_title,
                    &current_segments,
                ));
                current_segments.clear();
            }
            current_title = block.clone();
        } else {
            let split = split_into_segments(source_lang, block);
            current_segments.extend(split.segments);
        }
    }
    if !current_segments.is_empty() {
        chapters.push(make_chapter(
            chapters.len(),
            &current_title,
            &current_segments,
        ));
    }
    chapters
}

fn build_chunked_chapters(blocks: &[String], source_lang: &str) -> Vec<Chapter> {
    let mut all_segments = Vec::new();
    for block in blocks {
        let split = split_into_segments(source_lang, block);
        all_segments.extend(split.segments);
    }
    const SEGMENTS_PER_CHAPTER: usize = 60;
    all_segments
        .chunks(SEGMENTS_PER_CHAPTER)
        .enumerate()
        .map(|(idx, chunk)| make_chapter(idx, &format!("Part {}", idx + 1), chunk))
        .collect()
}

fn make_chapter(idx: usize, title: &str, segments: &[String]) -> Chapter {
    let paragraphs = segments
        .iter()
        .enumerate()
        .map(|(p_idx, text)| Paragraph {
            index: p_idx as u32,
            original: text.clone(),
            translation: None,
            image_ref: None,
            is_heading: false,
            words: tokenize_words(text),
        })
        .collect();

    Chapter {
        path: idx.to_string(),
        title: title.to_string(),
        description: None,
        paragraphs,
        sub_chapters: Vec::new(),
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn parses_crlf_and_cp1251_and_chapter_headings() {
        let crlf = b"Chapter 1\r\n\r\nFirst sentence is long enough to stay.\r\n\r\nChapter 2\r\n\r\nSecond chapter paragraph is also clear.";
        let doc = parse_txt("sample.txt", crlf, "en").expect("valid txt");
        assert_eq!(doc.chapters.len(), 2);
        assert_eq!(doc.chapters[0].title, "Chapter 1");
        assert_eq!(doc.chapters[1].title, "Chapter 2");

        let (cp1251_bytes, _, _) =
            encoding_rs::WINDOWS_1251.encode("Привіт світ! Це тестовий текст книги.");
        let cyr_doc = parse_txt("cyr.txt", &cp1251_bytes, "uk").expect("valid cp1251");
        assert!(cyr_doc.chapters[0].paragraphs[0]
            .original
            .contains("Привіт"));
    }

    #[test]
    fn decodes_xml_windows_1251_declaration() {
        let (encoded, _, _) = encoding_rs::WINDOWS_1251
            .encode("<?xml version=\"1.0\" encoding=\"windows-1251\"?><p>Тест</p>");
        let decoded = decode_xml_bytes(&encoded);
        assert!(decoded.contains("Тест"));
    }
}
