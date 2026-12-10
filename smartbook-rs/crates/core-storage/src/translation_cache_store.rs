//! Persistent translation cache stored in SQLite.

use core_model::{
    CoreError, CoreResult, Direction, TranslationOutcome, TranslationProviderKind,
    TranslationVariant,
};
use rusqlite::{params, OptionalExtension};

use crate::sqlite_schema::{map_sql_err, now_epoch_ms};
use crate::sqlite_store::SqliteStore;

impl SqliteStore {
    /// Look up a previously cached translation for `source_text` and `direction`.
    pub fn get_cached_translation(
        &self,
        source_text: &str,
        direction: &Direction,
    ) -> CoreResult<Option<TranslationOutcome>> {
        let key = normalize_cache_key(source_text);
        if key.is_empty() {
            return Ok(None);
        }
        let conn = self.lock_conn()?;
        let row: Option<(String, Option<String>, String)> = conn
            .query_row(
                "SELECT primary_translation, transcription, variants_json
                 FROM translation_cache WHERE normalized_text = ?1 AND direction = ?2",
                params![key, direction.key()],
                |r| Ok((r.get(0)?, r.get(1)?, r.get(2)?)),
            )
            .optional()
            .map_err(|err| map_sql_err("get_cached_translation", err))?;

        let Some((primary_translation, transcription, variants_json)) = row else {
            return Ok(None);
        };
        let variants: Vec<TranslationVariant> =
            serde_json::from_str(&variants_json).unwrap_or_default();

        Ok(Some(TranslationOutcome {
            source_text: source_text.to_string(),
            primary_translation,
            transcription,
            variants,
            provider: TranslationProviderKind::LocalCache,
            from_cache: true,
            latency_ms: 0,
        }))
    }

    /// Store or update a translation result in SQLite cache.
    pub fn put_cached_translation(
        &self,
        source_text: &str,
        direction: &Direction,
        outcome: &TranslationOutcome,
    ) -> CoreResult<()> {
        let key = normalize_cache_key(source_text);
        if key.is_empty() {
            return Ok(());
        }
        let variants_json = serde_json::to_string(&outcome.variants)
            .map_err(|err| CoreError::Storage(format!("serialize variants: {err}")))?;
        let conn = self.lock_conn()?;
        conn.execute(
            "INSERT INTO translation_cache (
                normalized_text, direction, primary_translation,
                transcription, variants_json, provider, updated_at_epoch_ms
             ) VALUES (?1, ?2, ?3, ?4, ?5, ?6, ?7)
             ON CONFLICT(normalized_text, direction) DO UPDATE SET
                 primary_translation = excluded.primary_translation,
                 transcription = excluded.transcription,
                 variants_json = excluded.variants_json,
                 provider = excluded.provider,
                 updated_at_epoch_ms = excluded.updated_at_epoch_ms",
            params![
                key,
                direction.key(),
                outcome.primary_translation,
                outcome.transcription,
                variants_json,
                outcome.provider.id(),
                now_epoch_ms(),
            ],
        )
        .map_err(|err| map_sql_err("put_cached_translation", err))?;
        Ok(())
    }
}

fn normalize_cache_key(text: &str) -> String {
    text.split_whitespace()
        .collect::<Vec<_>>()
        .join(" ")
        .to_lowercase()
}
