//! Vocabulary card, known-word status, and offline dictionary persistence.

use core_model::{
    CoreError, CoreResult, Direction, KnownWord, TranslationOutcome, TranslationProviderKind,
    TranslationVariant, WordCard, WordStatus,
};
use rusqlite::{params, OptionalExtension};

use crate::sqlite_schema::{map_sql_err, now_epoch_ms};
use crate::sqlite_store::SqliteStore;

/// Input payload for creating a new vocabulary card.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct NewWordCard {
    pub word: String,
    pub normalized: String,
    pub translation: String,
    pub transcription: Option<String>,
    pub context_sentence: Option<String>,
    pub source_lang: String,
    pub target_lang: String,
    pub book_id: Option<i64>,
}

/// Offline dictionary entry imported into SQLite for instant zero-network lookup.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct OfflineDictEntry {
    pub normalized_word: String,
    pub direction: Direction,
    pub primary_translation: String,
    pub transcription: Option<String>,
    pub variants: Vec<TranslationVariant>,
}

impl SqliteStore {
    /// Mark a normalized word's learning status (`New`, `Learning`, `Known`, `Ignored`).
    pub fn set_word_status(
        &self,
        normalized: &str,
        source_lang: &str,
        status: WordStatus,
    ) -> CoreResult<()> {
        let key = normalized.trim().to_ascii_lowercase();
        if key.is_empty() {
            return Err(CoreError::InvalidInput(
                "normalized word is empty".to_string(),
            ));
        }
        let lang = source_lang.trim().to_ascii_lowercase();
        let conn = self.lock_conn()?;
        conn.execute(
            "INSERT INTO known_words (normalized, source_lang, status, updated_at_epoch_ms)
             VALUES (?1, ?2, ?3, ?4)
             ON CONFLICT(normalized, source_lang) DO UPDATE SET
                 status = excluded.status,
                 updated_at_epoch_ms = excluded.updated_at_epoch_ms",
            params![key, lang, status_to_str(status), now_epoch_ms()],
        )
        .map_err(|err| map_sql_err("set_word_status", err))?;
        Ok(())
    }

    /// List all tracked word statuses for `source_lang`.
    pub fn list_word_statuses(&self, source_lang: &str) -> CoreResult<Vec<KnownWord>> {
        let lang = source_lang.trim().to_ascii_lowercase();
        let conn = self.lock_conn()?;
        let mut stmt = conn
            .prepare(
                "SELECT normalized, source_lang, status, updated_at_epoch_ms
                 FROM known_words WHERE source_lang = ?1",
            )
            .map_err(|err| map_sql_err("prepare list_word_statuses", err))?;

        let rows = stmt
            .query_map([lang], |row| {
                let status_str: String = row.get(2)?;
                Ok(KnownWord {
                    normalized: row.get(0)?,
                    source_lang: row.get(1)?,
                    status: str_to_status(&status_str),
                    updated_at_epoch_ms: row.get(3)?,
                })
            })
            .map_err(|err| map_sql_err("query list_word_statuses", err))?;

        rows.collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect list_word_statuses", err))
    }

    /// Save a new vocabulary card and return the persisted `WordCard`.
    pub fn save_word_card(&self, card: &NewWordCard) -> CoreResult<WordCard> {
        let now_ms = now_epoch_ms();
        let conn = self.lock_conn()?;
        conn.execute(
            "INSERT INTO word_cards (
                word, normalized, translation, transcription, context_sentence,
                source_lang, target_lang, book_id, created_at_epoch_ms
             ) VALUES (?1, ?2, ?3, ?4, ?5, ?6, ?7, ?8, ?9)",
            params![
                card.word,
                card.normalized,
                card.translation,
                card.transcription,
                card.context_sentence,
                card.source_lang,
                card.target_lang,
                card.book_id,
                now_ms,
            ],
        )
        .map_err(|err| map_sql_err("save_word_card", err))?;

