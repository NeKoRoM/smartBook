//! Offline dictionary importer supporting TSV and JSON formats.

use core_model::{CoreError, CoreResult, Direction, TranslationVariant};
use core_storage::{OfflineDictEntry, SqliteStore};
use serde::Deserialize;

#[derive(Debug, Deserialize)]
struct JsonDictItem {
    word: String,
    translation: String,
    #[serde(default)]
    transcription: Option<String>,
    #[serde(default)]
    part_of_speech: Option<String>,
    #[serde(default)]
    variants: Vec<String>,
}

/// Parse TSV or JSON offline dictionary bytes and bulk-upsert them into `SqliteStore`.
pub fn import_offline_dictionary_bytes(
    store: &SqliteStore,
    filename: &str,
    bytes: &[u8],
    source_lang: &str,
    target_lang: &str,
) -> CoreResult<usize> {
    let text = std::str::from_utf8(bytes).map_err(|err| CoreError::InvalidFormat {
        format: "offline_dict".to_string(),
        message: format!("invalid UTF-8: {err}"),
    })?;

    let direction = Direction::new(source_lang, target_lang);
    if direction.from.is_empty() || direction.to.is_empty() {
        return Err(CoreError::InvalidInput(
            "source_lang and target_lang must be non-empty".to_string(),
        ));
    }

    let is_json =
        filename.to_ascii_lowercase().ends_with(".json") || text.trim_start().starts_with('[');

    let entries = if is_json {
        parse_json_entries(text, &direction)?
    } else {
        parse_tsv_entries(text, &direction)
    };

    if entries.is_empty() {
        return Err(CoreError::InvalidFormat {
            format: "offline_dict".to_string(),
            message: "no valid dictionary entries found".to_string(),
        });
    }

    store.insert_offline_dictionary_entries(&entries)
}

fn parse_json_entries(text: &str, direction: &Direction) -> CoreResult<Vec<OfflineDictEntry>> {
    let items: Vec<JsonDictItem> =
        serde_json::from_str(text).map_err(|err| CoreError::InvalidFormat {
            format: "offline_dict_json".to_string(),
            message: format!("JSON parse error: {err}"),
        })?;

    let mut out = Vec::with_capacity(items.len());
    for item in items {
        let word = item.word.trim().to_ascii_lowercase();
        let primary = item.translation.trim().to_string();
        if word.is_empty() || primary.is_empty() {
            continue;
        }
        let mut terms = vec![primary.clone()];
        for extra in item.variants {
            let trimmed = extra.trim().to_string();
            if !trimmed.is_empty() && !terms.contains(&trimmed) {
                terms.push(trimmed);
            }
        }
        out.push(OfflineDictEntry {
            normalized_word: word,
            direction: direction.clone(),
            primary_translation: primary,
            transcription: item.transcription.filter(|s| !s.trim().is_empty()),
            variants: vec![TranslationVariant {
                part_of_speech: item.part_of_speech.filter(|s| !s.trim().is_empty()),
                translations: terms,
                examples: Vec::new(),
            }],
        });
    }
    Ok(out)
}

fn parse_tsv_entries(text: &str, direction: &Direction) -> Vec<OfflineDictEntry> {
    let mut out = Vec::new();
    for line in text.lines() {
        let trimmed = line.trim();
        if trimmed.is_empty() || trimmed.starts_with('#') {
            continue;
        }
        let cols: Vec<&str> = trimmed.split('\t').collect();
        if cols.len() < 2 {
            continue;
        }
        let word = cols[0].trim().to_ascii_lowercase();
        let raw_translation = cols[1].trim();
        if word.is_empty() || raw_translation.is_empty() {
            continue;
        }
        let terms: Vec<String> = raw_translation
            .split([';', ','])
            .map(str::trim)
            .filter(|s| !s.is_empty())
            .map(str::to_string)
            .collect();
        let primary = terms
            .first()
            .cloned()
            .unwrap_or_else(|| raw_translation.to_string());
        let transcription = cols
            .get(2)
            .map(|s| s.trim())
            .filter(|s| !s.is_empty())
            .map(str::to_string);
        let pos = cols
            .get(3)
            .map(|s| s.trim())
            .filter(|s| !s.is_empty())
            .map(str::to_string);

        out.push(OfflineDictEntry {
            normalized_word: word,
            direction: direction.clone(),
            primary_translation: primary,
            transcription,
            variants: vec![TranslationVariant {
                part_of_speech: pos,
                translations: if terms.is_empty() {
                    vec![raw_translation.to_string()]
                } else {
                    terms
                },
                examples: Vec::new(),
            }],
        });
    }
    out
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn imports_tsv_and_json_dictionaries() {
        let store = SqliteStore::open_in_memory().expect("db");
        let tsv = "# comment\nbeacon\tмаяк; сигнальний вогонь\tˈbiːkən\tnoun\nharbor\tгавань\n";
        let count_tsv =
            import_offline_dictionary_bytes(&store, "en-uk.tsv", tsv.as_bytes(), "en", "uk")
                .expect("import tsv");
        assert_eq!(count_tsv, 2);

        let json = r#"[{"word":"cliff","translation":"скеля","transcription":"klɪf","part_of_speech":"noun","variants":["круча"]}]"#;
        let count_json =
            import_offline_dictionary_bytes(&store, "extra.json", json.as_bytes(), "en", "uk")
                .expect("import json");
        assert_eq!(count_json, 1);

        let dir = Direction::new("en", "uk");
        assert_eq!(
            store
                .count_offline_dictionary_entries(Some(&dir))
                .expect("count"),
            3
        );
        let hit = store
            .lookup_offline_dictionary("cliff", &dir)
            .expect("lookup")
            .expect("found");
        assert_eq!(hit.primary_translation, "скеля");
        assert_eq!(hit.variants[0].translations, vec!["скеля", "круча"]);
    }
}
