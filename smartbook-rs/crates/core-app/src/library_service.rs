//! Book import, library catalog, TOC, and FTS5 search service.

use std::path::{Path, PathBuf};
use std::sync::Arc;

use core_model::{
    BookMeta, ChapterConfig, CoreError, CoreResult, GlobalReadingStats, MediaAsset, ReadingStats,
    WordFrequency,
};
use core_parsers::{compute_sha256_hex, load_book_from_bytes, load_book_from_path};
use core_storage::{GlobalSearchHit, ParagraphSearchHit, SqliteStore};

/// Manages the user's imported book library.
pub struct LibraryService {
    store: Arc<SqliteStore>,
    media_dir: Option<PathBuf>,
}

impl LibraryService {
    /// Create a `LibraryService` backed by `store`.
    pub fn new(store: Arc<SqliteStore>) -> Self {
        Self {
            store,
            media_dir: None,
        }
    }

    /// Create a `LibraryService` that persists extracted book covers under `media_dir`.
    pub fn with_media_dir(store: Arc<SqliteStore>, media_dir: PathBuf) -> Self {
        Self {
            store,
            media_dir: Some(media_dir),
        }
    }

    /// Parse and import a book from a filesystem path.
    pub fn import_book_file(
        &self,
        path: &Path,
        default_source_lang: &str,
        target_lang: &str,
    ) -> CoreResult<BookMeta> {
        let bytes = std::fs::read(path).map_err(|err| CoreError::Io(err.to_string()))?;
        let hash = compute_sha256_hex(&bytes);
        let mut doc = load_book_from_path(path, default_source_lang)?;
        if doc.target_lang.trim().is_empty() {
            doc.target_lang = target_lang.trim().to_ascii_lowercase();
        }
        let filename = path
            .file_name()
            .and_then(|n| n.to_str())
            .unwrap_or("book.txt");
        let cover_path = self.persist_cover_if_present(&hash, doc.cover_bytes.as_deref());
        self.store
            .import_book(&doc, filename, &hash, cover_path.as_deref())
    }

    /// Parse and import a book from in-memory bytes (e.g., Android SAF `ContentResolver` stream).
    pub fn import_book_bytes(
        &self,
        filename: &str,
        bytes: &[u8],
        default_source_lang: &str,
        target_lang: &str,
    ) -> CoreResult<BookMeta> {
        let hash = compute_sha256_hex(bytes);
        let mut doc = load_book_from_bytes(filename, bytes, default_source_lang)?;
        if doc.target_lang.trim().is_empty() {
            doc.target_lang = target_lang.trim().to_ascii_lowercase();
        }
        let cover_path = self.persist_cover_if_present(&hash, doc.cover_bytes.as_deref());
        self.store
            .import_book(&doc, filename, &hash, cover_path.as_deref())
    }

    fn persist_cover_if_present(&self, hash: &str, cover_bytes: Option<&[u8]>) -> Option<String> {
        let (dir, bytes) = (self.media_dir.as_ref()?, cover_bytes?);
        if bytes.is_empty() {
            return None;
        }
        let covers_dir = dir.join("covers");
        if std::fs::create_dir_all(&covers_dir).is_err() {
            return None;
        }
        let ext = detect_image_extension(bytes);
        let out_path = covers_dir.join(format!("{hash}.{ext}"));
        if !out_path.exists() && std::fs::write(&out_path, bytes).is_err() {
            return None;
        }
        Some(out_path.to_string_lossy().into_owned())
    }

    /// List all imported books ordered newest-first.
    pub fn list_books(&self) -> CoreResult<Vec<BookMeta>> {
        self.store.list_books()
    }

    /// Fetch metadata for a single book.
    pub fn get_book(&self, book_id: i64) -> CoreResult<Option<BookMeta>> {
        self.store.get_book(book_id)
    }

    /// Delete a book from the library.
    pub fn delete_book(&self, book_id: i64) -> CoreResult<()> {
        self.store.delete_book(book_id)
    }

    /// Update editable book metadata (`title`, `source_lang`, `target_lang`, `is_parallel`).
    pub fn update_book_settings(
        &self,
        book_id: i64,
        title: &str,
        source_lang: &str,
        target_lang: &str,
        is_parallel: bool,
    ) -> CoreResult<BookMeta> {
        self.store
            .update_book_settings(book_id, title, source_lang, target_lang, is_parallel)
    }

    /// Fetch raw cover image bytes stored for `book_id`.
    pub fn get_book_cover(&self, book_id: i64) -> CoreResult<Option<Vec<u8>>> {
        self.store.get_book_cover(book_id)
    }

    /// Fetch an embedded illustration/media asset for `book_id`.
    pub fn get_book_media(&self, book_id: i64, media_id: &str) -> CoreResult<Option<MediaAsset>> {
        self.store.get_book_media(book_id, media_id)
    }

    /// Return the hierarchical chapter TOC for `book_id`.
    pub fn list_toc(&self, book_id: i64) -> CoreResult<Vec<ChapterConfig>> {
        self.store.list_chapter_configs(book_id)
    }

    /// Full-text search inside a book.
    pub fn search_in_book(
        &self,
        book_id: i64,
        query: &str,
        limit: usize,
    ) -> CoreResult<Vec<ParagraphSearchHit>> {
        self.store.search_book_text(book_id, query, limit)
    }

    /// Full-text search across all books in the library.
    pub fn search_all_books(&self, query: &str, limit: usize) -> CoreResult<Vec<GlobalSearchHit>> {
        self.store.search_all_books(query, limit)
    }

    /// Export a stored book as SmartBook `.sb` JSON.
    pub fn export_book_sb_json(&self, book_id: i64) -> CoreResult<String> {
        self.store.export_book_sb_json(book_id)
    }

    /// Update or clear the parallel translation of a single paragraph (Parallator).
    pub fn update_paragraph_translation(
        &self,
        book_id: i64,
        chapter_path: &str,
        paragraph_index: u32,
        translation: Option<&str>,
    ) -> CoreResult<()> {
        self.store
            .update_paragraph_translation(book_id, chapter_path, paragraph_index, translation)
    }

    /// Compute the top unknown/learning words in `book_id` sorted by frequency.
    pub fn top_unknown_words(&self, book_id: i64, limit: usize) -> CoreResult<Vec<WordFrequency>> {
        self.store.top_unknown_words(book_id, limit)
    }

    /// Fetch reading statistics for a book.
    pub fn get_reading_stats(&self, book_id: i64) -> CoreResult<ReadingStats> {
        self.store.get_reading_stats(book_id)
    }

    /// Fetch reading statistics for all books in the library.
    pub fn list_all_reading_stats(&self) -> CoreResult<Vec<ReadingStats>> {
        self.store.list_all_reading_stats()
    }

    /// Fetch aggregated reading statistics across the entire library.
    pub fn get_global_reading_stats(&self) -> CoreResult<GlobalReadingStats> {
        self.store.get_global_reading_stats()
    }
}

fn detect_image_extension(bytes: &[u8]) -> &'static str {
    if bytes.starts_with(b"\x89PNG\r\n\x1a\n") {
        return "png";
    }
    if bytes.len() >= 12 && &bytes[..4] == b"RIFF" && &bytes[8..12] == b"WEBP" {
        return "webp";
    }
    "jpg"
}
