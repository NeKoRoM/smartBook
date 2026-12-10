//! UniFFI-exported `SmartBookEngine` facade for Android/desktop clients.

use std::path::Path;
use std::sync::Arc;
use std::time::Duration;

use core_app::{
    build_tts_queue, build_tts_queue_with_mode, DictionaryService, LibraryService,
    NewHighlightRequest, ReaderSession, SaveProgressRequest,
};
use core_model::{Direction, TranslationOutcome, TranslationProviderKind, TranslationRequest};
use core_storage::SqliteStore;
use core_translation::{
    ByokBackend, ByokKind, GoogleDirectBackend, LingvaDirectBackend, MyMemoryDirectBackend,
    ReversoDirectBackend, TranslationBackend, TranslationOrchestrator,
};

use crate::ffi_models::{
    FfiBookMeta, FfiByokConfig, FfiCardExportFormat, FfiChapterConfig, FfiEmphasisSpan, FfiError,
    FfiExplainMode, FfiGlobalReadingStats, FfiGlobalSearchHit, FfiKnownWord, FfiMediaAsset,
    FfiNarratorMode, FfiParagraphHit, FfiProviderLatency, FfiReaderChapterView, FfiReaderSettings,
    FfiReadingStats, FfiTranslationOutcome, FfiTtsItem, FfiWordCard, FfiWordFrequency,
    FfiWordStatus,
};

/// Main thread-safe SmartBook engine exposed via UniFFI.
#[derive(uniffi::Object)]
pub struct SmartBookEngine {
    runtime: tokio::runtime::Runtime,
    library: LibraryService,
    reader: ReaderSession,
    dictionary: DictionaryService,
}

#[uniffi::export]
impl SmartBookEngine {
    /// Open or create the SmartBook database at `db_path` with direct + optional BYOK backends.
    #[uniffi::constructor]
    pub fn open(db_path: String, byok_configs: Vec<FfiByokConfig>) -> Result<Self, FfiError> {
        Self::open_with_base_url(db_path, byok_configs, None)
    }

    /// Open SmartBook database with an optional custom translation server base URL (e.g. `http://10.0.2.2:8080`).
    #[uniffi::constructor]
    pub fn open_with_base_url(
        db_path: String,
        byok_configs: Vec<FfiByokConfig>,
        translate_base_url: Option<String>,
    ) -> Result<Self, FfiError> {
        let db_file = Path::new(&db_path);
        let store = Arc::new(SqliteStore::open(db_file)?);
        let media_dir = db_file
            .parent()
            .filter(|p| !p.as_os_str().is_empty())
            .unwrap_or_else(|| Path::new("."))
            .join("smartbook_media");
        let runtime = tokio::runtime::Builder::new_multi_thread()
            .worker_threads(2)
            .enable_all()
            .build()
            .map_err(|err| FfiError::Internal {
                detail: format!("tokio runtime init: {err}"),
            })?;

        let mut client_builder = reqwest::Client::builder().timeout(Duration::from_secs(12));
        if translate_base_url.is_some() {
            client_builder = client_builder.no_proxy();
        }
        let client = client_builder.build().map_err(|err| FfiError::Internal {
            detail: format!("http client init: {err}"),
        })?;

        let custom_base = translate_base_url
            .as_deref()
            .map(str::trim)
            .filter(|s| !s.is_empty());

        let mut backends: Vec<Arc<dyn TranslationBackend>> = match custom_base {
            Some(base) => vec![
                Arc::new(GoogleDirectBackend::with_base_url(client.clone(), base)),
                Arc::new(ReversoDirectBackend::with_base_url(client.clone(), base)),
            ],
            None => vec![
                Arc::new(GoogleDirectBackend::new(client.clone())),
                Arc::new(LingvaDirectBackend::new(client.clone())),
                Arc::new(MyMemoryDirectBackend::new(client.clone())),
                Arc::new(ReversoDirectBackend::new(client.clone())),
            ],
        };

        for cfg in byok_configs {
            if cfg.api_key.trim().is_empty() {
                continue;
            }
            let kind = match cfg.provider.trim().to_ascii_lowercase().as_str() {
                "deepl" => Some(ByokKind::DeepL),
                "openai" => Some(ByokKind::OpenAi {
                    model: cfg.model.unwrap_or_else(|| "gpt-4o-mini".to_string()),
                }),
                "claude" => Some(ByokKind::Claude {
                    model: cfg
                        .model
                        .unwrap_or_else(|| "claude-3-5-haiku-latest".to_string()),
                }),
                "openrouter" => Some(ByokKind::OpenRouter {
                    model: cfg
                        .model
                        .unwrap_or_else(|| "openai/gpt-4o-mini".to_string()),
                }),
                _ => None,
            };
            if let Some(byok_kind) = kind {
                let backend = match custom_base {
                    Some(base) => {
                        ByokBackend::with_base_url(client.clone(), byok_kind, cfg.api_key, base)
                    }
                    None => ByokBackend::new(client.clone(), byok_kind, cfg.api_key),
                };
                backends.push(Arc::new(backend));
            }
        }

        let orchestrator = Arc::new(TranslationOrchestrator::new(Arc::clone(&store), backends));
        Ok(Self {
            runtime,
            library: LibraryService::with_media_dir(Arc::clone(&store), media_dir),
            reader: ReaderSession::new(Arc::clone(&store)),
            dictionary: DictionaryService::new(store, orchestrator),
        })
    }

