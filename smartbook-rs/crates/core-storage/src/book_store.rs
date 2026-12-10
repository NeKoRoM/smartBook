//! Book catalog, chapter/paragraph persistence, FTS5 search, bookmarks, emphases, and stats.

use std::collections::HashMap;

use core_model::{
    BookDocument, BookFormat, BookMeta, Bookmark, Chapter, ChapterConfig, CoreError, CoreResult,
    EmphasisSpan, GlobalReadingStats, MediaAsset, Paragraph, ReadingStats, WordFrequency, WordSpan,
    WordStatus,
};
use rusqlite::{params, OptionalExtension, Row, Transaction};
use serde::{Deserialize, Serialize};

use crate::sqlite_schema::{map_sql_err, now_epoch_ms};
use crate::sqlite_store::SqliteStore;

/// Single FTS5 search hit inside an imported book.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct ParagraphSearchHit {
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub original: String,
    pub translation: Option<String>,
}

/// Global FTS5 search hit across all imported books.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct GlobalSearchHit {
    pub book_id: i64,
    pub book_title: String,
    pub chapter_path: String,
    pub paragraph_index: u32,
    pub original: String,
    pub translation: Option<String>,
}

impl SqliteStore {
    /// Import a parsed `BookDocument` into SQLite. Returns existing metadata if `content_hash` matches.
    pub fn import_book(
        &self,
        doc: &BookDocument,
        filename: &str,
        content_hash: &str,
        cover_path: Option<&str>,
    ) -> CoreResult<BookMeta> {
        let mut conn = self.lock_conn()?;
        if let Some(existing) = query_book_by_hash(&conn, content_hash)? {
            return Ok(existing);
        }

        let total_words = count_document_words(&doc.chapters);
        let total_chapters = count_document_chapters(&doc.chapters);
        let now_ms = now_epoch_ms();

        let tx = conn
            .transaction()
            .map_err(|err| map_sql_err("begin import_book tx", err))?;

        tx.execute(
            "INSERT INTO books (
                title, author, filename, content_hash, format,
                source_lang, target_lang, total_words, total_chapters,
                is_parallel, cover_path, added_at_epoch_ms
            ) VALUES (?1, ?2, ?3, ?4, ?5, ?6, ?7, ?8, ?9, ?10, ?11, ?12)",
            params![
                doc.title,
                doc.author,
                filename,
                content_hash,
                doc.format.as_str(),
                doc.source_lang,
                doc.target_lang,
                i64::from(total_words),
                i64::from(total_chapters),
                i32::from(doc.is_parallel),
                cover_path,
                now_ms,
            ],
        )
        .map_err(|err| map_sql_err("insert book", err))?;

        let book_id = tx.last_insert_rowid();
        let mut ordinal: i64 = 0;
        insert_chapters_recursive(&tx, book_id, None, &doc.chapters, &mut ordinal)?;

        tx.execute(
            "INSERT INTO reading_stats (book_id, total_seconds, words_read, translation_clicks, finished)
             VALUES (?1, 0, 0, 0, 0)",
            [book_id],
        )
        .map_err(|err| map_sql_err("init reading_stats", err))?;

        if let Some(cover) = &doc.cover_bytes {
            tx.execute(
                "INSERT OR REPLACE INTO book_media (book_id, media_id, mime_type, bytes)
                 VALUES (?1, '__cover__', NULL, ?2)",
                params![book_id, cover],
            )
            .map_err(|err| map_sql_err("insert book cover", err))?;
        }
        for asset in &doc.media {
            tx.execute(
                "INSERT OR REPLACE INTO book_media (book_id, media_id, mime_type, bytes)
                 VALUES (?1, ?2, ?3, ?4)",
                params![book_id, asset.id, asset.mime_type, asset.bytes],
            )
            .map_err(|err| map_sql_err("insert book media", err))?;
        }

        tx.commit()
            .map_err(|err| map_sql_err("commit import_book tx", err))?;