        Ok(WordCard {
            id: conn.last_insert_rowid(),
            word: card.word.clone(),
            normalized: card.normalized.clone(),
            translation: card.translation.clone(),
            transcription: card.transcription.clone(),
            context_sentence: card.context_sentence.clone(),
            source_lang: card.source_lang.clone(),
            target_lang: card.target_lang.clone(),
            book_id: card.book_id,
            created_at_epoch_ms: now_ms,
            review_count: 0,
            correct_count: 0,
            next_review_epoch_ms: 0,
        })
    }

    /// List saved vocabulary cards ordered newest-first, optionally filtered by `source_lang`.
    pub fn list_word_cards(
        &self,
        source_lang: Option<&str>,
        limit: usize,
    ) -> CoreResult<Vec<WordCard>> {
        if limit == 0 {
            return Ok(Vec::new());
        }
        let conn = self.lock_conn()?;
        let sql = if source_lang.is_some() {
            "SELECT id, word, normalized, translation, transcription, context_sentence,
                    source_lang, target_lang, book_id, created_at_epoch_ms,
                    review_count, correct_count, next_review_epoch_ms
             FROM word_cards WHERE source_lang = ?1
             ORDER BY created_at_epoch_ms DESC, id DESC LIMIT ?2"
        } else {
            "SELECT id, word, normalized, translation, transcription, context_sentence,
                    source_lang, target_lang, book_id, created_at_epoch_ms,
                    review_count, correct_count, next_review_epoch_ms
             FROM word_cards
             ORDER BY created_at_epoch_ms DESC, id DESC LIMIT ?1"
        };

        let mut stmt = conn
            .prepare(sql)
            .map_err(|err| map_sql_err("prepare list_word_cards", err))?;

        let map_row = |row: &rusqlite::Row<'_>| {
            Ok(WordCard {
                id: row.get(0)?,
                word: row.get(1)?,
                normalized: row.get(2)?,
                translation: row.get(3)?,
                transcription: row.get(4)?,
                context_sentence: row.get(5)?,
                source_lang: row.get(6)?,
                target_lang: row.get(7)?,
                book_id: row.get(8)?,
                created_at_epoch_ms: row.get(9)?,
                review_count: row.get::<_, i64>(10)? as u32,
                correct_count: row.get::<_, i64>(11)? as u32,
                next_review_epoch_ms: row.get(12)?,
            })
        };

        let rows = match source_lang {
            Some(lang) => stmt.query_map(params![lang, limit as i64], map_row),
            None => stmt.query_map(params![limit as i64], map_row),
        }
        .map_err(|err| map_sql_err("query list_word_cards", err))?;

        rows.collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect list_word_cards", err))
    }

    /// List vocabulary cards due for spaced-repetition review (`next_review_epoch_ms <= now`).
    pub fn list_due_review_cards(
        &self,
        source_lang: Option<&str>,
        limit: usize,
    ) -> CoreResult<Vec<WordCard>> {
        if limit == 0 {
            return Ok(Vec::new());
        }
        let now_ms = now_epoch_ms();
        let conn = self.lock_conn()?;
        let sql = if source_lang.is_some() {
            "SELECT id, word, normalized, translation, transcription, context_sentence,
                    source_lang, target_lang, book_id, created_at_epoch_ms,
                    review_count, correct_count, next_review_epoch_ms
             FROM word_cards
             WHERE source_lang = ?1 AND next_review_epoch_ms <= ?2
             ORDER BY next_review_epoch_ms ASC, id ASC LIMIT ?3"
        } else {
            "SELECT id, word, normalized, translation, transcription, context_sentence,
                    source_lang, target_lang, book_id, created_at_epoch_ms,
                    review_count, correct_count, next_review_epoch_ms
             FROM word_cards
             WHERE next_review_epoch_ms <= ?1
             ORDER BY next_review_epoch_ms ASC, id ASC LIMIT ?2"
        };

        let mut stmt = conn
            .prepare(sql)
            .map_err(|err| map_sql_err("prepare list_due_review_cards", err))?;

        let rows = match source_lang {
            Some(lang) => stmt.query_map(params![lang, now_ms, limit as i64], map_word_card),
            None => stmt.query_map(params![now_ms, limit as i64], map_word_card),
        }
        .map_err(|err| map_sql_err("query list_due_review_cards", err))?;

        rows.collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect list_due_review_cards", err))
    }

    /// Record a flashcard review outcome (`remembered = true` advances interval, `false` resets).
    pub fn record_card_review(&self, card_id: i64, remembered: bool) -> CoreResult<WordCard> {
        let now_ms = now_epoch_ms();
        let conn = self.lock_conn()?;
        let existing: WordCard = conn
            .query_row(
                "SELECT id, word, normalized, translation, transcription, context_sentence,
                        source_lang, target_lang, book_id, created_at_epoch_ms,
                        review_count, correct_count, next_review_epoch_ms
                 FROM word_cards WHERE id = ?1",
                [card_id],
                map_word_card,
            )
            .optional()
            .map_err(|err| map_sql_err("get word_card for review", err))?
            .ok_or_else(|| CoreError::NotFound(format!("word card {card_id} not found")))?;

        let next_review_count = existing.review_count.saturating_add(1);
        let (next_correct, interval_ms) = if remembered {
            let streak = existing.correct_count.saturating_add(1);
            (streak, srs_interval_ms(streak))
        } else {
            (0, 10 * 60 * 1000)
        };
        let next_due = now_ms + interval_ms;

        conn.execute(
            "UPDATE word_cards
             SET review_count = ?1, correct_count = ?2, next_review_epoch_ms = ?3
             WHERE id = ?4",
            params![
                i64::from(next_review_count),
                i64::from(next_correct),
                next_due,
                card_id,
            ],
        )
        .map_err(|err| map_sql_err("update word_card review", err))?;

        Ok(WordCard {
            review_count: next_review_count,
            correct_count: next_correct,
            next_review_epoch_ms: next_due,
            ..existing
        })
    }

    /// Update an existing vocabulary card's translation, transcription, and context sentence.
    pub fn update_word_card(
        &self,
        card_id: i64,
        translation: &str,
        transcription: Option<&str>,
        context_sentence: Option<&str>,
    ) -> CoreResult<WordCard> {
        let trimmed = translation.trim();
        if trimmed.is_empty() {
            return Err(CoreError::InvalidInput(
                "card translation cannot be empty".to_string(),
            ));
        }
        let conn = self.lock_conn()?;
        let affected = conn
            .execute(
                "UPDATE word_cards
                 SET translation = ?1, transcription = ?2, context_sentence = ?3
                 WHERE id = ?4",
                params![trimmed, transcription, context_sentence, card_id],
            )
            .map_err(|err| map_sql_err("update_word_card", err))?;

        if affected == 0 {
            return Err(CoreError::NotFound(format!(
                "word card {card_id} not found"
            )));
        }

        conn.query_row(
            "SELECT id, word, normalized, translation, transcription, context_sentence,
                    source_lang, target_lang, book_id, created_at_epoch_ms,
                    review_count, correct_count, next_review_epoch_ms
             FROM word_cards WHERE id = ?1",
            [card_id],
            map_word_card,
        )
        .map_err(|err| map_sql_err("fetch updated word_card", err))
    }

    /// Delete a vocabulary card by ID.
    pub fn delete_word_card(&self, card_id: i64) -> CoreResult<()> {
        let conn = self.lock_conn()?;
        conn.execute("DELETE FROM word_cards WHERE id = ?1", [card_id])
            .map_err(|err| map_sql_err("delete_word_card", err))?;
        Ok(())
    }

    /// Bulk insert/update offline dictionary entries in a single transaction.
    pub fn insert_offline_dictionary_entries(
        &self,
        entries: &[OfflineDictEntry],
    ) -> CoreResult<usize> {
        let mut conn = self.lock_conn()?;
        let tx = conn
            .transaction()
            .map_err(|err| map_sql_err("begin offline_dict tx", err))?;
        let mut inserted = 0usize;
        for entry in entries {
            let variants_json = serde_json::to_string(&entry.variants)
                .map_err(|err| CoreError::Storage(format!("serialize variants: {err}")))?;
            tx.execute(
                "INSERT INTO offline_dictionary (
                    normalized_word, direction, primary_translation, transcription, variants_json
                 ) VALUES (?1, ?2, ?3, ?4, ?5)
                 ON CONFLICT(normalized_word, direction) DO UPDATE SET
                     primary_translation = excluded.primary_translation,
                     transcription = excluded.transcription,
                     variants_json = excluded.variants_json",
                params![
                    entry.normalized_word.trim().to_ascii_lowercase(),
                    entry.direction.key(),
                    entry.primary_translation,
                    entry.transcription,
                    variants_json,
                ],
            )
            .map_err(|err| map_sql_err("upsert offline_dictionary", err))?;
            inserted += 1;
        }
        tx.commit()
            .map_err(|err| map_sql_err("commit offline_dict tx", err))?;
        Ok(inserted)
    }

    /// Look up a single normalized word in the local offline SQLite dictionary.
    pub fn lookup_offline_dictionary(
        &self,
        normalized_word: &str,
        direction: &Direction,
    ) -> CoreResult<Option<TranslationOutcome>> {
        let key = normalized_word.trim().to_ascii_lowercase();
        if key.is_empty() {
            return Ok(None);
        }
        let conn = self.lock_conn()?;
        let row: Option<(String, Option<String>, String)> = conn
            .query_row(
                "SELECT primary_translation, transcription, variants_json
                 FROM offline_dictionary WHERE normalized_word = ?1 AND direction = ?2",
                params![key, direction.key()],
                |r| Ok((r.get(0)?, r.get(1)?, r.get(2)?)),
            )
            .optional()
            .map_err(|err| map_sql_err("lookup_offline_dictionary", err))?;

        let Some((primary_translation, transcription, variants_json)) = row else {
            return Ok(None);
        };
        let variants: Vec<TranslationVariant> =
            serde_json::from_str(&variants_json).unwrap_or_default();

        Ok(Some(TranslationOutcome {
            source_text: normalized_word.to_string(),
            primary_translation,
            transcription,
            variants,
            provider: TranslationProviderKind::OfflineDictionary,
            from_cache: true,
            latency_ms: 0,
        }))
    }

    /// Count entries in the local offline SQLite dictionary, optionally filtered by `direction`.
    pub fn count_offline_dictionary_entries(
        &self,
        direction: Option<&Direction>,
    ) -> CoreResult<u64> {
        let conn = self.lock_conn()?;
        let count: i64 = match direction {
            Some(dir) => conn.query_row(
                "SELECT COUNT(*) FROM offline_dictionary WHERE direction = ?1",
                [dir.key()],
                |r| r.get(0),
            ),
            None => conn.query_row("SELECT COUNT(*) FROM offline_dictionary", [], |r| r.get(0)),
        }
        .map_err(|err| map_sql_err("count_offline_dictionary_entries", err))?;
        Ok(count as u64)
    }
}

