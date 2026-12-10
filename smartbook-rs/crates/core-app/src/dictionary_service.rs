//! Dictionary, tap-to-translate, vocabulary card, and word-status service.

use std::sync::Arc;

use core_model::{
    CoreResult, Direction, ExplainMode, KnownWord, ProviderLatency, TranslationOutcome,
    TranslationProviderKind, TranslationRequest, WordCard, WordStatus,
};
use core_storage::{NewWordCard, SqliteStore};
use core_text::normalize_word;
use core_translation::TranslationOrchestrator;

pub use crate::card_exporter::CardExportFormat;
use crate::offline_dict_importer::import_offline_dictionary_bytes;

/// Coordinates word/phrase translation, vocabulary cards, and known-word markers.
pub struct DictionaryService {
    store: Arc<SqliteStore>,
    translator: Arc<TranslationOrchestrator>,
}

impl DictionaryService {
    /// Create a `DictionaryService` backed by `store` and `translator`.
    pub fn new(store: Arc<SqliteStore>, translator: Arc<TranslationOrchestrator>) -> Self {
        Self { store, translator }
    }

    /// Translate a tapped word or selected phrase and increment book translation click stats.
    pub async fn translate_and_track(
        &self,
        req: TranslationRequest,
    ) -> CoreResult<TranslationOutcome> {
        self.translate_with_provider(req, None).await
    }

    /// Translate using an optional preferred provider (`google_direct`, `reverso_direct`, etc.).
    pub async fn translate_with_provider(
        &self,
        req: TranslationRequest,
        preferred: Option<TranslationProviderKind>,
    ) -> CoreResult<TranslationOutcome> {
        let outcome = self
            .translator
            .translate_with_preferred(&req, preferred)
            .await?;
        if let Some(book_id) = req.book_id {
            let _ = self.store.record_reading_progress(book_id, 0, 0, 1, false);
        }
        Ok(outcome)
    }

    /// Explain a word or phrase in context using AI BYOK or local dictionary summary.
    pub async fn explain_in_context(
        &self,
        text: &str,
        context_sentence: Option<&str>,
        direction: &Direction,
        mode: ExplainMode,
    ) -> CoreResult<String> {
        self.translator
            .explain_in_context(text, context_sentence, direction, mode)
            .await
    }

    /// Save a vocabulary card from a translation result and mark the word as `Learning`.
    pub fn save_card_from_outcome(
        &self,
        outcome: &TranslationOutcome,
        source_lang: &str,
        target_lang: &str,
        context_sentence: Option<String>,
        book_id: Option<i64>,
    ) -> CoreResult<WordCard> {
        let normalized = normalize_word(&outcome.source_text);
        let key = if normalized.is_empty() {
            outcome.source_text.trim().to_ascii_lowercase()
        } else {
            normalized
        };

        let card = self.store.save_word_card(&NewWordCard {
            word: outcome.source_text.clone(),
            normalized: key.clone(),
            translation: outcome.primary_translation.clone(),
            transcription: outcome.transcription.clone(),
            context_sentence,
            source_lang: source_lang.trim().to_ascii_lowercase(),
            target_lang: target_lang.trim().to_ascii_lowercase(),
            book_id,
        })?;

        let _ = self
            .store
            .set_word_status(&key, source_lang, WordStatus::Learning);
        Ok(card)
    }

    /// Mark a word's learning status (`New`, `Learning`, `Known`, `Ignored`).
    pub fn mark_word_status(
        &self,
        word: &str,
        source_lang: &str,
        status: WordStatus,
    ) -> CoreResult<()> {
        let normalized = normalize_word(word);
        let key = if normalized.is_empty() {
            word.trim().to_ascii_lowercase()
        } else {
            normalized
        };
        self.store.set_word_status(&key, source_lang, status)
    }

    /// List saved vocabulary cards.
    pub fn list_cards(&self, source_lang: Option<&str>, limit: usize) -> CoreResult<Vec<WordCard>> {
        self.store.list_word_cards(source_lang, limit)
    }

    /// Update an existing vocabulary card's translation, transcription, and context.
    pub fn update_card(
        &self,
        card_id: i64,
        translation: &str,
        transcription: Option<&str>,
        context_sentence: Option<&str>,
    ) -> CoreResult<WordCard> {
        self.store
            .update_word_card(card_id, translation, transcription, context_sentence)
    }

    /// List tracked word learning statuses (`New`, `Learning`, `Known`, `Ignored`) for `source_lang`.
    pub fn list_word_statuses(&self, source_lang: &str) -> CoreResult<Vec<KnownWord>> {
        self.store.list_word_statuses(source_lang)
    }

    /// Export saved vocabulary cards as CSV, Anki-compatible TSV, or plain TXT.
    pub fn export_cards(
        &self,
        source_lang: Option<&str>,
        format: CardExportFormat,
    ) -> CoreResult<String> {
        let cards = self.store.list_word_cards(source_lang, 10_000)?;
        Ok(crate::card_exporter::export_cards_to_string(&cards, format))
    }

    /// Delete a vocabulary card by ID.
    pub fn delete_card(&self, card_id: i64) -> CoreResult<()> {
        self.store.delete_word_card(card_id)
    }

    /// List vocabulary cards due for spaced-repetition review.
    pub fn list_due_review_cards(
        &self,
        source_lang: Option<&str>,
        limit: usize,
    ) -> CoreResult<Vec<WordCard>> {
        self.store.list_due_review_cards(source_lang, limit)
    }

    /// Record a flashcard review result and schedule the next review interval.
    pub fn record_card_review(&self, card_id: i64, remembered: bool) -> CoreResult<WordCard> {
        self.store.record_card_review(card_id, remembered)
    }

    /// Import offline dictionary entries from TSV or JSON bytes.
    pub fn import_offline_dictionary_bytes(
        &self,
        filename: &str,
        bytes: &[u8],
        source_lang: &str,
        target_lang: &str,
    ) -> CoreResult<usize> {
        import_offline_dictionary_bytes(&self.store, filename, bytes, source_lang, target_lang)
    }

    /// Count entries in the local offline dictionary.
    pub fn count_offline_dictionary_entries(
        &self,
        source_lang: Option<&str>,
        target_lang: Option<&str>,
    ) -> CoreResult<u64> {
        let direction = match (source_lang, target_lang) {
            (Some(s), Some(t)) => Some(Direction::new(s, t)),
            _ => None,
        };
        self.store
            .count_offline_dictionary_entries(direction.as_ref())
    }

    /// Snapshot current latency and failure counts for configured translation providers.
    pub fn provider_status(&self) -> Vec<ProviderLatency> {
        self.translator.latency_snapshot()
    }
}