    /// Import a book from raw bytes (Android Storage Access Framework).
    pub fn import_book_bytes(
        &self,
        filename: String,
        bytes: Vec<u8>,
        default_source_lang: String,
        target_lang: String,
    ) -> Result<FfiBookMeta, FfiError> {
        let meta = self.library.import_book_bytes(
            &filename,
            &bytes,
            &default_source_lang,
            &target_lang,
        )?;
        Ok(meta.into())
    }

    /// List all imported books.
    pub fn list_books(&self) -> Result<Vec<FfiBookMeta>, FfiError> {
        Ok(self
            .library
            .list_books()?
            .into_iter()
            .map(Into::into)
            .collect())
    }

    /// Delete a book by ID.
    pub fn delete_book(&self, book_id: i64) -> Result<(), FfiError> {
        self.library.delete_book(book_id)?;
        Ok(())
    }

    /// List hierarchical chapters for a book.
    pub fn list_toc(&self, book_id: i64) -> Result<Vec<FfiChapterConfig>, FfiError> {
        Ok(self
            .library
            .list_toc(book_id)?
            .into_iter()
            .map(Into::into)
            .collect())
    }

    /// Open a chapter (or resume from bookmark when `chapter_path` is `None`).
    pub fn open_chapter(
        &self,
        book_id: i64,
        chapter_path: Option<String>,
    ) -> Result<FfiReaderChapterView, FfiError> {
        let view = self.reader.open_chapter(book_id, chapter_path.as_deref())?;
        Ok(view.into())
    }

    /// Save reading position and increment stats.
    #[allow(clippy::too_many_arguments)]
    pub fn save_progress(
        &self,
        book_id: i64,
        chapter_path: String,
        paragraph_index: u32,
        scroll_offset_px: i32,
        delta_seconds: u64,
        words_read: u32,
        finished: bool,
    ) -> Result<FfiReadingStats, FfiError> {
        let stats = self.reader.save_progress(SaveProgressRequest {
            book_id,
            chapter_path,
            paragraph_index,
            scroll_offset_px,
            delta_seconds,
            words_read,
            finished,
        })?;
        Ok(stats.into())
    }

    /// Add a highlight/emphasis span to a paragraph and return its generated ID.
    #[allow(clippy::too_many_arguments)]
    pub fn add_highlight(
        &self,
        book_id: i64,
        chapter_path: String,
        paragraph_index: u32,
        start_byte: u32,
        end_byte: u32,
        color_hex: String,
        note: Option<String>,
    ) -> Result<i64, FfiError> {
        let id = self.reader.add_highlight(NewHighlightRequest {
            book_id,
            chapter_path,
            paragraph_index,
            start_byte,
            end_byte,
            color_hex,
            note,
        })?;
        Ok(id)
    }

    /// Remove a highlight/emphasis span by ID.
    pub fn remove_highlight(&self, emphasis_id: i64) -> Result<(), FfiError> {
        self.reader.remove_highlight(emphasis_id)?;
        Ok(())
    }

