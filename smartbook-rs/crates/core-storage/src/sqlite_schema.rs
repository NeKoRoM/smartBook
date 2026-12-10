//! SQLite DDL schema and helper functions for `core-storage`.

use core_model::{CoreError, CoreResult};
use rusqlite::Connection;

/// Current schema version for migrations.
pub const SCHEMA_VERSION: i64 = 2;

const SCHEMA_SQL: &str = r#"
PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS schema_meta (
    version INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS books (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    author TEXT NOT NULL,
    filename TEXT NOT NULL,
    content_hash TEXT NOT NULL UNIQUE,
    format TEXT NOT NULL,
    source_lang TEXT NOT NULL,
    target_lang TEXT NOT NULL,
    total_words INTEGER NOT NULL,
    total_chapters INTEGER NOT NULL,
    is_parallel INTEGER NOT NULL,
    cover_path TEXT,
    added_at_epoch_ms INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS chapters (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    book_id INTEGER NOT NULL REFERENCES books(id) ON DELETE CASCADE,
    parent_path TEXT,
    path TEXT NOT NULL,
    ordinal INTEGER NOT NULL,
    title TEXT NOT NULL,
    description TEXT,
    words_count INTEGER NOT NULL,
    UNIQUE(book_id, path)
);

CREATE TABLE IF NOT EXISTS paragraphs (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    book_id INTEGER NOT NULL REFERENCES books(id) ON DELETE CASCADE,
    chapter_path TEXT NOT NULL,
    paragraph_index INTEGER NOT NULL,
    original_text TEXT NOT NULL,
    translation_text TEXT,
    image_ref TEXT,
    is_heading INTEGER NOT NULL,
    words_json TEXT NOT NULL,
    UNIQUE(book_id, chapter_path, paragraph_index)
);

CREATE VIRTUAL TABLE IF NOT EXISTS paragraphs_fts USING fts5(
    original_text,
    translation_text,
    content='paragraphs',
    content_rowid='id'
);

CREATE TRIGGER IF NOT EXISTS paragraphs_ai AFTER INSERT ON paragraphs BEGIN
    INSERT INTO paragraphs_fts(rowid, original_text, translation_text)
    VALUES (new.id, new.original_text, coalesce(new.translation_text, ''));
END;

CREATE TRIGGER IF NOT EXISTS paragraphs_ad AFTER DELETE ON paragraphs BEGIN
    INSERT INTO paragraphs_fts(paragraphs_fts, rowid, original_text, translation_text)
    VALUES ('delete', old.id, old.original_text, coalesce(old.translation_text, ''));
END;

CREATE TRIGGER IF NOT EXISTS paragraphs_au AFTER UPDATE ON paragraphs BEGIN
    INSERT INTO paragraphs_fts(paragraphs_fts, rowid, original_text, translation_text)
    VALUES ('delete', old.id, old.original_text, coalesce(old.translation_text, ''));
    INSERT INTO paragraphs_fts(rowid, original_text, translation_text)
    VALUES (new.id, new.original_text, coalesce(new.translation_text, ''));
END;

CREATE TABLE IF NOT EXISTS bookmarks (
    book_id INTEGER PRIMARY KEY REFERENCES books(id) ON DELETE CASCADE,
    chapter_path TEXT NOT NULL,
    paragraph_index INTEGER NOT NULL,
    scroll_offset_px INTEGER NOT NULL,
    updated_at_epoch_ms INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS emphases (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    book_id INTEGER NOT NULL REFERENCES books(id) ON DELETE CASCADE,
    chapter_path TEXT NOT NULL,
    paragraph_index INTEGER NOT NULL,
    start_byte INTEGER NOT NULL,
    end_byte INTEGER NOT NULL,
    color_hex TEXT NOT NULL,
    note TEXT
);

CREATE TABLE IF NOT EXISTS known_words (
    normalized TEXT NOT NULL,
    source_lang TEXT NOT NULL,
    status TEXT NOT NULL,
    updated_at_epoch_ms INTEGER NOT NULL,
    PRIMARY KEY (normalized, source_lang)
);

CREATE TABLE IF NOT EXISTS word_cards (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    word TEXT NOT NULL,
    normalized TEXT NOT NULL,
    translation TEXT NOT NULL,
    transcription TEXT,
    context_sentence TEXT,
    source_lang TEXT NOT NULL,
    target_lang TEXT NOT NULL,
    book_id INTEGER REFERENCES books(id) ON DELETE SET NULL,
    created_at_epoch_ms INTEGER NOT NULL,
    review_count INTEGER NOT NULL DEFAULT 0,
    correct_count INTEGER NOT NULL DEFAULT 0,
    next_review_epoch_ms INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS translation_cache (
    normalized_text TEXT NOT NULL,
    direction TEXT NOT NULL,
    primary_translation TEXT NOT NULL,
    transcription TEXT,
    variants_json TEXT NOT NULL,
    provider TEXT NOT NULL,
    updated_at_epoch_ms INTEGER NOT NULL,
    PRIMARY KEY (normalized_text, direction)
);

CREATE TABLE IF NOT EXISTS offline_dictionary (
    normalized_word TEXT NOT NULL,
    direction TEXT NOT NULL,
    primary_translation TEXT NOT NULL,
    transcription TEXT,
    variants_json TEXT NOT NULL,
    PRIMARY KEY (normalized_word, direction)
);

CREATE TABLE IF NOT EXISTS reading_stats (
    book_id INTEGER PRIMARY KEY REFERENCES books(id) ON DELETE CASCADE,
    total_seconds INTEGER NOT NULL DEFAULT 0,
    words_read INTEGER NOT NULL DEFAULT 0,
    translation_clicks INTEGER NOT NULL DEFAULT 0,
    finished INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS reader_settings (
    id INTEGER PRIMARY KEY CHECK (id = 1),
    theme TEXT NOT NULL,
    font_size_sp REAL NOT NULL,
    line_height REAL NOT NULL,
    is_page_mode INTEGER NOT NULL,
    show_parallel INTEGER NOT NULL,
    narrator_mode TEXT NOT NULL,
    narrator_speed REAL NOT NULL,
    default_source_lang TEXT NOT NULL,
    default_target_lang TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS book_media (
    book_id INTEGER NOT NULL REFERENCES books(id) ON DELETE CASCADE,
    media_id TEXT NOT NULL,
    mime_type TEXT,
    bytes BLOB NOT NULL,
    PRIMARY KEY (book_id, media_id)
);
"#;

/// Initialize pragmas and create tables if they do not exist.
pub fn initialize_schema(conn: &Connection) -> CoreResult<()> {
    conn.execute_batch(SCHEMA_SQL)
        .map_err(|err| CoreError::Storage(format!("schema init failed: {err}")))?;

    let count: i64 = conn
        .query_row("SELECT COUNT(*) FROM schema_meta", [], |row| row.get(0))
        .map_err(|err| CoreError::Storage(format!("schema_meta query failed: {err}")))?;

    if count == 0 {
        conn.execute(
            "INSERT INTO schema_meta (version) VALUES (?1)",
            [SCHEMA_VERSION],
        )
        .map_err(|err| CoreError::Storage(format!("schema_meta insert failed: {err}")))?;
        return Ok(());
    }

    let current_version: i64 = conn
        .query_row("SELECT version FROM schema_meta LIMIT 1", [], |row| {
            row.get(0)
        })
        .map_err(|err| CoreError::Storage(format!("schema_meta version failed: {err}")))?;

    if current_version < 2 {
        let alter_stmts = [
            "ALTER TABLE word_cards ADD COLUMN review_count INTEGER NOT NULL DEFAULT 0",
            "ALTER TABLE word_cards ADD COLUMN correct_count INTEGER NOT NULL DEFAULT 0",
            "ALTER TABLE word_cards ADD COLUMN next_review_epoch_ms INTEGER NOT NULL DEFAULT 0",
        ];
        for sql in alter_stmts {
            let _ = conn.execute(sql, []);
        }
        conn.execute("UPDATE schema_meta SET version = ?1", [SCHEMA_VERSION])
            .map_err(|err| CoreError::Storage(format!("schema_meta update failed: {err}")))?;
    }
    Ok(())
}

/// Current UNIX timestamp in milliseconds.
pub fn now_epoch_ms() -> i64 {
    chrono::Utc::now().timestamp_millis()
}

/// Map a `rusqlite::Error` into `CoreError::Storage`.
pub fn map_sql_err(context: &str, err: rusqlite::Error) -> CoreError {
    CoreError::Storage(format!("{context}: {err}"))
}