        Ok(BookMeta {
            id: book_id,
            title: doc.title.clone(),
            author: doc.author.clone(),
            filename: filename.to_string(),
            content_hash: content_hash.to_string(),
            format: doc.format,
            source_lang: doc.source_lang.clone(),
            target_lang: doc.target_lang.clone(),
            total_words,
            total_chapters,
            is_parallel: doc.is_parallel,
            cover_path: cover_path.map(str::to_string),
            added_at_epoch_ms: now_ms,
        })
    }

    /// List all imported books ordered by most recently added first.
    pub fn list_books(&self) -> CoreResult<Vec<BookMeta>> {
        let conn = self.lock_conn()?;
        let mut stmt = conn
            .prepare(
                "SELECT id, title, author, filename, content_hash, format,
                        source_lang, target_lang, total_words, total_chapters,
                        is_parallel, cover_path, added_at_epoch_ms
                 FROM books ORDER BY added_at_epoch_ms DESC, id DESC",
            )
            .map_err(|err| map_sql_err("prepare list_books", err))?;

        let rows = stmt
            .query_map([], map_book_meta)
            .map_err(|err| map_sql_err("query list_books", err))?;

        rows.collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect list_books", err))
    }

    /// Fetch metadata for a single book by ID.
    pub fn get_book(&self, book_id: i64) -> CoreResult<Option<BookMeta>> {
        let conn = self.lock_conn()?;
        conn.query_row(
            "SELECT id, title, author, filename, content_hash, format,
                    source_lang, target_lang, total_words, total_chapters,
                    is_parallel, cover_path, added_at_epoch_ms
             FROM books WHERE id = ?1",
            [book_id],
            map_book_meta,
        )
        .optional()
        .map_err(|err| map_sql_err("get_book", err))
    }

    /// Delete a book and cascade-remove its chapters, paragraphs, bookmarks, emphases, and stats.
    pub fn delete_book(&self, book_id: i64) -> CoreResult<()> {
        let conn = self.lock_conn()?;
        conn.execute("DELETE FROM books WHERE id = ?1", [book_id])
            .map_err(|err| map_sql_err("delete_book", err))?;
        Ok(())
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
        let trimmed_title = title.trim();
        if trimmed_title.is_empty() {
            return Err(CoreError::InvalidInput(
                "book title cannot be empty".to_string(),
            ));
        }
        let src = source_lang.trim().to_ascii_lowercase();
        let trg = target_lang.trim().to_ascii_lowercase();
        if src.is_empty() || trg.is_empty() {
            return Err(CoreError::InvalidInput(
                "languages cannot be empty".to_string(),
            ));
        }
        let conn = self.lock_conn()?;
        let affected = conn
            .execute(
                "UPDATE books SET title = ?1, source_lang = ?2, target_lang = ?3, is_parallel = ?4
                 WHERE id = ?5",
                params![trimmed_title, src, trg, i32::from(is_parallel), book_id],
            )
            .map_err(|err| map_sql_err("update_book_settings", err))?;
        if affected == 0 {
            return Err(CoreError::NotFound(format!("book {book_id} not found")));
        }
        drop(conn);
        self.get_book(book_id)?
            .ok_or_else(|| CoreError::NotFound(format!("book {book_id} not found")))
    }

    /// Fetch raw cover image bytes stored for `book_id`, if present.
    pub fn get_book_cover(&self, book_id: i64) -> CoreResult<Option<Vec<u8>>> {
        let conn = self.lock_conn()?;
        conn.query_row(
            "SELECT bytes FROM book_media WHERE book_id = ?1 AND media_id = '__cover__'",
            [book_id],
            |row| row.get(0),
        )
        .optional()
        .map_err(|err| map_sql_err("get_book_cover", err))
    }

    /// Fetch an embedded illustration/media asset for `book_id` by `media_id`.
    pub fn get_book_media(&self, book_id: i64, media_id: &str) -> CoreResult<Option<MediaAsset>> {
        let conn = self.lock_conn()?;
        conn.query_row(
            "SELECT media_id, mime_type, bytes FROM book_media WHERE book_id = ?1 AND media_id = ?2",
            params![book_id, media_id],
            |row| {
                Ok(MediaAsset {
                    id: row.get(0)?,
                    mime_type: row.get(1)?,
                    bytes: row.get(2)?,
                })
            },
        )
        .optional()
        .map_err(|err| map_sql_err("get_book_media", err))
    }

    /// Return the hierarchical chapter table-of-contents for `book_id`.
    pub fn list_chapter_configs(&self, book_id: i64) -> CoreResult<Vec<ChapterConfig>> {
        let conn = self.lock_conn()?;
        let mut stmt = conn
            .prepare(
                "SELECT parent_path, path, title, words_count
                 FROM chapters WHERE book_id = ?1 ORDER BY ordinal ASC",
            )
            .map_err(|err| map_sql_err("prepare list_chapter_configs", err))?;

        let rows = stmt
            .query_map([book_id], |row| {
                let parent_path: Option<String> = row.get(0)?;
                let path: String = row.get(1)?;
                let title: String = row.get(2)?;
                let words_count: u32 = row.get::<_, i64>(3)? as u32;
                Ok((parent_path, path, title, words_count))
            })
            .map_err(|err| map_sql_err("query list_chapter_configs", err))?;

        let flat: Vec<(Option<String>, String, String, u32)> = rows
            .collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect list_chapter_configs", err))?;

        Ok(build_chapter_tree(&flat, None))
    }

    /// Load a single chapter and its paragraphs for lazy reader rendering.
    pub fn get_chapter(&self, book_id: i64, chapter_path: &str) -> CoreResult<Option<Chapter>> {
        let conn = self.lock_conn()?;
        let chapter_row: Option<(String, Option<String>)> = conn
            .query_row(
                "SELECT title, description FROM chapters WHERE book_id = ?1 AND path = ?2",
                params![book_id, chapter_path],
                |row| Ok((row.get(0)?, row.get(1)?)),
            )
            .optional()
            .map_err(|err| map_sql_err("get_chapter meta", err))?;

        let Some((title, description)) = chapter_row else {
            return Ok(None);
        };

        let mut stmt = conn
            .prepare(
                "SELECT paragraph_index, original_text, translation_text, image_ref, is_heading, words_json
                 FROM paragraphs WHERE book_id = ?1 AND chapter_path = ?2
                 ORDER BY paragraph_index ASC",
            )
            .map_err(|err| map_sql_err("prepare get_chapter paragraphs", err))?;

        let rows = stmt
            .query_map(params![book_id, chapter_path], |row| {
                let words_json: String = row.get(5)?;
                let words: Vec<WordSpan> = serde_json::from_str(&words_json).unwrap_or_default();
                Ok(Paragraph {
                    index: row.get::<_, i64>(0)? as u32,
                    original: row.get(1)?,
                    translation: row.get(2)?,
                    image_ref: row.get(3)?,
                    is_heading: row.get::<_, i32>(4)? != 0,
                    words,
                })
            })
            .map_err(|err| map_sql_err("query get_chapter paragraphs", err))?;

        let paragraphs = rows
            .collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect get_chapter paragraphs", err))?;

        Ok(Some(Chapter {
            path: chapter_path.to_string(),
            title,
            description,
            paragraphs,
            sub_chapters: Vec::new(),
        }))
    }

    /// Full-text search across paragraphs of `book_id` using SQLite FTS5.
    pub fn search_book_text(
        &self,
        book_id: i64,
        query: &str,
        limit: usize,
    ) -> CoreResult<Vec<ParagraphSearchHit>> {
        let trimmed = query.trim();
        if trimmed.is_empty() || limit == 0 {
            return Ok(Vec::new());
        }
        let escaped = format!("\"{}\"", trimmed.replace('"', "\"\""));
        let conn = self.lock_conn()?;
        let mut stmt = conn
            .prepare(
                "SELECT p.chapter_path, p.paragraph_index, p.original_text, p.translation_text
                 FROM paragraphs_fts f
                 JOIN paragraphs p ON p.id = f.rowid
                 WHERE p.book_id = ?1 AND paragraphs_fts MATCH ?2
                 LIMIT ?3",
            )
            .map_err(|err| map_sql_err("prepare search_book_text", err))?;

        let rows = stmt
            .query_map(params![book_id, escaped, limit as i64], |row| {
                Ok(ParagraphSearchHit {
                    chapter_path: row.get(0)?,
                    paragraph_index: row.get::<_, i64>(1)? as u32,
                    original: row.get(2)?,
                    translation: row.get(3)?,
                })
            })
            .map_err(|err| map_sql_err("query search_book_text", err))?;

        rows.collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect search_book_text", err))
    }

    /// Full-text search across all books in the library using SQLite FTS5.
    pub fn search_all_books(&self, query: &str, limit: usize) -> CoreResult<Vec<GlobalSearchHit>> {
        let trimmed = query.trim();
        if trimmed.is_empty() || limit == 0 {
            return Ok(Vec::new());
        }
        let escaped = format!("\"{}\"", trimmed.replace('"', "\"\""));
        let conn = self.lock_conn()?;
        let mut stmt = conn
            .prepare(
                "SELECT b.id, b.title, p.chapter_path, p.paragraph_index, p.original_text, p.translation_text
                 FROM paragraphs_fts f
                 JOIN paragraphs p ON p.id = f.rowid
                 JOIN books b ON b.id = p.book_id
                 WHERE paragraphs_fts MATCH ?1
                 LIMIT ?2",
            )
            .map_err(|err| map_sql_err("prepare search_all_books", err))?;

        let rows = stmt
            .query_map(params![escaped, limit as i64], |row| {
                Ok(GlobalSearchHit {
                    book_id: row.get(0)?,
                    book_title: row.get(1)?,
                    chapter_path: row.get(2)?,
                    paragraph_index: row.get::<_, i64>(3)? as u32,
                    original: row.get(4)?,
                    translation: row.get(5)?,
                })
            })
            .map_err(|err| map_sql_err("query search_all_books", err))?;

        rows.collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect search_all_books", err))
    }

    /// Export a stored book as SmartBook `.sb` JSON (`name`, `author`, `direction`, `chapters`).
    pub fn export_book_sb_json(&self, book_id: i64) -> CoreResult<String> {
        let book = self
            .get_book(book_id)?
            .ok_or_else(|| CoreError::NotFound(format!("book {book_id} not found")))?;

        let conn = self.lock_conn()?;
        let mut ch_stmt = conn
            .prepare("SELECT path, title FROM chapters WHERE book_id = ?1 ORDER BY ordinal ASC")
            .map_err(|err| map_sql_err("prepare export chapters", err))?;

        let chapter_rows: Vec<(String, String)> = ch_stmt
            .query_map([book_id], |r| Ok((r.get(0)?, r.get(1)?)))
            .map_err(|err| map_sql_err("query export chapters", err))?
            .collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect export chapters", err))?;

        let mut p_stmt = conn
            .prepare(
                "SELECT original_text, translation_text, image_ref
                 FROM paragraphs WHERE book_id = ?1 AND chapter_path = ?2
                 ORDER BY paragraph_index ASC",
            )
            .map_err(|err| map_sql_err("prepare export paragraphs", err))?;

        let mut chapters_json = Vec::with_capacity(chapter_rows.len());
        for (path, title) in chapter_rows {
            let para_rows = p_stmt
                .query_map(params![book_id, path], |r| {
                    let en: String = r.get(0)?;
                    let ru: Option<String> = r.get(1)?;
                    let img: Option<String> = r.get(2)?;
                    Ok(serde_json::json!({
                        "en": en,
                        "ru": ru,
                        "img": img,
                    }))
                })
                .map_err(|err| map_sql_err("query export paragraphs", err))?
                .collect::<Result<Vec<_>, _>>()
                .map_err(|err| map_sql_err("collect export paragraphs", err))?;

            chapters_json.push(serde_json::json!({
                "chapterName": title,
                "paragraphs": para_rows,
            }));
        }

        let root = serde_json::json!({
            "name": book.title,
            "author": book.author,
            "direction": format!("{}-{}", book.source_lang, book.target_lang),
            "chapters": chapters_json,
        });

        serde_json::to_string_pretty(&root)
            .map_err(|err| CoreError::Storage(format!("serialize sb export: {err}")))
    }

    /// Update or clear the parallel translation of a single paragraph (Parallator).
    pub fn update_paragraph_translation(
        &self,
        book_id: i64,
        chapter_path: &str,
        paragraph_index: u32,
        translation: Option<&str>,
    ) -> CoreResult<()> {
        let normalized_tr = translation
            .map(str::trim)
            .filter(|s| !s.is_empty())
            .map(str::to_string);
        let conn = self.lock_conn()?;
        let affected = conn
            .execute(
                "UPDATE paragraphs SET translation_text = ?1
                 WHERE book_id = ?2 AND chapter_path = ?3 AND paragraph_index = ?4",
                params![
                    normalized_tr,
                    book_id,
                    chapter_path,
                    i64::from(paragraph_index)
                ],
            )
            .map_err(|err| map_sql_err("update_paragraph_translation", err))?;

        if affected == 0 {
            return Err(CoreError::NotFound(format!(
                "paragraph {paragraph_index} in `{chapter_path}` for book {book_id} not found"
            )));
        }

        let has_any_tr: i64 = conn
            .query_row(
                "SELECT EXISTS(SELECT 1 FROM paragraphs WHERE book_id = ?1 AND translation_text IS NOT NULL AND translation_text != '')",
                [book_id],
                |r| r.get(0),
            )
            .map_err(|err| map_sql_err("check parallel paragraphs", err))?;

        conn.execute(
            "UPDATE books SET is_parallel = ?1 WHERE id = ?2",
            params![has_any_tr, book_id],
        )
        .map_err(|err| map_sql_err("update book is_parallel", err))?;
        Ok(())
    }

    /// Compute the top unknown/learning words in `book_id` sorted by frequency.
    pub fn top_unknown_words(&self, book_id: i64, limit: usize) -> CoreResult<Vec<WordFrequency>> {
        if limit == 0 {
            return Ok(Vec::new());
        }
        let book = self
            .get_book(book_id)?
            .ok_or_else(|| CoreError::NotFound(format!("book {book_id} not found")))?;

        let statuses = self.list_word_statuses(&book.source_lang)?;
        let status_map: HashMap<String, WordStatus> = statuses
            .into_iter()
            .map(|k| (k.normalized, k.status))
            .collect();

        let conn = self.lock_conn()?;
        let mut stmt = conn
            .prepare("SELECT words_json FROM paragraphs WHERE book_id = ?1")
            .map_err(|err| map_sql_err("prepare top_unknown_words", err))?;

        let rows = stmt
            .query_map([book_id], |r| r.get::<_, String>(0))
            .map_err(|err| map_sql_err("query top_unknown_words", err))?;

        let mut counts: HashMap<String, u32> = HashMap::new();
        for row in rows {
            let json_str = row.map_err(|err| map_sql_err("read words_json", err))?;
            let spans: Vec<WordSpan> = serde_json::from_str(&json_str).unwrap_or_default();
            for span in spans {
                if span.normalized.is_empty() {
                    continue;
                }
                let st = status_map
                    .get(&span.normalized)
                    .copied()
                    .unwrap_or(WordStatus::New);
                if matches!(st, WordStatus::Known | WordStatus::Ignored) {
                    continue;
                }
                *counts.entry(span.normalized).or_insert(0) += 1;
            }
        }

        let mut ranked: Vec<WordFrequency> = counts
            .into_iter()
            .map(|(normalized, occurrences)| {
                let status = status_map
                    .get(&normalized)
                    .copied()
                    .unwrap_or(WordStatus::New);
                WordFrequency {
                    normalized,
                    occurrences,
                    status,
                }
            })
            .collect();

        ranked.sort_by(|a, b| {
            b.occurrences
                .cmp(&a.occurrences)
                .then_with(|| a.normalized.cmp(&b.normalized))
        });
        ranked.truncate(limit);
        Ok(ranked)
    }

    /// Upsert the reading position bookmark for a book.
    pub fn save_bookmark(&self, bookmark: &Bookmark) -> CoreResult<()> {
        let conn = self.lock_conn()?;
        conn.execute(
            "INSERT INTO bookmarks (book_id, chapter_path, paragraph_index, scroll_offset_px, updated_at_epoch_ms)
             VALUES (?1, ?2, ?3, ?4, ?5)
             ON CONFLICT(book_id) DO UPDATE SET
                 chapter_path = excluded.chapter_path,
                 paragraph_index = excluded.paragraph_index,
                 scroll_offset_px = excluded.scroll_offset_px,
                 updated_at_epoch_ms = excluded.updated_at_epoch_ms",
            params![
                bookmark.book_id,
                bookmark.chapter_path,
                i64::from(bookmark.paragraph_index),
                bookmark.scroll_offset_px,
                bookmark.updated_at_epoch_ms,
            ],
        )
        .map_err(|err| map_sql_err("save_bookmark", err))?;
        Ok(())
    }

    /// Retrieve the saved bookmark for a book, if any.
    pub fn get_bookmark(&self, book_id: i64) -> CoreResult<Option<Bookmark>> {
        let conn = self.lock_conn()?;
        conn.query_row(
            "SELECT book_id, chapter_path, paragraph_index, scroll_offset_px, updated_at_epoch_ms
             FROM bookmarks WHERE book_id = ?1",
            [book_id],
            |row| {
                Ok(Bookmark {
                    book_id: row.get(0)?,
                    chapter_path: row.get(1)?,
                    paragraph_index: row.get::<_, i64>(2)? as u32,
                    scroll_offset_px: row.get(3)?,
                    updated_at_epoch_ms: row.get(4)?,
                })
            },
        )
        .optional()
        .map_err(|err| map_sql_err("get_bookmark", err))
    }

    /// Add a user highlight/emphasis span and return its generated row ID.
    pub fn add_emphasis(&self, span: &EmphasisSpan) -> CoreResult<i64> {
        let conn = self.lock_conn()?;
        conn.execute(
            "INSERT INTO emphases (book_id, chapter_path, paragraph_index, start_byte, end_byte, color_hex, note)
             VALUES (?1, ?2, ?3, ?4, ?5, ?6, ?7)",
            params![
                span.book_id,
                span.chapter_path,
                i64::from(span.paragraph_index),
                i64::from(span.start_byte),
                i64::from(span.end_byte),
                span.color_hex,
                span.note,
            ],
        )
        .map_err(|err| map_sql_err("add_emphasis", err))?;
        Ok(conn.last_insert_rowid())
    }

    /// List all highlight/emphasis spans across all chapters of a book.
    pub fn list_all_emphases(&self, book_id: i64) -> CoreResult<Vec<EmphasisSpan>> {
        let conn = self.lock_conn()?;
        let mut stmt = conn
            .prepare(
                "SELECT id, book_id, chapter_path, paragraph_index, start_byte, end_byte, color_hex, note
                 FROM emphases WHERE book_id = ?1 ORDER BY chapter_path, paragraph_index, start_byte",
            )
            .map_err(|err| map_sql_err("prepare list_all_emphases", err))?;

        let rows = stmt
            .query_map([book_id], |row| {
                Ok(EmphasisSpan {
                    id: row.get(0)?,
                    book_id: row.get(1)?,
                    chapter_path: row.get(2)?,
                    paragraph_index: row.get::<_, i64>(3)? as u32,
                    start_byte: row.get::<_, i64>(4)? as u32,
                    end_byte: row.get::<_, i64>(5)? as u32,
                    color_hex: row.get(6)?,
                    note: row.get(7)?,
                })
            })
            .map_err(|err| map_sql_err("query list_all_emphases", err))?;

        rows.collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect list_all_emphases", err))
    }

    /// List all highlight/emphasis spans for a given chapter.
    pub fn list_emphases(&self, book_id: i64, chapter_path: &str) -> CoreResult<Vec<EmphasisSpan>> {
        let conn = self.lock_conn()?;
        let mut stmt = conn
            .prepare(
                "SELECT id, book_id, chapter_path, paragraph_index, start_byte, end_byte, color_hex, note
                 FROM emphases WHERE book_id = ?1 AND chapter_path = ?2 ORDER BY paragraph_index, start_byte",
            )
            .map_err(|err| map_sql_err("prepare list_emphases", err))?;

        let rows = stmt
            .query_map(params![book_id, chapter_path], |row| {
                Ok(EmphasisSpan {
                    id: row.get(0)?,
                    book_id: row.get(1)?,
                    chapter_path: row.get(2)?,
                    paragraph_index: row.get::<_, i64>(3)? as u32,
                    start_byte: row.get::<_, i64>(4)? as u32,
                    end_byte: row.get::<_, i64>(5)? as u32,
                    color_hex: row.get(6)?,
                    note: row.get(7)?,
                })
            })
            .map_err(|err| map_sql_err("query list_emphases", err))?;

        rows.collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect list_emphases", err))
    }

    /// Delete an emphasis span by ID.
    pub fn delete_emphasis(&self, emphasis_id: i64) -> CoreResult<()> {
        let conn = self.lock_conn()?;
        conn.execute("DELETE FROM emphases WHERE id = ?1", [emphasis_id])
            .map_err(|err| map_sql_err("delete_emphasis", err))?;
        Ok(())
    }

    /// Increment reading time, words read, and translation clicks for `book_id`.
    pub fn record_reading_progress(
        &self,
        book_id: i64,
        delta_seconds: u64,
        words_read: u32,
        translation_clicks: u32,
        finished: bool,
    ) -> CoreResult<ReadingStats> {
        let conn = self.lock_conn()?;
        conn.execute(
            "INSERT INTO reading_stats (book_id, total_seconds, words_read, translation_clicks, finished)
             VALUES (?1, ?2, ?3, ?4, ?5)
             ON CONFLICT(book_id) DO UPDATE SET
                 total_seconds = reading_stats.total_seconds + excluded.total_seconds,
                 words_read = MAX(reading_stats.words_read, excluded.words_read),
                 translation_clicks = reading_stats.translation_clicks + excluded.translation_clicks,
                 finished = MAX(reading_stats.finished, excluded.finished)",
            params![
                book_id,
                delta_seconds as i64,
                i64::from(words_read),
                i64::from(translation_clicks),
                i32::from(finished),
            ],
        )
        .map_err(|err| map_sql_err("record_reading_progress", err))?;
        drop(conn);
        self.get_reading_stats(book_id)
    }

    /// Fetch reading statistics for `book_id`.
    pub fn get_reading_stats(&self, book_id: i64) -> CoreResult<ReadingStats> {
        let conn = self.lock_conn()?;
        let stats = conn
            .query_row(
                "SELECT book_id, total_seconds, words_read, translation_clicks, finished
                 FROM reading_stats WHERE book_id = ?1",
                [book_id],
                |row| {
                    Ok(ReadingStats {
                        book_id: row.get(0)?,
                        total_seconds: row.get::<_, i64>(1)? as u64,
                        words_read: row.get::<_, i64>(2)? as u32,
                        translation_clicks: row.get::<_, i64>(3)? as u32,
                        finished: row.get::<_, i32>(4)? != 0,
                    })
                },
            )
            .optional()
            .map_err(|err| map_sql_err("get_reading_stats", err))?;

        Ok(stats.unwrap_or(ReadingStats {
            book_id,
            total_seconds: 0,
            words_read: 0,
            translation_clicks: 0,
            finished: false,
        }))
    }

    /// List reading statistics for all books in the library.
    pub fn list_all_reading_stats(&self) -> CoreResult<Vec<ReadingStats>> {
        let conn = self.lock_conn()?;
        let mut stmt = conn
            .prepare(
                "SELECT book_id, total_seconds, words_read, translation_clicks, finished
                 FROM reading_stats ORDER BY book_id DESC",
            )
            .map_err(|err| map_sql_err("prepare list_all_reading_stats", err))?;

        let rows = stmt
            .query_map([], |row| {
                Ok(ReadingStats {
                    book_id: row.get(0)?,
                    total_seconds: row.get::<_, i64>(1)? as u64,
                    words_read: row.get::<_, i64>(2)? as u32,
                    translation_clicks: row.get::<_, i64>(3)? as u32,
                    finished: row.get::<_, i32>(4)? != 0,
                })
            })
            .map_err(|err| map_sql_err("query list_all_reading_stats", err))?;

        rows.collect::<Result<Vec<_>, _>>()
            .map_err(|err| map_sql_err("collect list_all_reading_stats", err))
    }

    /// Aggregate reading statistics and card review counts across the entire library.
    pub fn get_global_reading_stats(&self) -> CoreResult<GlobalReadingStats> {
        let conn = self.lock_conn()?;
        let now_ms = now_epoch_ms();
        let total_books: i64 = conn
            .query_row("SELECT COUNT(*) FROM books", [], |r| r.get(0))
            .map_err(|err| map_sql_err("count books", err))?;

        let (finished_books, total_seconds, total_words_read, total_translation_clicks): (
            i64,
            i64,
            i64,
            i64,
        ) = conn
            .query_row(
                "SELECT COALESCE(SUM(finished), 0),
                        COALESCE(SUM(total_seconds), 0),
                        COALESCE(SUM(words_read), 0),
                        COALESCE(SUM(translation_clicks), 0)
                 FROM reading_stats",
                [],
                |r| Ok((r.get(0)?, r.get(1)?, r.get(2)?, r.get(3)?)),
            )
            .map_err(|err| map_sql_err("sum reading_stats", err))?;

        let (total_word_cards, due_review_cards): (i64, i64) = conn
            .query_row(
                "SELECT COUNT(*),
                        COALESCE(SUM(CASE WHEN next_review_epoch_ms <= ?1 THEN 1 ELSE 0 END), 0)
                 FROM word_cards",
                [now_ms],
                |r| Ok((r.get(0)?, r.get(1)?)),
            )
            .map_err(|err| map_sql_err("count word_cards", err))?;

        Ok(GlobalReadingStats {
            total_books: total_books as u32,
            finished_books: finished_books as u32,
            total_seconds: total_seconds as u64,
            total_words_read: total_words_read as u32,
            total_translation_clicks: total_translation_clicks as u32,
            total_word_cards: total_word_cards as u32,
            due_review_cards: due_review_cards as u32,
        })
    }
}