    /// Search inside a book using SQLite FTS5.
    pub fn search_in_book(
        &self,
        book_id: i64,
        query: String,
        limit: u32,
    ) -> Result<Vec<FfiParagraphHit>, FfiError> {
        Ok(self
            .library
            .search_in_book(book_id, &query, limit as usize)?
            .into_iter()
            .map(Into::into)
            .collect())
    }

    /// Translate a tapped word or selected phrase.
    pub fn translate_text(
        &self,
        text: String,
        source_lang: String,
        target_lang: String,
        context_sentence: Option<String>,
        book_id: Option<i64>,
        is_single_word: bool,
    ) -> Result<FfiTranslationOutcome, FfiError> {
        self.translate_text_with_provider(
            text,
            source_lang,
            target_lang,
            context_sentence,
            book_id,
            is_single_word,
            None,
        )
    }

    /// Translate a tapped word or phrase, optionally prioritizing a specific provider ID.
    #[allow(clippy::too_many_arguments)]
    pub fn translate_text_with_provider(
        &self,
        text: String,
        source_lang: String,
        target_lang: String,
        context_sentence: Option<String>,
        book_id: Option<i64>,
        is_single_word: bool,
        provider_id: Option<String>,
    ) -> Result<FfiTranslationOutcome, FfiError> {
        let preferred = provider_id.as_deref().and_then(parse_provider_kind);
        let req = TranslationRequest {
            text,
            direction: Direction::new(source_lang, target_lang),
            context_sentence,
            book_id,
            is_single_word,
        };
        let out = self
            .runtime
            .block_on(self.dictionary.translate_with_provider(req, preferred))?;
        Ok(out.into())
    }

    /// Explain grammar, nuance, and meaning of `text` in `context_sentence` for `mode`.
    pub fn explain_in_context(
        &self,
        text: String,
        source_lang: String,
        target_lang: String,
        context_sentence: Option<String>,
        mode: FfiExplainMode,
    ) -> Result<String, FfiError> {
        let dir = Direction::new(source_lang, target_lang);
        let explanation = self.runtime.block_on(self.dictionary.explain_in_context(
            &text,
            context_sentence.as_deref(),
            &dir,
            mode.into(),
        ))?;
        Ok(explanation)
    }

    /// Save a vocabulary card from a translation result.
    #[allow(clippy::too_many_arguments)]
    pub fn save_word_card(
        &self,
        word: String,
        translation: String,
        transcription: Option<String>,
        context_sentence: Option<String>,
        source_lang: String,
        target_lang: String,
        book_id: Option<i64>,
    ) -> Result<FfiWordCard, FfiError> {
        let outcome = TranslationOutcome {
            source_text: word,
            primary_translation: translation,
            transcription,
            variants: Vec::new(),
            provider: TranslationProviderKind::LocalCache,
            from_cache: true,
            latency_ms: 0,
        };
        let card = self.dictionary.save_card_from_outcome(
            &outcome,
            &source_lang,
            &target_lang,
            context_sentence,
            book_id,
        )?;
        Ok(card.into())
    }

    /// Mark a word's learning status (`New`, `Learning`, `Known`, `Ignored`).
    pub fn mark_word_status(
        &self,
        word: String,
        source_lang: String,
        status: FfiWordStatus,
    ) -> Result<(), FfiError> {
        self.dictionary
            .mark_word_status(&word, &source_lang, status.into())?;
        Ok(())
    }

    /// List saved vocabulary cards.
    pub fn list_word_cards(
        &self,
        source_lang: Option<String>,
        limit: u32,
    ) -> Result<Vec<FfiWordCard>, FfiError> {
        Ok(self
            .dictionary
            .list_cards(source_lang.as_deref(), limit as usize)?
            .into_iter()
            .map(Into::into)
            .collect())
    }

    /// Delete a vocabulary card by ID.
    pub fn delete_word_card(&self, card_id: i64) -> Result<(), FfiError> {
        self.dictionary.delete_card(card_id)?;
        Ok(())
    }

    /// Update an existing vocabulary card's translation, transcription, and context sentence.
    pub fn update_word_card(
        &self,
        card_id: i64,
        translation: String,
        transcription: Option<String>,
        context_sentence: Option<String>,
    ) -> Result<FfiWordCard, FfiError> {
        Ok(self
            .dictionary
            .update_card(
                card_id,
                &translation,
                transcription.as_deref(),
                context_sentence.as_deref(),
            )?
            .into())
    }

