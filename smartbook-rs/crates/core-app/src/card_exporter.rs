//! Vocabulary card exporter supporting CSV, Anki TSV, and plain text formats.

use core_model::WordCard;

/// Supported vocabulary export formats matching SmartBook's export options.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum CardExportFormat {
    Csv,
    AnkiTsv,
    Txt,
}

impl CardExportFormat {
    /// Parse a format string (`csv`, `anki`, `tsv`, `txt`), defaulting to `Csv`.
    pub fn from_str_lossy(raw: &str) -> Self {
        match raw.trim().to_ascii_lowercase().as_str() {
            "anki" | "tsv" | "anki_tsv" => Self::AnkiTsv,
            "txt" | "text" => Self::Txt,
            _ => Self::Csv,
        }
    }
}

/// Export saved vocabulary cards into a formatted UTF-8 string.
pub fn export_cards_to_string(cards: &[WordCard], format: CardExportFormat) -> String {
    let mut out = String::new();
    match format {
        CardExportFormat::Csv => {
            out.push_str("word,translation,transcription,context,source_lang,target_lang\n");
            for c in cards {
                out.push_str(&csv_escape(&c.word));
                out.push(',');
                out.push_str(&csv_escape(&c.translation));
                out.push(',');
                out.push_str(&csv_escape(c.transcription.as_deref().unwrap_or("")));
                out.push(',');
                out.push_str(&csv_escape(c.context_sentence.as_deref().unwrap_or("")));
                out.push(',');
                out.push_str(&csv_escape(&c.source_lang));
                out.push(',');
                out.push_str(&csv_escape(&c.target_lang));
                out.push('\n');
            }
        }
        CardExportFormat::AnkiTsv => {
            for c in cards {
                let word = sanitize_tsv(&c.word);
                let mut back = sanitize_tsv(&c.translation);
                if let Some(ipa) = c.transcription.as_deref().filter(|s| !s.trim().is_empty()) {
                    back = format!("{back} [{}]", sanitize_tsv(ipa));
                }
                let ctx = sanitize_tsv(c.context_sentence.as_deref().unwrap_or(""));
                out.push_str(&format!("{word}\t{back}\t{ctx}\n"));
            }
        }
        CardExportFormat::Txt => {
            for c in cards {
                out.push_str(&c.word);
                if let Some(ipa) = c.transcription.as_deref().filter(|s| !s.trim().is_empty()) {
                    out.push_str(&format!(" [{ipa}]"));
                }
                out.push_str(" — ");
                out.push_str(&c.translation);
                if let Some(ctx) = c
                    .context_sentence
                    .as_deref()
                    .filter(|s| !s.trim().is_empty())
                {
                    out.push_str(&format!("\n  {ctx}"));
                }
                out.push('\n');
            }
        }
    }
    out
}

fn csv_escape(raw: &str) -> String {
    if raw.contains([',', '"', '\n', '\r']) {
        format!("\"{}\"", raw.replace('"', "\"\""))
    } else {
        raw.to_string()
    }
}

fn sanitize_tsv(raw: &str) -> String {
    raw.replace(['\t', '\r', '\n'], " ")
}

#[cfg(test)]
mod tests {
    use super::*;

    fn sample_cards() -> Vec<WordCard> {
        vec![WordCard {
            id: 1,
            word: "harbor".to_string(),
            normalized: "harbor".to_string(),
            translation: "гавань, порт".to_string(),
            transcription: Some("ˈhɑːrbər".to_string()),
            context_sentence: Some("The ship reached the harbor.".to_string()),
            source_lang: "en".to_string(),
            target_lang: "uk".to_string(),
            book_id: Some(1),
            created_at_epoch_ms: 1000,
            review_count: 0,
            correct_count: 0,
            next_review_epoch_ms: 0,
        }]
    }

    #[test]
    fn exports_csv_anki_and_txt() {
        let cards = sample_cards();
        let csv = export_cards_to_string(&cards, CardExportFormat::Csv);
        assert!(csv.starts_with("word,translation,"));
        assert!(csv.contains("harbor,\"гавань, порт\",ˈhɑːrbər"));

        let anki = export_cards_to_string(&cards, CardExportFormat::AnkiTsv);
        assert_eq!(
            anki,
            "harbor\tгавань, порт [ˈhɑːrbər]\tThe ship reached the harbor.\n"
        );

        let txt = export_cards_to_string(&cards, CardExportFormat::Txt);
        assert!(txt.contains("harbor [ˈhɑːrbər] — гавань, порт"));
    }
}