fn map_word_card(row: &rusqlite::Row<'_>) -> rusqlite::Result<WordCard> {
    Ok(WordCard {
        id: row.get(0)?,
        word: row.get(1)?,
        normalized: row.get(2)?,
        translation: row.get(3)?,
        transcription: row.get(4)?,
        context_sentence: row.get(5)?,
        source_lang: row.get(6)?,
        target_lang: row.get(7)?,
        book_id: row.get(8)?,
        created_at_epoch_ms: row.get(9)?,
        review_count: row.get::<_, i64>(10)? as u32,
        correct_count: row.get::<_, i64>(11)? as u32,
        next_review_epoch_ms: row.get(12)?,
    })
}

fn srs_interval_ms(correct_streak: u32) -> i64 {
    const HOUR_MS: i64 = 3_600_000;
    const DAY_MS: i64 = 86_400_000;
    match correct_streak {
        0 => 10 * 60 * 1000,
        1 => HOUR_MS,
        2 => 12 * HOUR_MS,
        3 => DAY_MS,
        4 => 3 * DAY_MS,
        5 => 7 * DAY_MS,
        6 => 14 * DAY_MS,
        _ => 30 * DAY_MS,
    }
}

fn status_to_str(status: WordStatus) -> &'static str {
    match status {
        WordStatus::New => "new",
        WordStatus::Learning => "learning",
        WordStatus::Known => "known",
        WordStatus::Ignored => "ignored",
    }
}

fn str_to_status(raw: &str) -> WordStatus {
    match raw {
        "learning" => WordStatus::Learning,
        "known" => WordStatus::Known,
        "ignored" => WordStatus::Ignored,
        _ => WordStatus::New,
    }
}
