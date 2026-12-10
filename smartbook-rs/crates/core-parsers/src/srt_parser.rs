//! SubRip (`.srt`) subtitle parser converting dialogue cues into readable SmartBook chapters.

use crate::txt_parser::decode_text_bytes;
use core_model::{BookDocument, BookFormat, Chapter, CoreError, CoreResult, Paragraph};
use core_text::tokenize_words;

const CUES_PER_CHAPTER: usize = 60;

fn strip_html_tags(input: &str) -> String {
    let mut out = String::with_capacity(input.len());
    let mut in_tag = false;
    for ch in input.chars() {
        match ch {
            '<' => in_tag = true,
            '>' => in_tag = false,
            _ if !in_tag => out.push(ch),
            _ => {}
        }
    }
    out
}

/// Parse an `.srt` subtitle file into a `BookDocument` grouped into scene chapters.
pub fn parse_srt(filename: &str, bytes: &[u8], source_lang: &str) -> CoreResult<BookDocument> {
    let text = decode_text_bytes(bytes).replace("\r\n", "\n");
    let cues = extract_srt_cues(&text);
    if cues.is_empty() {
        return Err(CoreError::InvalidFormat {
            format: "srt".to_string(),
            message: "No subtitle cues found".to_string(),
        });
    }

    let mut chapters = Vec::new();
    for (chap_idx, chunk) in cues.chunks(CUES_PER_CHAPTER).enumerate() {
        let paragraphs = chunk
            .iter()
            .enumerate()
            .map(|(p_idx, line)| Paragraph {
                index: p_idx as u32,
                words: tokenize_words(line),
                original: line.clone(),
                translation: None,
                image_ref: None,
                is_heading: false,
            })
            .collect();
        chapters.push(Chapter {
            path: chap_idx.to_string(),
            title: format!("Scene {}", chap_idx + 1),
            description: None,
            paragraphs,
            sub_chapters: Vec::new(),
        });
    }

    let title = filename
        .rsplit_once('.')
        .map(|(stem, _)| stem.to_string())
        .filter(|s| !s.is_empty())
        .unwrap_or_else(|| filename.to_string());

    Ok(BookDocument {
        title,
        author: "Subtitles (.srt)".to_string(),
        source_lang: source_lang.trim().to_ascii_lowercase(),
        target_lang: "uk".to_string(),
        format: BookFormat::Srt,
        is_parallel: false,
        chapters,
        cover_bytes: None,
        media: Vec::new(),
    })
}

fn extract_srt_cues(input: &str) -> Vec<String> {
    let mut cues = Vec::new();
    for block in input.split("\n\n") {
        let lines: Vec<&str> = block
            .lines()
            .map(str::trim)
            .filter(|l| !l.is_empty())
            .collect();
        if lines.is_empty() {
            continue;
        }
        let text_lines: Vec<&str> = lines
            .into_iter()
            .filter(|line| !line.chars().all(|c| c.is_ascii_digit()) && !line.contains("-->"))
            .collect();
        if text_lines.is_empty() {
            continue;
        }
        let joined = text_lines.join(" ");
        let stripped = strip_html_tags(&joined);
        let cleaned = stripped.split_whitespace().collect::<Vec<_>>().join(" ");
        if !cleaned.is_empty() {
            cues.push(cleaned);
        }
    }
    cues
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn parses_srt_cues_and_strips_markup() {
        let srt = "1\r\n00:00:01,000 --> 00:00:03,500\r\n<i>Hello</i>, world!\r\n\r\n2\r\n00:00:04,000 --> 00:00:06,000\r\nLet us read subtitles.\r\n";
        let doc = parse_srt("episode1.srt", srt.as_bytes(), "en").expect("valid srt");
        assert_eq!(doc.format, BookFormat::Srt);
        assert_eq!(doc.title, "episode1");
        assert_eq!(doc.chapters.len(), 1);
        assert_eq!(doc.chapters[0].paragraphs.len(), 2);
        assert_eq!(doc.chapters[0].paragraphs[0].original, "Hello, world!");
        assert_eq!(
            doc.chapters[0].paragraphs[1].original,
            "Let us read subtitles."
        );
    }

    #[test]
    fn rejects_empty_srt() {
        let err = parse_srt("empty.srt", b"1\n00:00:00,000 --> 00:00:01,000\n", "en").unwrap_err();
        assert!(matches!(err, CoreError::InvalidFormat { .. }));
    }
}
