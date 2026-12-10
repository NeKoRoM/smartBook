//! UniFFI bindings exposing `SmartBookEngine` to Android Kotlin / Jetpack Compose.

mod ffi_engine;
mod ffi_models;

uniffi::setup_scaffolding!();

pub use ffi_engine::SmartBookEngine;
pub use ffi_models::{
    FfiAnnotatedWord, FfiBookFormat, FfiBookMeta, FfiBookmark, FfiByokConfig, FfiCardExportFormat,
    FfiChapterConfig, FfiEmphasisSpan, FfiError, FfiGlobalReadingStats, FfiGlobalSearchHit,
    FfiKnownWord, FfiMediaAsset, FfiNarratorMode, FfiParagraphHit, FfiProviderLatency,
    FfiReaderChapterView, FfiReaderParagraphView, FfiReaderSettings, FfiReaderTheme,
    FfiReadingStats, FfiTranslationOutcome, FfiTranslationVariant, FfiTtsItem, FfiWordCard,
    FfiWordFrequency, FfiWordStatus,
};
