//! High-level SmartBook application services coordinating parsing, SQLite storage, and translation.

mod card_exporter;
mod dictionary_service;
mod library_service;
mod offline_dict_importer;
mod reader_session;
mod tts_queue;

#[cfg(test)]
mod app_tests;

pub use card_exporter::CardExportFormat;
pub use dictionary_service::DictionaryService;
pub use library_service::LibraryService;
pub use reader_session::{
    AnnotatedWord, NewHighlightRequest, ReaderChapterView, ReaderParagraphView, ReaderSession,
    SaveProgressRequest,
};
pub use tts_queue::{build_tts_queue, build_tts_queue_with_mode, TtsItem};
