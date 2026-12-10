//! Core domain models and typed error definitions for SmartBook.

pub mod book_model;
pub mod core_error;
pub mod dictionary_model;
pub mod translation_model;

pub use book_model::{
    BookDocument, BookFormat, BookMeta, Bookmark, Chapter, ChapterConfig, EmphasisSpan,
    GlobalReadingStats, MediaAsset, NarratorMode, Paragraph, ReaderSettings, ReaderTheme,
    ReadingStats, WordSpan,
};
pub use core_error::{CoreError, CoreResult};
pub use dictionary_model::{KnownWord, WordCard, WordFrequency, WordStatus};
pub use translation_model::{
    Direction, ExplainMode, ProviderLatency, TranslationOutcome, TranslationProviderKind,
    TranslationRequest, TranslationVariant,
};