fn query_book_by_hash(
    conn: &rusqlite::Connection,
    content_hash: &str,
) -> CoreResult<Option<BookMeta>> {
    conn.query_row(
        "SELECT id, title, author, filename, content_hash, format,
                source_lang, target_lang, total_words, total_chapters,
                is_parallel, cover_path, added_at_epoch_ms
         FROM books WHERE content_hash = ?1",
        [content_hash],
        map_book_meta,
    )
    .optional()
    .map_err(|err| map_sql_err("query_book_by_hash", err))
}

fn map_book_meta(row: &Row<'_>) -> rusqlite::Result<BookMeta> {
    let format_str: String = row.get(5)?;
    let format = BookFormat::from_filename(&format!(".{format_str}")).unwrap_or(BookFormat::Txt);
    Ok(BookMeta {
        id: row.get(0)?,
        title: row.get(1)?,
        author: row.get(2)?,
        filename: row.get(3)?,
        content_hash: row.get(4)?,
        format,
        source_lang: row.get(6)?,
        target_lang: row.get(7)?,
        total_words: row.get::<_, i64>(8)? as u32,
        total_chapters: row.get::<_, i64>(9)? as u32,
        is_parallel: row.get::<_, i32>(10)? != 0,
        cover_path: row.get(11)?,
        added_at_epoch_ms: row.get(12)?,
    })
}