    /// Export saved vocabulary cards in CSV, Anki TSV, or plain TXT format.
    pub fn export_word_cards(
        &self,
        source_lang: Option<String>,
        format: FfiCardExportFormat,
    ) -> Result<String, FfiError> {
        Ok(self
            .dictionary
            .export_cards(source_lang.as_deref(), format.into())?)
    }

    /// List tracked word statuses (`New`, `Learning`, `Known`, `Ignored`) for `source_lang`.
    pub fn list_word_statuses(&self, source_lang: String) -> Result<Vec<FfiKnownWord>, FfiError> {
        Ok(self
            .dictionary
            .list_word_statuses(&source_lang)?
            .into_iter()
            .map(Into::into)
            .collect())
    }

    /// List all highlight/emphasis spans across all chapters of a book.
    pub fn list_all_highlights(&self, book_id: i64) -> Result<Vec<FfiEmphasisSpan>, FfiError> {
        Ok(self
            .reader
            .list_all_highlights(book_id)?
            .into_iter()
            .map(Into::into)
            .collect())
    }

    /// Fetch reading statistics for a book.
    pub fn get_reading_stats(&self, book_id: i64) -> Result<FfiReadingStats, FfiError> {
        Ok(self.library.get_reading_stats(book_id)?.into())
    }

    /// Fetch reading statistics for all books.
    pub fn list_all_reading_stats(&self) -> Result<Vec<FfiReadingStats>, FfiError> {
        Ok(self
            .library
            .list_all_reading_stats()?
            .into_iter()
            .map(Into::into)
            .collect())
    }

    /// Fetch aggregated reading statistics across the entire library.
    pub fn get_global_reading_stats(&self) -> Result<FfiGlobalReadingStats, FfiError> {
        Ok(self.library.get_global_reading_stats()?.into())
    }

    /// List vocabulary cards due for spaced-repetition review.
    pub fn list_due_review_cards(
        &self,
        source_lang: Option<String>,
        limit: u32,
    ) -> Result<Vec<FfiWordCard>, FfiError> {
        Ok(self
            .dictionary
            .list_due_review_cards(source_lang.as_deref(), limit as usize)?
            .into_iter()
            .map(Into::into)
            .collect())
    }

    /// Record a flashcard review outcome (`remembered = true` or `false`).
    pub fn record_card_review(
        &self,
        card_id: i64,
        remembered: bool,
    ) -> Result<FfiWordCard, FfiError> {
        Ok(self
            .dictionary
            .record_card_review(card_id, remembered)?
            .into())
    }

    /// Import offline dictionary entries from TSV or JSON bytes.
    pub fn import_offline_dictionary_bytes(
        &self,
        filename: String,
        bytes: Vec<u8>,
        source_lang: String,
        target_lang: String,
    ) -> Result<u32, FfiError> {
        let count = self.dictionary.import_offline_dictionary_bytes(
            &filename,
            &bytes,
            &source_lang,
            &target_lang,
        )?;
        Ok(count as u32)
    }

    /// Count entries in the local offline dictionary.
    pub fn count_offline_dictionary_entries(
        &self,
        source_lang: Option<String>,
        target_lang: Option<String>,
    ) -> Result<u64, FfiError> {
        Ok(self
            .dictionary
            .count_offline_dictionary_entries(source_lang.as_deref(), target_lang.as_deref())?)
    }

    /// Return current latency and failure counters for configured translation providers.
    pub fn provider_status(&self) -> Vec<FfiProviderLatency> {
        self.dictionary
            .provider_status()
            .into_iter()
            .map(Into::into)
            .collect()
    }

    /// Build a TTS queue for a chapter starting at `start_paragraph`.
    pub fn build_tts_queue(
        &self,
        book_id: i64,
        chapter_path: String,
        start_paragraph: u32,
    ) -> Result<Vec<FfiTtsItem>, FfiError> {
        let chapter = self.reader.open_chapter(book_id, Some(&chapter_path))?;
        Ok(build_tts_queue(&chapter, start_paragraph)
            .into_iter()
            .map(Into::into)
            .collect())
    }

