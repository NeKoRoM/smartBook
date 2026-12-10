//! Dictionary, vocabulary card, and word-knowledge models.

use serde::{Deserialize, Serialize};

/// Learning status for a word encountered while reading.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash, Serialize, Deserialize)]
pub enum WordStatus {
    New,
    Learning,
    Known,
    Ignored,
}

/// Saved vocabulary card created from the reader translation sheet.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct WordCard {
    pub id: i64,
    pub word: String,
    pub normalized: String,
    pub translation: String,
    pub transcription: Option<String>,
    pub context_sentence: Option<String>,
    pub source_lang: String,
    pub target_lang: String,
    pub book_id: Option<i64>,
    pub created_at_epoch_ms: i64,
    pub review_count: u32,
    pub correct_count: u32,
    pub next_review_epoch_ms: i64,
}

/// Known-word marker tracked per language direction for reader highlighting.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct KnownWord {
    pub normalized: String,
    pub source_lang: String,
    pub status: WordStatus,
    pub updated_at_epoch_ms: i64,
}

/// Frequency entry for an unknown or learning word inside a book.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct WordFrequency {
    pub normalized: String,
    pub occurrences: u32,
    pub status: WordStatus,
}