fn insert_chapters_recursive(
    tx: &Transaction<'_>,
    book_id: i64,
    parent_path: Option<&str>,
    chapters: &[Chapter],
    ordinal: &mut i64,
) -> CoreResult<()> {
    for chapter in chapters {
        let words_count: u32 = chapter
            .paragraphs
            .iter()
            .map(|p| p.words.len() as u32)
            .sum();

        tx.execute(
            "INSERT INTO chapters (book_id, parent_path, path, ordinal, title, description, words_count)
             VALUES (?1, ?2, ?3, ?4, ?5, ?6, ?7)",
            params![
                book_id,
                parent_path,
                chapter.path,
                *ordinal,
                chapter.title,
                chapter.description,
                i64::from(words_count),
            ],
        )
        .map_err(|err| map_sql_err("insert chapter", err))?;
        *ordinal += 1;

        for paragraph in &chapter.paragraphs {
            let words_json = serde_json::to_string(&paragraph.words)
                .map_err(|err| CoreError::Storage(format!("serialize words_json: {err}")))?;
            tx.execute(
                "INSERT INTO paragraphs (
                    book_id, chapter_path, paragraph_index,
                    original_text, translation_text, image_ref, is_heading, words_json
                ) VALUES (?1, ?2, ?3, ?4, ?5, ?6, ?7, ?8)",
                params![
                    book_id,
                    chapter.path,
                    i64::from(paragraph.index),
                    paragraph.original,
                    paragraph.translation,
                    paragraph.image_ref,
                    i32::from(paragraph.is_heading),
                    words_json,
                ],
            )
            .map_err(|err| map_sql_err("insert paragraph", err))?;
        }

        insert_chapters_recursive(
            tx,
            book_id,
            Some(&chapter.path),
            &chapter.sub_chapters,
            ordinal,
        )?;
    }
    Ok(())
}