    /// Build a TTS queue using a specific SmartBook `NarratorMode`.
    pub fn build_tts_queue_with_mode(
        &self,
        book_id: i64,
        chapter_path: String,
        start_paragraph: u32,
        mode: FfiNarratorMode,
    ) -> Result<Vec<FfiTtsItem>, FfiError> {
        let chapter = self.reader.open_chapter(book_id, Some(&chapter_path))?;
        Ok(
            build_tts_queue_with_mode(&chapter, start_paragraph, mode.into())
                .into_iter()
                .map(Into::into)
                .collect(),
        )
    }

    /// Load persisted reader settings.
    pub fn get_reader_settings(&self) -> Result<FfiReaderSettings, FfiError> {
        Ok(self.reader.get_settings()?.into())
    }

    /// Save reader settings.
    pub fn save_reader_settings(&self, settings: FfiReaderSettings) -> Result<(), FfiError> {
        self.reader.save_settings(&settings.into())?;
        Ok(())
    }

    /// Update editable book metadata (`title`, `source_lang`, `target_lang`, `is_parallel`).
    pub fn update_book_settings(
        &self,
        book_id: i64,
        title: String,
        source_lang: String,
        target_lang: String,
        is_parallel: bool,
    ) -> Result<FfiBookMeta, FfiError> {
        Ok(self
            .library
            .update_book_settings(book_id, &title, &source_lang, &target_lang, is_parallel)?
            .into())
    }

    /// Fetch raw cover image bytes stored for `book_id`.
    pub fn get_book_cover(&self, book_id: i64) -> Result<Option<Vec<u8>>, FfiError> {
        Ok(self.library.get_book_cover(book_id)?)
    }

    /// Fetch an embedded illustration/media asset for `book_id`.
    pub fn get_book_media(
        &self,
        book_id: i64,
        media_id: String,
    ) -> Result<Option<FfiMediaAsset>, FfiError> {
        Ok(self
            .library
            .get_book_media(book_id, &media_id)?
            .map(Into::into))
    }

    /// Full-text search across all imported books in the library.
    pub fn search_all_books(
        &self,
        query: String,
        limit: u32,
    ) -> Result<Vec<FfiGlobalSearchHit>, FfiError> {
        Ok(self
            .library
            .search_all_books(&query, limit as usize)?
            .into_iter()
            .map(Into::into)
            .collect())
    }

    /// Export a stored book as SmartBook `.sb` JSON.
    pub fn export_book_sb_json(&self, book_id: i64) -> Result<String, FfiError> {
        Ok(self.library.export_book_sb_json(book_id)?)
    }

    /// Update or clear the parallel translation of a single paragraph (Parallator).
    pub fn update_paragraph_translation(
        &self,
        book_id: i64,
        chapter_path: String,
        paragraph_index: u32,
        translation: Option<String>,
    ) -> Result<(), FfiError> {
        self.library.update_paragraph_translation(
            book_id,
            &chapter_path,
            paragraph_index,
            translation.as_deref(),
        )?;
        Ok(())
    }

    /// Compute the top unknown/learning words in `book_id` sorted by frequency.
    pub fn top_unknown_words(
        &self,
        book_id: i64,
        limit: u32,
    ) -> Result<Vec<FfiWordFrequency>, FfiError> {
        Ok(self
            .library
            .top_unknown_words(book_id, limit as usize)?
            .into_iter()
            .map(Into::into)
            .collect())
    }
}

fn parse_provider_kind(id: &str) -> Option<TranslationProviderKind> {
    match id.trim().to_ascii_lowercase().as_str() {
        "offline_dict" | "offline" => Some(TranslationProviderKind::OfflineDictionary),
        "google_direct" | "google" => Some(TranslationProviderKind::GoogleDirect),
        "lingva_direct" | "lingva" => Some(TranslationProviderKind::LingvaDirect),
        "mymemory_direct" | "mymemory" => Some(TranslationProviderKind::MyMemoryDirect),
        "reverso_direct" | "reverso" => Some(TranslationProviderKind::ReversoDirect),
        "deepl_byok" | "deepl" => Some(TranslationProviderKind::DeeplByok),
        "openai_byok" | "openai" => Some(TranslationProviderKind::OpenAiByok),
        "claude_byok" | "claude" => Some(TranslationProviderKind::ClaudeByok),
        "openrouter_byok" | "openrouter" => Some(TranslationProviderKind::OpenRouterByok),
        _ => None,
    }
}
