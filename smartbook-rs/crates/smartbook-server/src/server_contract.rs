//! Typed HTTP request/response DTOs and fault-injection contracts for `smartbook-server`.

use core_model::{
    BookMeta, Bookmark, ChapterConfig, EmphasisSpan, ExplainMode, GlobalReadingStats, ReadingStats,
    TranslationOutcome, WordCard, WordFrequency, WordStatus,
};
use core_storage::ParagraphSearchHit;
use serde::{Deserialize, Serialize};

/// Fault simulation mode for testing client resilience and failover.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize)]
#[serde(rename_all = "snake_case")]
pub enum FaultMode {
    #[default]
    Healthy,
    Http503,
    UpdateStub,
    EmptyResponse,
}

/// Fault-injection configuration per translation provider endpoint.
#[derive(Debug, Clone, PartialEq, Eq, Default, Serialize, Deserialize)]
pub struct ProviderFaultConfig {
    pub google: FaultMode,
    pub reverso: FaultMode,
    pub deepl: FaultMode,
    pub openai: FaultMode,
    pub claude: FaultMode,
    pub artificial_delay_ms: u64,
}

/// Server health and catalog summary.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct HealthResponse {
    pub status: String,
    pub books_count: usize,
    pub cards_count: usize,
    pub fault_config: ProviderFaultConfig,
}

/// Standard JSON error payload.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct ErrorResponse {
    pub error: String,
}

/// Request body to import a UTF-8 text, FB2, or SB book.
#[derive(Debug, Clone, Deserialize)]
pub struct ImportBookRequest {
    pub filename: String,
    pub content: String,
    pub source_lang: Option<String>,
    pub target_lang: Option<String>,
}

/// Request body to save reading bookmark and progress.
#[derive(Debug, Clone, Deserialize)]
pub struct SaveBookmarkRequest {
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub scroll_offset_px: i32,
    pub delta_seconds: Option<u64>,
    pub words_read: Option<u32>,
    pub finished: Option<bool>,
}

/// Request body to add a paragraph highlight.
#[derive(Debug, Clone, Deserialize)]
pub struct AddHighlightRequest {
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub start_byte: u32,
    pub end_byte: u32,
    pub color_hex: String,
    pub note: Option<String>,
}

/// Response returned after creating a highlight.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct CreatedIdResponse {
    pub id: i64,
}

/// Request body to save a vocabulary card.
#[derive(Debug, Clone, Deserialize)]
pub struct SaveCardRequest {
    pub word: String,
    pub translation: String,
    pub transcription: Option<String>,
    pub context_sentence: Option<String>,
    pub source_lang: String,
    pub target_lang: String,
    pub book_id: Option<i64>,
}

/// Request body to update an existing vocabulary card.
#[derive(Debug, Clone, Deserialize)]
pub struct UpdateCardRequest {
    pub translation: String,
    pub transcription: Option<String>,
    pub context_sentence: Option<String>,
}

/// Request body to update editable book metadata.
#[derive(Debug, Clone, Deserialize)]
pub struct UpdateBookSettingsRequest {
    pub title: String,
    pub source_lang: String,
    pub target_lang: String,
    pub is_parallel: bool,
}

/// Request body to update a word's learning status.
#[derive(Debug, Clone, Deserialize)]
pub struct WordStatusRequest {
    pub word: String,
    pub source_lang: String,
    pub status: WordStatus,
}

/// Request body to bulk-seed the offline dictionary.
#[derive(Debug, Clone, Deserialize)]
pub struct OfflineDictSeedItem {
    pub word: String,
    pub from: String,
    pub to: String,
    pub translation: String,
    pub transcription: Option<String>,
}

/// Response for offline dictionary seeding.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct SeededCountResponse {
    pub inserted: usize,
}

