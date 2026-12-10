//! SQLite + FTS5 persistence layer for SmartBook books, progress, vocabulary, and translation caches.

mod book_store;
mod dictionary_store;
mod settings_store;
mod sqlite_schema;
mod sqlite_store;
mod translation_cache_store;

#[cfg(test)]
mod storage_tests;

pub use book_store::{GlobalSearchHit, ParagraphSearchHit};
pub use dictionary_store::{NewWordCard, OfflineDictEntry};
pub use sqlite_store::SqliteStore;