fn count_document_words(chapters: &[Chapter]) -> u32 {
    chapters
        .iter()
        .map(|c| {
            let own: u32 = c.paragraphs.iter().map(|p| p.words.len() as u32).sum();
            own + count_document_words(&c.sub_chapters)
        })
        .sum()
}

fn count_document_chapters(chapters: &[Chapter]) -> u32 {
    chapters
        .iter()
        .map(|c| 1 + count_document_chapters(&c.sub_chapters))
        .sum()
}

fn build_chapter_tree(
    flat: &[(Option<String>, String, String, u32)],
    parent: Option<&str>,
) -> Vec<ChapterConfig> {
    let mut by_parent: HashMap<Option<&str>, Vec<(&str, &str, u32)>> = HashMap::new();
    for (p, path, title, words) in flat {
        by_parent
            .entry(p.as_deref())
            .or_default()
            .push((path.as_str(), title.as_str(), *words));
    }
    build_branch(&by_parent, parent)
}

fn build_branch(
    by_parent: &HashMap<Option<&str>, Vec<(&str, &str, u32)>>,
    parent: Option<&str>,
) -> Vec<ChapterConfig> {
    let Some(children) = by_parent.get(&parent) else {
        return Vec::new();
    };
    children
        .iter()
        .map(|(path, title, words_count)| ChapterConfig {
            path: (*path).to_string(),
            title: (*title).to_string(),
            words_count: *words_count,
            sub_chapters: build_branch(by_parent, Some(path)),
        })
        .collect()
}