/// Request body for SmartBook-compatible `POST /api/v1/statistics/time`.
#[derive(Debug, Clone, Deserialize)]
pub struct RecordStatsRequest {
    pub book_id: i64,
    pub delta_seconds: u64,
    pub words_read: u32,
    pub translation_clicks: u32,
    pub finished: bool,
}

/// Request body for `POST /api/v1/translate`.
#[derive(Debug, Clone, Deserialize)]
pub struct UnifiedTranslateRequest {
    pub text: String,
    pub from: String,
    pub to: String,
    pub context_sentence: Option<String>,
    pub book_id: Option<i64>,
    #[serde(default)]
    pub preferred_provider: Option<String>,
}

/// Response wrapper for book list.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct BooksResponse {
    pub books: Vec<BookMeta>,
}

/// Response wrapper for TOC.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct TocResponse {
    pub chapters: Vec<ChapterConfig>,
}

/// Response wrapper for FTS5 search hits.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct SearchResponse {
    pub hits: Vec<ParagraphSearchHit>,
}

/// Response wrapper for highlights.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct HighlightsResponse {
    pub highlights: Vec<EmphasisSpan>,
}

/// Response wrapper for cards.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct CardsResponse {
    pub cards: Vec<WordCard>,
}

/// Response wrapper for bookmark.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct BookmarkResponse {
    pub bookmark: Option<Bookmark>,
}

/// Response wrapper for unified translation.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct UnifiedTranslateResponse {
    pub outcome: TranslationOutcome,
}

/// Response wrapper for stats.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct StatsResponse {
    pub stats: ReadingStats,
}

/// Minimal chapter view DTO for REST JSON responses.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct ChapterJsonResponse {
    pub book_id: i64,
    pub chapter_path: String,
    pub chapter_title: String,
    pub source_lang: String,
    pub target_lang: String,
    pub is_parallel: bool,
    pub paragraphs_count: usize,
    pub paragraphs: Vec<ParagraphJsonDto>,
}

/// Paragraph JSON DTO.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct ParagraphJsonDto {
    pub index: u32,
    pub original: String,
    pub translation: Option<String>,
    pub is_heading: bool,
    pub words: Vec<AnnotatedWordJsonDto>,
}

/// Annotated word JSON DTO.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct AnnotatedWordJsonDto {
    pub start_byte: u32,
    pub end_byte: u32,
    pub surface: String,
    pub normalized: String,
    pub status: WordStatus,
}

/// Request body to record a spaced-repetition review (`POST /api/v1/cards/{id}/review`).
#[derive(Debug, Clone, Deserialize)]
pub struct CardReviewRequest {
    pub remembered: bool,
}

/// Global reading statistics wrapper (`GET /api/v1/statistics/global`).
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct GlobalStatsResponse {
    pub stats: GlobalReadingStats,
}

/// Request/response DTOs for `POST /api/v1/explain`.
#[derive(Debug, Clone, Deserialize)]
pub struct ExplainRequest {
    pub text: String,
    pub from: String,
    pub to: String,
    pub context_sentence: Option<String>,
    #[serde(default)]
    pub mode: ExplainMode,
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct ExplainResponse {
    pub explanation: String,
}

/// Request body to update a paragraph's parallel translation (`PUT /api/v1/books/{id}/chapters/paragraph`).
#[derive(Debug, Clone, Deserialize)]
pub struct UpdateParagraphTranslationRequest {
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub translation: Option<String>,
}

/// Top unknown/learning vocabulary words in a book (`GET /api/v1/books/{id}/vocabulary/top`).
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct TopWordsResponse {
    pub words: Vec<WordFrequency>,
}

/// Built-in starter catalog entry matching SmartBook's free curated library.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct CatalogBookEntry {
    pub slug: String,
    pub title: String,
    pub author: String,
    pub level: String,
    pub source_lang: String,
    pub target_lang: String,
    pub summary: String,
}

/// Response wrapper for `GET /api/v1/catalog`.
#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct CatalogResponse {
    pub books: Vec<CatalogBookEntry>,
}
