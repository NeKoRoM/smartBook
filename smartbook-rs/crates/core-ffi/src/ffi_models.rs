//! UniFFI-compatible data transfer records and error enum for `core-ffi`.

use core_app::{AnnotatedWord, CardExportFormat, ReaderChapterView, ReaderParagraphView, TtsItem};
use core_model::{
    BookFormat, BookMeta, Bookmark, ChapterConfig, CoreError, EmphasisSpan, ExplainMode,
    GlobalReadingStats, KnownWord, MediaAsset, NarratorMode, ProviderLatency, ReaderSettings,
    ReaderTheme, ReadingStats, TranslationOutcome, TranslationVariant, WordCard, WordFrequency,
    WordStatus,
};
use core_storage::{GlobalSearchHit, ParagraphSearchHit};

/// FFI-safe error type surfaced to Kotlin callers.
#[derive(Debug, Clone, uniffi::Error)]
pub enum FfiError {
    InvalidInput { detail: String },
    InvalidFormat { detail: String },
    NotFound { detail: String },
    Storage { detail: String },
    TranslationUnavailable { detail: String },
    Internal { detail: String },
}

impl std::fmt::Display for FfiError {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        match self {
            Self::InvalidInput { detail }
            | Self::InvalidFormat { detail }
            | Self::NotFound { detail }
            | Self::Storage { detail }
            | Self::TranslationUnavailable { detail }
            | Self::Internal { detail } => write!(f, "{detail}"),
        }
    }
}

impl std::error::Error for FfiError {}

impl From<CoreError> for FfiError {
    fn from(err: CoreError) -> Self {
        match err {
            CoreError::InvalidInput(detail) | CoreError::TranslationRejected(detail) => {
                Self::InvalidInput { detail }
            }
            CoreError::InvalidFormat { format, message } => Self::InvalidFormat {
                detail: format!("{format}: {message}"),
            },
            CoreError::UnsafeArchivePath(detail) => Self::InvalidFormat { detail },
            CoreError::NotFound(detail) => Self::NotFound { detail },
            CoreError::Storage(detail) => Self::Storage { detail },
            CoreError::TranslationUnavailable(detail) => Self::TranslationUnavailable { detail },
            CoreError::Io(detail) => Self::Internal { detail },
        }
    }
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, uniffi::Enum)]
pub enum FfiExplainMode {
    Explanation,
    Definitions,
    Examples,
    Synonyms,
    Grammar,
    InitialForm,
    Etymology,
    Transcription,
}

impl From<FfiExplainMode> for ExplainMode {
    fn from(value: FfiExplainMode) -> Self {
        match value {
            FfiExplainMode::Explanation => Self::Explanation,
            FfiExplainMode::Definitions => Self::Definitions,
            FfiExplainMode::Examples => Self::Examples,
            FfiExplainMode::Synonyms => Self::Synonyms,
            FfiExplainMode::Grammar => Self::Grammar,
            FfiExplainMode::InitialForm => Self::InitialForm,
            FfiExplainMode::Etymology => Self::Etymology,
            FfiExplainMode::Transcription => Self::Transcription,
        }
    }
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, uniffi::Enum)]
pub enum FfiBookFormat {
    Fb2,
    Epub,
    Txt,
    Sb,
    Sb2,
    Srt,
}

impl From<BookFormat> for FfiBookFormat {
    fn from(fmt: BookFormat) -> Self {
        match fmt {
            BookFormat::Fb2 => Self::Fb2,
            BookFormat::Epub => Self::Epub,
            BookFormat::Txt => Self::Txt,
            BookFormat::Sb => Self::Sb,
            BookFormat::Sb2 => Self::Sb2,
            BookFormat::Srt => Self::Srt,
        }
    }
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, uniffi::Enum)]
pub enum FfiWordStatus {
    New,
    Learning,
    Known,
    Ignored,
}

impl From<WordStatus> for FfiWordStatus {
    fn from(status: WordStatus) -> Self {
        match status {
            WordStatus::New => Self::New,
            WordStatus::Learning => Self::Learning,
            WordStatus::Known => Self::Known,
            WordStatus::Ignored => Self::Ignored,
        }
    }
}

