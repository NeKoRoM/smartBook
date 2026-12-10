//! Language-aware sentence/paragraph segmenter matching SmartBook's reader UX.

use regex::Regex;
use std::sync::OnceLock;

/// Minimum segment length before merging with the next fragment.
const DEFAULT_MIN_SEGMENT_CHARS: usize = 25;

/// Result of splitting a raw text block into reader segments.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct SegmentSplit {
    pub segments: Vec<String>,
    pub split_offsets: Vec<usize>,
}

fn sentence_boundary_regex() -> &'static Regex {
    static RE: OnceLock<Regex> = OnceLock::new();
    RE.get_or_init(|| {
        Regex::new(r#"(?m)([.!?…]["'»”\)]*)\s+"#).expect("valid sentence boundary regex")
    })
}

fn is_common_abbreviation(segment: &str, language: &str) -> bool {
    let trimmed = segment.trim_end();
    let last_token = trimmed
        .split_whitespace()
        .last()
        .unwrap_or("")
        .to_ascii_lowercase();

    let common = match language {
        "en" => matches!(
            last_token.as_str(),
            "mr."
                | "mrs."
                | "ms."
                | "dr."
                | "prof."
                | "sr."
                | "jr."
                | "st."
                | "vs."
                | "etc."
                | "e.g."
                | "i.e."
                | "no."
        ),
        "uk" | "ru" => matches!(
            last_token.as_str(),
            "т.д."
                | "т.п."
                | "н.е."
                | "р."
                | "ст."
                | "див."
                | "стор."
                | "вул."
                | "м."
                | "с."
                | "ім."
                | "тис."
                | "млн."
                | "млрд."
                | "напр."
        ),
        "de" => matches!(
            last_token.as_str(),
            "z.b." | "u.a." | "bzw." | "dr." | "prof." | "nr." | "ca." | "usw."
        ),
        _ => matches!(last_token.as_str(), "dr." | "prof." | "etc." | "vs."),
    };
    common
}

/// Split a chapter or long paragraph into comfortable reader segments.
///
/// Mirrors SmartBook's `ChapterSplitter`: merges short fragments (`< 25` chars)
/// and avoids splitting right after common abbreviations.
pub fn split_into_segments(language: &str, input: &str) -> SegmentSplit {
    if input.trim().is_empty() {
        return SegmentSplit {
            segments: Vec::new(),
            split_offsets: Vec::new(),
        };
    }

    let lang = language.trim().to_ascii_lowercase();
    let re = sentence_boundary_regex();

    let mut raw_pieces: Vec<(String, usize)> = Vec::new();
    let mut start = 0usize;

    for mat in re.find_iter(input) {
        let cap_end = mat.as_str().trim_end().len() + mat.start();
        let piece = input[start..cap_end].trim();
        if !piece.is_empty() {
            raw_pieces.push((piece.to_string(), mat.end()));
        }
        start = mat.end();
    }

    if start < input.len() {
        let tail = input[start..].trim();
        if !tail.is_empty() {
            raw_pieces.push((tail.to_string(), input.len()));
        }
    }

    let mut segments: Vec<String> = Vec::new();
    let mut split_offsets: Vec<usize> = Vec::new();

    for (piece, end_offset) in raw_pieces {
        if let Some(prev) = segments.last_mut() {
            let prev_len = prev.chars().count();
            let piece_len = piece.chars().count();
            let should_merge = is_common_abbreviation(prev, &lang)
                || prev_len < DEFAULT_MIN_SEGMENT_CHARS
                || (piece_len < DEFAULT_MIN_SEGMENT_CHARS
                    && prev_len < 60
                    && !is_common_abbreviation(&piece, &lang));

            if should_merge {
                prev.push(' ');
                prev.push_str(&piece);
                if let Some(last_off) = split_offsets.last_mut() {
                    *last_off = end_offset;
                }
                continue;
            }
        }
        segments.push(piece);
        split_offsets.push(end_offset);
    }

    SegmentSplit {
        segments,
        split_offsets,
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn empty_input_returns_empty() {
        let res = split_into_segments("en", "   \n\t ");
        assert!(res.segments.is_empty());
        assert!(res.split_offsets.is_empty());
    }

    #[test]
    fn preserves_english_abbreviations() {
        let text = "Dr. Smith went to London. He met Mrs. Brown at the station near Oxford Street.";
        let res = split_into_segments("en", text);
        assert_eq!(res.segments.len(), 2);
        assert!(res.segments[0].starts_with("Dr. Smith"));
        assert!(res.segments[1].starts_with("He met Mrs. Brown"));
    }

    #[test]
    fn merges_short_fragments() {
        let text = "Hi. Yes. This is a sufficiently long sentence that stands on its own cleanly.";
        let res = split_into_segments("en", text);
        assert_eq!(res.segments.len(), 1);
        assert!(res.segments[0].contains("Hi. Yes."));
    }

    #[test]
    fn handles_ukrainian_abbreviations() {
        let text = "Ми вийшли на вул. Хрещатик у Києві. Сонце світило дуже яскраво над містом.";
        let res = split_into_segments("uk", text);
        assert_eq!(res.segments.len(), 2);
        assert!(res.segments[0].contains("вул. Хрещатик"));
    }
}
