//! Book, chapter, paragraph, and reading progress domain models.

use serde::{Deserialize, Serialize};

/// Supported e-book container formats.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash, Serialize, Deserialize)]
pub enum BookFormat {
    Fb2,
    Epub,
    Txt,
    Sb,
    Sb2,
    Srt,
}

impl BookFormat {
    /// Detect format from a file name or extension (case-insensitive).
    pub fn from_filename(filename: &str) -> Option<Self> {
        let lower = filename.to_ascii_lowercase();
        if lower.ends_with(".fb2") || lower.ends_with(".fb2.zip") {
            return Some(Self::Fb2);
        }
        if lower.ends_with(".epub") {
            return Some(Self::Epub);
        }
        if lower.ends_with(".txt") {
            return Some(Self::Txt);
        }
        if lower.ends_with(".srt") {
            return Some(Self::Srt);
        }
        if lower.ends_with(".sb2") {
            return Some(Self::Sb2);
        }
        if lower.ends_with(".sb") {
            return Some(Self::Sb);
        }
        None
    }

    /// Canonical lowercase extension tag.
    pub fn as_str(self) -> &'static str {
        match self {
            Self::Fb2 => "fb2",
            Self::Epub => "epub",
            Self::Txt => "txt",
            Self::Sb => "sb",
            Self::Sb2 => "sb2",
            Self::Srt => "srt",
        }
    }
}

/// Metadata stored in the library catalog for an imported book.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct BookMeta {
    pub id: i64,
    pub title: String,
    pub author: String,
    pub filename: String,
    pub content_hash: String,
    pub format: BookFormat,
    pub source_lang: String,
    pub target_lang: String,
    pub total_words: u32,
    pub total_chapters: u32,
    pub is_parallel: bool,
    pub cover_path: Option<String>,
    pub added_at_epoch_ms: i64,
}

/// Hierarchical chapter configuration used for fast TOC rendering.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct ChapterConfig {
    pub path: String,
    pub title: String,
    pub words_count: u32,
    pub sub_chapters: Vec<ChapterConfig>,
}

/// Word token byte/char span inside a paragraph's original text.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct WordSpan {
    pub start_byte: u32,
    pub end_byte: u32,
    pub surface: String,
    pub normalized: String,
}

/// Single readable segment (parallel or monolingual) with optional image.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct Paragraph {
    pub index: u32,
    pub original: String,
    pub translation: Option<String>,
    pub image_ref: Option<String>,
    pub is_heading: bool,
    pub words: Vec<WordSpan>,
}

/// Parsed chapter containing paragraphs and optional nested sub-chapters.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct Chapter {
    pub path: String,
    pub title: String,
    pub description: Option<String>,
    pub paragraphs: Vec<Paragraph>,
    pub sub_chapters: Vec<Chapter>,
}

/// Embedded image or binary asset referenced by `Paragraph.image_ref`.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct MediaAsset {
    pub id: String,
    pub mime_type: Option<String>,
    pub bytes: Vec<u8>,
}

/// Complete parsed book returned by format parsers.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct BookDocument {
    pub title: String,
    pub author: String,
    pub source_lang: String,
    pub target_lang: String,
    pub format: BookFormat,
    pub is_parallel: bool,
    pub chapters: Vec<Chapter>,
    pub cover_bytes: Option<Vec<u8>>,
    #[serde(default)]
    pub media: Vec<MediaAsset>,
}

/// Saved reading position inside a book.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct Bookmark {
    pub book_id: i64,
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub scroll_offset_px: i32,
    pub updated_at_epoch_ms: i64,
}

/// User highlight/emphasis span inside a paragraph.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct EmphasisSpan {
    pub id: i64,
    pub book_id: i64,
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub start_byte: u32,
    pub end_byte: u32,
    pub color_hex: String,
    pub note: Option<String>,
}

/// Aggregated reading statistics for a book.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct ReadingStats {
    pub book_id: i64,
    pub total_seconds: u64,
    pub words_read: u32,
    pub translation_clicks: u32,
    pub finished: bool,
}

/// Aggregated reading statistics across the entire library.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct GlobalReadingStats {
    pub total_books: u32,
    pub finished_books: u32,
    pub total_seconds: u64,
    pub total_words_read: u32,
    pub total_translation_clicks: u32,
    pub total_word_cards: u32,
    pub due_review_cards: u32,
}

/// Visual theme for the reader surface (matching SmartBook's 4 themes).
#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash, Default, Serialize, Deserialize)]
pub enum ReaderTheme {
    #[default]
    Light,
    Sepia,
    Dark,
    Amoled,
}

/// SmartBook TTS narrator reading pattern.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash, Default, Serialize, Deserialize)]
pub enum NarratorMode {
    #[default]
    Source,
    Translation,
    SourceAndTranslation,
    TranslationAndSource,
    SourceTranslationSource,
}

/// Persisted reader & language preferences.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize)]
pub struct ReaderSettings {
    pub theme: ReaderTheme,
    pub font_size_sp: f32,
    pub line_height: f32,
    pub is_page_mode: bool,
    pub show_parallel: bool,
    pub narrator_mode: NarratorMode,
    pub narrator_speed: f32,
    pub default_source_lang: String,
    pub default_target_lang: String,
}

impl Default for ReaderSettings {
    fn default() -> Self {
        Self {
            theme: ReaderTheme::Light,
            font_size_sp: 18.0,
            line_height: 1.45,
            is_page_mode: false,
            show_parallel: true,
            narrator_mode: NarratorMode::Source,
            narrator_speed: 1.0,
            default_source_lang: "en".to_string(),
            default_target_lang: "uk".to_string(),
        }
    }
}