impl From<FfiWordStatus> for WordStatus {
    fn from(status: FfiWordStatus) -> Self {
        match status {
            FfiWordStatus::New => Self::New,
            FfiWordStatus::Learning => Self::Learning,
            FfiWordStatus::Known => Self::Known,
            FfiWordStatus::Ignored => Self::Ignored,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiBookMeta {
    pub id: i64,
    pub title: String,
    pub author: String,
    pub filename: String,
    pub format: FfiBookFormat,
    pub source_lang: String,
    pub target_lang: String,
    pub total_words: u32,
    pub total_chapters: u32,
    pub is_parallel: bool,
    pub cover_path: Option<String>,
    pub added_at_epoch_ms: i64,
}

impl From<BookMeta> for FfiBookMeta {
    fn from(m: BookMeta) -> Self {
        Self {
            id: m.id,
            title: m.title,
            author: m.author,
            filename: m.filename,
            format: m.format.into(),
            source_lang: m.source_lang,
            target_lang: m.target_lang,
            total_words: m.total_words,
            total_chapters: m.total_chapters,
            is_parallel: m.is_parallel,
            cover_path: m.cover_path,
            added_at_epoch_ms: m.added_at_epoch_ms,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiChapterConfig {
    pub path: String,
    pub title: String,
    pub words_count: u32,
    pub sub_chapters: Vec<FfiChapterConfig>,
}

impl From<ChapterConfig> for FfiChapterConfig {
    fn from(c: ChapterConfig) -> Self {
        Self {
            path: c.path,
            title: c.title,
            words_count: c.words_count,
            sub_chapters: c.sub_chapters.into_iter().map(Into::into).collect(),
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiBookmark {
    pub book_id: i64,
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub scroll_offset_px: i32,
    pub updated_at_epoch_ms: i64,
}

impl From<Bookmark> for FfiBookmark {
    fn from(b: Bookmark) -> Self {
        Self {
            book_id: b.book_id,
            chapter_path: b.chapter_path,
            paragraph_index: b.paragraph_index,
            scroll_offset_px: b.scroll_offset_px,
            updated_at_epoch_ms: b.updated_at_epoch_ms,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiEmphasisSpan {
    pub id: i64,
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub start_byte: u32,
    pub end_byte: u32,
    pub color_hex: String,
    pub note: Option<String>,
}

impl From<EmphasisSpan> for FfiEmphasisSpan {
    fn from(e: EmphasisSpan) -> Self {
        Self {
            id: e.id,
            chapter_path: e.chapter_path,
            paragraph_index: e.paragraph_index,
            start_byte: e.start_byte,
            end_byte: e.end_byte,
            color_hex: e.color_hex,
            note: e.note,
        }
    }
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, uniffi::Enum)]
pub enum FfiCardExportFormat {
    Csv,
    AnkiTsv,
    Txt,
}

impl From<FfiCardExportFormat> for CardExportFormat {
    fn from(fmt: FfiCardExportFormat) -> Self {
        match fmt {
            FfiCardExportFormat::Csv => Self::Csv,
            FfiCardExportFormat::AnkiTsv => Self::AnkiTsv,
            FfiCardExportFormat::Txt => Self::Txt,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiGlobalSearchHit {
    pub book_id: i64,
    pub book_title: String,
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub original: String,
    pub translation: Option<String>,
}

impl From<GlobalSearchHit> for FfiGlobalSearchHit {
    fn from(h: GlobalSearchHit) -> Self {
        Self {
            book_id: h.book_id,
            book_title: h.book_title,
            chapter_path: h.chapter_path,
            paragraph_index: h.paragraph_index,
            original: h.original,
            translation: h.translation,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiKnownWord {
    pub normalized: String,
    pub source_lang: String,
    pub status: FfiWordStatus,
    pub updated_at_epoch_ms: i64,
}

impl From<KnownWord> for FfiKnownWord {
    fn from(w: KnownWord) -> Self {
        Self {
            normalized: w.normalized,
            source_lang: w.source_lang,
            status: w.status.into(),
            updated_at_epoch_ms: w.updated_at_epoch_ms,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiAnnotatedWord {
    pub start_byte: u32,
    pub end_byte: u32,
    pub surface: String,
    pub normalized: String,
    pub status: FfiWordStatus,
}

impl From<AnnotatedWord> for FfiAnnotatedWord {
    fn from(w: AnnotatedWord) -> Self {
        Self {
            start_byte: w.span.start_byte,
            end_byte: w.span.end_byte,
            surface: w.span.surface,
            normalized: w.span.normalized,
            status: w.status.into(),
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiReaderParagraphView {
    pub index: u32,
    pub original: String,
    pub translation: Option<String>,
    pub image_ref: Option<String>,
    pub is_heading: bool,
    pub words: Vec<FfiAnnotatedWord>,
    pub emphases: Vec<FfiEmphasisSpan>,
}

impl From<ReaderParagraphView> for FfiReaderParagraphView {
    fn from(p: ReaderParagraphView) -> Self {
        Self {
            index: p.index,
            original: p.original,
            translation: p.translation,
            image_ref: p.image_ref,
            is_heading: p.is_heading,
            words: p.words.into_iter().map(Into::into).collect(),
            emphases: p.emphases.into_iter().map(Into::into).collect(),
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiReaderChapterView {
    pub book_id: i64,
    pub chapter_path: String,
    pub chapter_title: String,
    pub source_lang: String,
    pub target_lang: String,
    pub is_parallel: bool,
    pub paragraphs: Vec<FfiReaderParagraphView>,
    pub bookmark: Option<FfiBookmark>,
}

impl From<ReaderChapterView> for FfiReaderChapterView {
    fn from(v: ReaderChapterView) -> Self {
        Self {
            book_id: v.book_id,
            chapter_path: v.chapter_path,
            chapter_title: v.chapter_title,
            source_lang: v.source_lang,
            target_lang: v.target_lang,
            is_parallel: v.is_parallel,
            paragraphs: v.paragraphs.into_iter().map(Into::into).collect(),
            bookmark: v.bookmark.map(Into::into),
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiTranslationVariant {
    pub part_of_speech: Option<String>,
    pub translations: Vec<String>,
    pub examples: Vec<String>,
}

impl From<TranslationVariant> for FfiTranslationVariant {
    fn from(v: TranslationVariant) -> Self {
        Self {
            part_of_speech: v.part_of_speech,
            translations: v.translations,
            examples: v.examples,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiTranslationOutcome {
    pub source_text: String,
    pub primary_translation: String,
    pub transcription: Option<String>,
    pub variants: Vec<FfiTranslationVariant>,
    pub provider_id: String,
    pub from_cache: bool,
    pub latency_ms: u64,
}

impl From<TranslationOutcome> for FfiTranslationOutcome {
    fn from(o: TranslationOutcome) -> Self {
        Self {
            source_text: o.source_text,
            primary_translation: o.primary_translation,
            transcription: o.transcription,
            variants: o.variants.into_iter().map(Into::into).collect(),
            provider_id: o.provider.id().to_string(),
            from_cache: o.from_cache,
            latency_ms: o.latency_ms,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiWordCard {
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

impl From<WordCard> for FfiWordCard {
    fn from(c: WordCard) -> Self {
        Self {
            id: c.id,
            word: c.word,
            normalized: c.normalized,
            translation: c.translation,
            transcription: c.transcription,
            context_sentence: c.context_sentence,
            source_lang: c.source_lang,
            target_lang: c.target_lang,
            book_id: c.book_id,
            created_at_epoch_ms: c.created_at_epoch_ms,
            review_count: c.review_count,
            correct_count: c.correct_count,
            next_review_epoch_ms: c.next_review_epoch_ms,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiReadingStats {
    pub book_id: i64,
    pub total_seconds: u64,
    pub words_read: u32,
    pub translation_clicks: u32,
    pub finished: bool,
}

impl From<ReadingStats> for FfiReadingStats {
    fn from(s: ReadingStats) -> Self {
        Self {
            book_id: s.book_id,
            total_seconds: s.total_seconds,
            words_read: s.words_read,
            translation_clicks: s.translation_clicks,
            finished: s.finished,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiParagraphHit {
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub original: String,
    pub translation: Option<String>,
}

impl From<ParagraphSearchHit> for FfiParagraphHit {
    fn from(h: ParagraphSearchHit) -> Self {
        Self {
            chapter_path: h.chapter_path,
            paragraph_index: h.paragraph_index,
            original: h.original,
            translation: h.translation,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiTtsItem {
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub text: String,
    pub language: String,
}

impl From<TtsItem> for FfiTtsItem {
    fn from(t: TtsItem) -> Self {
        Self {
            chapter_path: t.chapter_path,
            paragraph_index: t.paragraph_index,
            text: t.text,
            language: t.language,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiByokConfig {
    pub provider: String,
    pub api_key: String,
    pub model: Option<String>,
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiGlobalReadingStats {
    pub total_books: u32,
    pub finished_books: u32,
    pub total_seconds: u64,
    pub total_words_read: u32,
    pub total_translation_clicks: u32,
    pub total_word_cards: u32,
    pub due_review_cards: u32,
}

impl From<GlobalReadingStats> for FfiGlobalReadingStats {
    fn from(g: GlobalReadingStats) -> Self {
        Self {
            total_books: g.total_books,
            finished_books: g.finished_books,
            total_seconds: g.total_seconds,
            total_words_read: g.total_words_read,
            total_translation_clicks: g.total_translation_clicks,
            total_word_cards: g.total_word_cards,
            due_review_cards: g.due_review_cards,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiProviderLatency {
    pub provider_id: String,
    pub avg_ms: u64,
    pub failure_count: u32,
}

impl From<ProviderLatency> for FfiProviderLatency {
    fn from(p: ProviderLatency) -> Self {
        Self {
            provider_id: p.provider.id().to_string(),
            avg_ms: p.avg_ms,
            failure_count: p.failure_count,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiMediaAsset {
    pub id: String,
    pub mime_type: Option<String>,
    pub bytes: Vec<u8>,
}

impl From<MediaAsset> for FfiMediaAsset {
    fn from(m: MediaAsset) -> Self {
        Self {
            id: m.id,
            mime_type: m.mime_type,
            bytes: m.bytes,
        }
    }
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, uniffi::Enum)]
pub enum FfiReaderTheme {
    Light,
    Sepia,
    Dark,
    Amoled,
}

impl From<ReaderTheme> for FfiReaderTheme {
    fn from(t: ReaderTheme) -> Self {
        match t {
            ReaderTheme::Light => Self::Light,
            ReaderTheme::Sepia => Self::Sepia,
            ReaderTheme::Dark => Self::Dark,
            ReaderTheme::Amoled => Self::Amoled,
        }
    }
}

impl From<FfiReaderTheme> for ReaderTheme {
    fn from(t: FfiReaderTheme) -> Self {
        match t {
            FfiReaderTheme::Light => Self::Light,
            FfiReaderTheme::Sepia => Self::Sepia,
            FfiReaderTheme::Dark => Self::Dark,
            FfiReaderTheme::Amoled => Self::Amoled,
        }
    }
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, uniffi::Enum)]
pub enum FfiNarratorMode {
    Source,
    Translation,
    SourceAndTranslation,
    TranslationAndSource,
    SourceTranslationSource,
}

impl From<NarratorMode> for FfiNarratorMode {
    fn from(m: NarratorMode) -> Self {
        match m {
            NarratorMode::Source => Self::Source,
            NarratorMode::Translation => Self::Translation,
            NarratorMode::SourceAndTranslation => Self::SourceAndTranslation,
            NarratorMode::TranslationAndSource => Self::TranslationAndSource,
            NarratorMode::SourceTranslationSource => Self::SourceTranslationSource,
        }
    }
}

impl From<FfiNarratorMode> for NarratorMode {
    fn from(m: FfiNarratorMode) -> Self {
        match m {
            FfiNarratorMode::Source => Self::Source,
            FfiNarratorMode::Translation => Self::Translation,
            FfiNarratorMode::SourceAndTranslation => Self::SourceAndTranslation,
            FfiNarratorMode::TranslationAndSource => Self::TranslationAndSource,
            FfiNarratorMode::SourceTranslationSource => Self::SourceTranslationSource,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiReaderSettings {
    pub theme: FfiReaderTheme,
    pub font_size_sp: f32,
    pub line_height: f32,
    pub is_page_mode: bool,
    pub show_parallel: bool,
    pub narrator_mode: FfiNarratorMode,
    pub narrator_speed: f32,
    pub default_source_lang: String,
    pub default_target_lang: String,
}

impl From<ReaderSettings> for FfiReaderSettings {
    fn from(s: ReaderSettings) -> Self {
        Self {
            theme: s.theme.into(),
            font_size_sp: s.font_size_sp,
            line_height: s.line_height,
            is_page_mode: s.is_page_mode,
            show_parallel: s.show_parallel,
            narrator_mode: s.narrator_mode.into(),
            narrator_speed: s.narrator_speed,
            default_source_lang: s.default_source_lang,
            default_target_lang: s.default_target_lang,
        }
    }
}

impl From<FfiReaderSettings> for ReaderSettings {
    fn from(s: FfiReaderSettings) -> Self {
        Self {
            theme: s.theme.into(),
            font_size_sp: s.font_size_sp,
            line_height: s.line_height,
            is_page_mode: s.is_page_mode,
            show_parallel: s.show_parallel,
            narrator_mode: s.narrator_mode.into(),
            narrator_speed: s.narrator_speed,
            default_source_lang: s.default_source_lang,
            default_target_lang: s.default_target_lang,
        }
    }
}

#[derive(Debug, Clone, uniffi::Record)]
pub struct FfiWordFrequency {
    pub normalized: String,
    pub occurrences: u32,
    pub status: FfiWordStatus,
}

impl From<WordFrequency> for FfiWordFrequency {
    fn from(w: WordFrequency) -> Self {
        Self {
            normalized: w.normalized,
            occurrences: w.occurrences,
            status: w.status.into(),
        }
    }
}
