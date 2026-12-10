//! Lazy chapter loading, word-knowledge annotation, bookmarks, and highlights.

use std::collections::HashMap;
use std::sync::Arc;

use core_model::{
    Bookmark, CoreError, CoreResult, EmphasisSpan, ReaderSettings, ReadingStats, WordSpan,
    WordStatus,
};
use core_storage::SqliteStore;

/// Word token enriched with the user's current learning status.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct AnnotatedWord {
    pub span: WordSpan,
    pub status: WordStatus,
}

/// Paragraph ready for reader rendering with word statuses and user highlights.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct ReaderParagraphView {
    pub index: u32,
    pub original: String,
    pub translation: Option<String>,
    pub image_ref: Option<String>,
    pub is_heading: bool,
    pub words: Vec<AnnotatedWord>,
    pub emphases: Vec<EmphasisSpan>,
}

/// Complete chapter payload returned to the UI.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct ReaderChapterView {
    pub book_id: i64,
    pub chapter_path: String,
    pub chapter_title: String,
    pub source_lang: String,
    pub target_lang: String,
    pub is_parallel: bool,
    pub paragraphs: Vec<ReaderParagraphView>,
    pub bookmark: Option<Bookmark>,
}

/// Input parameters for saving reading progress and bookmark position.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct SaveProgressRequest {
    pub book_id: i64,
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub scroll_offset_px: i32,
    pub delta_seconds: u64,
    pub words_read: u32,
    pub finished: bool,
}

/// Input parameters for adding a paragraph highlight.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct NewHighlightRequest {
    pub book_id: i64,
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub start_byte: u32,
    pub end_byte: u32,
    pub color_hex: String,
    pub note: Option<String>,
}

/// Coordinates chapter reading, bookmarks, and highlights.
pub struct ReaderSession {
    store: Arc<SqliteStore>,
}

impl ReaderSession {
    /// Create a `ReaderSession` backed by `store`.
    pub fn new(store: Arc<SqliteStore>) -> Self {
        Self { store }
    }

    /// Open a chapter by path, or resume from the saved bookmark / first TOC chapter when `None`.
    pub fn open_chapter(
        &self,
        book_id: i64,
        chapter_path: Option<&str>,
    ) -> CoreResult<ReaderChapterView> {
        let book = self
            .store
            .get_book(book_id)?
            .ok_or_else(|| CoreError::NotFound(format!("book {book_id} not found")))?;

        let bookmark = self.store.get_bookmark(book_id)?;
        let resolved_path = match chapter_path {
            Some(path) if !path.trim().is_empty() => path.to_string(),
            _ => match &bookmark {
                Some(bm) => bm.chapter_path.clone(),
                None => {
                    let toc = self.store.list_chapter_configs(book_id)?;
                    toc.first()
                        .map(|c| c.path.clone())
                        .ok_or_else(|| CoreError::NotFound("book has no chapters".to_string()))?
                }
            },
        };

        let chapter = self
            .store
            .get_chapter(book_id, &resolved_path)?
            .ok_or_else(|| CoreError::NotFound(format!("chapter `{resolved_path}` not found")))?;

        let known_list = self.store.list_word_statuses(&book.source_lang)?;
        let status_map: HashMap<String, WordStatus> = known_list
            .into_iter()
            .map(|k| (k.normalized, k.status))
            .collect();

        let all_emphases = self.store.list_emphases(book_id, &resolved_path)?;
        let mut emphases_by_para: HashMap<u32, Vec<EmphasisSpan>> = HashMap::new();
        for emp in all_emphases {
            emphases_by_para
                .entry(emp.paragraph_index)
                .or_default()
                .push(emp);
        }

        let paragraphs = chapter
            .paragraphs
            .into_iter()
            .map(|p| {
                let words = p
                    .words
                    .into_iter()
                    .map(|span| {
                        let status = status_map
                            .get(&span.normalized)
                            .copied()
                            .unwrap_or(WordStatus::New);
                        AnnotatedWord { span, status }
                    })
                    .collect();
                let emphases = emphases_by_para.remove(&p.index).unwrap_or_default();
                ReaderParagraphView {
                    index: p.index,
                    original: p.original,
                    translation: p.translation,
                    image_ref: p.image_ref,
                    is_heading: p.is_heading,
                    words,
                    emphases,
                }
            })
            .collect();

        Ok(ReaderChapterView {
            book_id,
            chapter_path: chapter.path,
            chapter_title: chapter.title,
            source_lang: book.source_lang,
            target_lang: book.target_lang,
            is_parallel: book.is_parallel,
            paragraphs,
            bookmark,
        })
    }

    /// Persist bookmark position and increment reading statistics.
    pub fn save_progress(&self, req: SaveProgressRequest) -> CoreResult<ReadingStats> {
        let bm = Bookmark {
            book_id: req.book_id,
            chapter_path: req.chapter_path,
            paragraph_index: req.paragraph_index,
            scroll_offset_px: req.scroll_offset_px,
            updated_at_epoch_ms: chrono::Utc::now().timestamp_millis(),
        };
        self.store.save_bookmark(&bm)?;
        self.store.record_reading_progress(
            req.book_id,
            req.delta_seconds,
            req.words_read,
            0,
            req.finished,
        )
    }

    /// Add a highlight/emphasis span to a paragraph and return its ID.
    pub fn add_highlight(&self, req: NewHighlightRequest) -> CoreResult<i64> {
        if req.start_byte >= req.end_byte {
            return Err(CoreError::InvalidInput(
                "highlight start_byte must be strictly less than end_byte".to_string(),
            ));
        }
        if req.color_hex.trim().is_empty() {
            return Err(CoreError::InvalidInput(
                "highlight color_hex cannot be empty".to_string(),
            ));
        }
        self.store.add_emphasis(&EmphasisSpan {
            id: 0,
            book_id: req.book_id,
            chapter_path: req.chapter_path,
            paragraph_index: req.paragraph_index,
            start_byte: req.start_byte,
            end_byte: req.end_byte,
            color_hex: req.color_hex,
            note: req.note,
        })
    }

    /// List all highlight/emphasis spans across all chapters of a book.
    pub fn list_all_highlights(&self, book_id: i64) -> CoreResult<Vec<EmphasisSpan>> {
        self.store.list_all_emphases(book_id)
    }

    /// Remove a highlight/emphasis span.
    pub fn remove_highlight(&self, emphasis_id: i64) -> CoreResult<()> {
        self.store.delete_emphasis(emphasis_id)
    }

    /// Load persisted reader settings.
    pub fn get_settings(&self) -> CoreResult<ReaderSettings> {
        self.store.get_reader_settings()
    }

    /// Persist reader settings.
    pub fn save_settings(&self, settings: &ReaderSettings) -> CoreResult<()> {
        self.store.save_reader_settings(settings)
    }
}
