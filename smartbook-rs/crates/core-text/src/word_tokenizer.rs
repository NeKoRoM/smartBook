//! Unicode word tokenizer with byte offsets and dictionary normalization.

use core_model::WordSpan;
use unicode_segmentation::UnicodeSegmentation;

/// Normalize a tapped word for dictionary lookup and known-word matching.
pub fn normalize_word(surface: &str) -> String {
    let trimmed = surface.trim_matches(|c: char| !c.is_alphanumeric());
    trimmed
        .replace(['\u{2019}', '\u{02BC}'], "'")
        .to_lowercase()
}

/// Return true if a token contains at least one alphabetic letter (translatable).
pub fn is_translatable_token(token: &str) -> bool {
    let normalized = normalize_word(token);
    if normalized.is_empty() {
        return false;
    }
    normalized.chars().any(char::is_alphabetic)
}

/// Tokenize a paragraph into clickable word spans with exact UTF-8 byte offsets.
pub fn tokenize_words(text: &str) -> Vec<WordSpan> {
    if text.is_empty() {
        return Vec::new();
    }

    let mut spans = Vec::new();
    for (byte_idx, segment) in text.split_word_bound_indices() {
        if !segment.chars().any(char::is_alphabetic) {
            continue;
        }
        let normalized = normalize_word(segment);
        if normalized.is_empty() {
            continue;
        }
        let end_byte = byte_idx + segment.len();
        spans.push(WordSpan {
            start_byte: byte_idx as u32,
            end_byte: end_byte as u32,
            surface: segment.to_string(),
            normalized,
        });
    }
    spans
}

/// Count translatable words in a text block.
pub fn count_words(text: &str) -> u32 {
    tokenize_words(text).len() as u32
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn tokenizes_english_with_apostrophes_and_punctuation() {
        let text = "Hello, world! Don't stop—keep reading.";
        let spans = tokenize_words(text);
        let surfaces: Vec<&str> = spans.iter().map(|s| s.surface.as_str()).collect();
        assert_eq!(
            surfaces,
            vec!["Hello", "world", "Don't", "stop", "keep", "reading"]
        );

        for span in &spans {
            assert_eq!(
                &text[span.start_byte as usize..span.end_byte as usize],
                span.surface
            );
        }
    }

    #[test]
    fn tokenizes_ukrainian_with_apostrophe_and_cyrillic() {
        let text = "М\u{2019}яч і сім\u{02BC}я: 123 слова.";
        let spans = tokenize_words(text);
        let norms: Vec<&str> = spans.iter().map(|s| s.normalized.as_str()).collect();
        assert_eq!(norms, vec!["м'яч", "і", "сім'я", "слова"]);
    }

    #[test]
    fn ignores_pure_numbers_and_punctuation() {
        assert!(!is_translatable_token("12345"));
        assert!(!is_translatable_token("..."));
        assert!(is_translatable_token("Book-1"));
        assert_eq!(count_words("One, 2, three!"), 2);
    }
}
