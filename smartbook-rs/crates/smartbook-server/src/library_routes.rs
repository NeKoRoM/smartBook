//! Library, reader chapter, FTS5 search, bookmark, highlight, and TTS REST handlers.

use core_app::{build_tts_queue, NewHighlightRequest, SaveProgressRequest};
use core_model::CoreError;
use serde::Serialize;

use crate::http_codec::{HttpRequest, HttpResponse};
use crate::server_contract::{
    AddHighlightRequest, AnnotatedWordJsonDto, BookmarkResponse, BooksResponse, CatalogBookEntry,
    CatalogResponse, ChapterJsonResponse, CreatedIdResponse, HighlightsResponse, ImportBookRequest,
    ParagraphJsonDto, SaveBookmarkRequest, SearchResponse, TocResponse, TopWordsResponse,
    UpdateBookSettingsRequest, UpdateParagraphTranslationRequest,
};
use crate::server_state::ServerState;

#[derive(Debug, Serialize)]
struct TtsItemDto {
    chapter_path: String,
    paragraph_index: u32,
    text: String,
    language: String,
}

#[derive(Debug, Serialize)]
struct TtsResponse {
    items: Vec<TtsItemDto>,
}

/// `GET /api/v1/books`
pub fn list_books(state: &ServerState) -> HttpResponse {
    match state.library.list_books() {
        Ok(books) => HttpResponse::json(200, &BooksResponse { books }),
        Err(err) => map_core_error(err),
    }
}

/// `POST /api/v1/books/import`
pub fn import_book(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let body: ImportBookRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    let src = body.source_lang.as_deref().unwrap_or("en");
    let trg = body.target_lang.as_deref().unwrap_or("uk");
    match state
        .library
        .import_book_bytes(&body.filename, body.content.as_bytes(), src, trg)
    {
        Ok(meta) => HttpResponse::json(201, &meta),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/books/{id}`
pub fn get_book(state: &ServerState, book_id: i64) -> HttpResponse {
    match state.library.get_book(book_id) {
        Ok(Some(meta)) => HttpResponse::json(200, &meta),
        Ok(None) => HttpResponse::error(404, format!("book {book_id} not found")),
        Err(err) => map_core_error(err),
    }
}

/// `DELETE /api/v1/books/{id}`
pub fn delete_book(state: &ServerState, book_id: i64) -> HttpResponse {
    match state.library.delete_book(book_id) {
        Ok(()) => HttpResponse::text(204, "text/plain; charset=utf-8", Vec::new()),
        Err(err) => map_core_error(err),
    }
}

/// `PATCH /api/v1/books/{id}`
pub fn update_book_settings(state: &ServerState, book_id: i64, req: &HttpRequest) -> HttpResponse {
    let body: UpdateBookSettingsRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    match state.library.update_book_settings(
        book_id,
        &body.title,
        &body.source_lang,
        &body.target_lang,
        body.is_parallel,
    ) {
        Ok(meta) => HttpResponse::json(200, &meta),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/books/{id}/cover`
pub fn get_book_cover(state: &ServerState, book_id: i64) -> HttpResponse {
    match state.library.get_book_cover(book_id) {
        Ok(Some(bytes)) => HttpResponse::text(200, detect_mime_str(&bytes), bytes),
        Ok(None) => HttpResponse::error(404, format!("cover for book {book_id} not found")),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/books/{id}/media?id=...`
pub fn get_book_media(state: &ServerState, book_id: i64, req: &HttpRequest) -> HttpResponse {
    let Some(media_id) = req.query_param("id") else {
        return HttpResponse::error(400, "missing query param 'id'");
    };
    match state.library.get_book_media(book_id, media_id) {
        Ok(Some(asset)) => HttpResponse::text(200, detect_mime_str(&asset.bytes), asset.bytes),
        Ok(None) => HttpResponse::error(404, format!("media '{media_id}' not found")),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/books/{id}/export`
pub fn export_book_sb(state: &ServerState, book_id: i64) -> HttpResponse {
    match state.library.export_book_sb_json(book_id) {
        Ok(json) => HttpResponse::text(200, "application/json; charset=utf-8", json.into_bytes()),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/search?q=...`
pub fn search_all_books(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let query = req.query_param("q").unwrap_or("");
    let limit = req
        .query_param("limit")
        .and_then(|v| v.parse().ok())
        .unwrap_or(30);
    match state.library.search_all_books(query, limit) {
        Ok(hits) => HttpResponse::json(200, &serde_json::json!({ "hits": hits })),
        Err(err) => map_core_error(err),
    }
}

fn detect_mime_str(bytes: &[u8]) -> &'static str {
    if bytes.starts_with(b"\x89PNG\r\n\x1a\n") {
        "image/png"
    } else if bytes.starts_with(b"\xFF\xD8\xFF") {
        "image/jpeg"
    } else {
        "application/octet-stream"
    }
}

/// `GET /api/v1/books/{id}/toc`
pub fn list_toc(state: &ServerState, book_id: i64) -> HttpResponse {
    match state.library.list_toc(book_id) {
        Ok(chapters) => HttpResponse::json(200, &TocResponse { chapters }),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/books/{id}/chapters` (optional `?path=...` or path suffix).
pub fn open_chapter(state: &ServerState, book_id: i64, chapter_path: Option<&str>) -> HttpResponse {
    match state.reader.open_chapter(book_id, chapter_path) {
        Ok(view) => {
            let paragraphs: Vec<ParagraphJsonDto> = view
                .paragraphs
                .into_iter()
                .map(|p| ParagraphJsonDto {
                    index: p.index,
                    original: p.original,
                    translation: p.translation,
                    is_heading: p.is_heading,
                    words: p
                        .words
                        .into_iter()
                        .map(|w| AnnotatedWordJsonDto {
                            start_byte: w.span.start_byte,
                            end_byte: w.span.end_byte,
                            surface: w.span.surface,
                            normalized: w.span.normalized,
                            status: w.status,
                        })
                        .collect(),
                })
                .collect();
            HttpResponse::json(
                200,
                &ChapterJsonResponse {
                    book_id: view.book_id,
                    chapter_path: view.chapter_path,
                    chapter_title: view.chapter_title,
                    source_lang: view.source_lang,
                    target_lang: view.target_lang,
                    is_parallel: view.is_parallel,
                    paragraphs_count: paragraphs.len(),
                    paragraphs,
                },
            )
        }
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/books/{id}/search?q=...`
pub fn search_book(state: &ServerState, book_id: i64, req: &HttpRequest) -> HttpResponse {
    let q = req.query_param("q").unwrap_or("");
    let limit = req
        .query_param("limit")
        .and_then(|v| v.parse().ok())
        .unwrap_or(20);
    match state.library.search_in_book(book_id, q, limit) {
        Ok(hits) => HttpResponse::json(200, &SearchResponse { hits }),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/books/{id}/bookmark`
pub fn get_bookmark(state: &ServerState, book_id: i64) -> HttpResponse {
    match state.store.get_bookmark(book_id) {
        Ok(bookmark) => HttpResponse::json(200, &BookmarkResponse { bookmark }),
        Err(err) => map_core_error(err),
    }
}

/// `PUT /api/v1/books/{id}/bookmark`
pub fn save_bookmark(state: &ServerState, book_id: i64, req: &HttpRequest) -> HttpResponse {
    let body: SaveBookmarkRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    match state.reader.save_progress(SaveProgressRequest {
        book_id,
        chapter_path: body.chapter_path,
        paragraph_index: body.paragraph_index,
        scroll_offset_px: body.scroll_offset_px,
        delta_seconds: body.delta_seconds.unwrap_or(0),
        words_read: body.words_read.unwrap_or(0),
        finished: body.finished.unwrap_or(false),
    }) {
        Ok(stats) => HttpResponse::json(200, &stats),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/books/{id}/highlights?chapter=...`
pub fn list_highlights(state: &ServerState, book_id: i64, req: &HttpRequest) -> HttpResponse {
    let res = match req.query_param("chapter") {
        Some(chapter) => state.store.list_emphases(book_id, chapter),
        None => state.reader.list_all_highlights(book_id),
    };
    match res {
        Ok(highlights) => HttpResponse::json(200, &HighlightsResponse { highlights }),
        Err(err) => map_core_error(err),
    }
}

/// `POST /api/v1/books/{id}/highlights`
pub fn add_highlight(state: &ServerState, book_id: i64, req: &HttpRequest) -> HttpResponse {
    let body: AddHighlightRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    match state.reader.add_highlight(NewHighlightRequest {
        book_id,
        chapter_path: body.chapter_path,
        paragraph_index: body.paragraph_index,
        start_byte: body.start_byte,
        end_byte: body.end_byte,
        color_hex: body.color_hex,
        note: body.note,
    }) {
        Ok(id) => HttpResponse::json(201, &CreatedIdResponse { id }),
        Err(err) => map_core_error(err),
    }
}

/// `DELETE /api/v1/highlights/{id}`
pub fn delete_highlight(state: &ServerState, highlight_id: i64) -> HttpResponse {
    match state.reader.remove_highlight(highlight_id) {
        Ok(()) => HttpResponse::text(204, "text/plain; charset=utf-8", Vec::new()),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/books/{id}/tts?chapter=...&start=...`
pub fn get_tts_queue(state: &ServerState, book_id: i64, req: &HttpRequest) -> HttpResponse {
    let chapter = req.query_param("chapter");
    let start: u32 = req
        .query_param("start")
        .and_then(|v| v.parse().ok())
        .unwrap_or(0);
    match state.reader.open_chapter(book_id, chapter) {
        Ok(view) => {
            let items = build_tts_queue(&view, start)
                .into_iter()
                .map(|t| TtsItemDto {
                    chapter_path: t.chapter_path,
                    paragraph_index: t.paragraph_index,
                    text: t.text,
                    language: t.language,
                })
                .collect();
            HttpResponse::json(200, &TtsResponse { items })
        }
        Err(err) => map_core_error(err),
    }
}

/// `PUT /api/v1/books/{id}/chapters/paragraph` (Parallator)
pub fn update_paragraph_translation(
    state: &ServerState,
    book_id: i64,
    req: &HttpRequest,
) -> HttpResponse {
    let body: UpdateParagraphTranslationRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    match state.library.update_paragraph_translation(
        book_id,
        &body.chapter_path,
        body.paragraph_index,
        body.translation.as_deref(),
    ) {
        Ok(()) => HttpResponse::json(200, &serde_json::json!({ "ok": true })),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/books/{id}/vocabulary/top?limit=50`
pub fn top_unknown_words(state: &ServerState, book_id: i64, req: &HttpRequest) -> HttpResponse {
    let limit = req
        .query_param("limit")
        .and_then(|v| v.parse().ok())
        .unwrap_or(50);
    match state.library.top_unknown_words(book_id, limit) {
        Ok(words) => HttpResponse::json(200, &TopWordsResponse { words }),
        Err(err) => map_core_error(err),
    }
}

struct BuiltinCatalogItem {
    entry: CatalogBookEntry,
    sb_json: &'static str,
}

fn builtin_catalog() -> Vec<BuiltinCatalogItem> {
    vec![
        BuiltinCatalogItem {
            entry: CatalogBookEntry {
                slug: "starlight-harbor".to_string(),
                title: "The Starlight Harbor".to_string(),
                author: "SmartBook Classics".to_string(),
                level: "A2".to_string(),
                source_lang: "en".to_string(),
                target_lang: "uk".to_string(),
                summary: "Parallel maritime short story for everyday vocabulary.".to_string(),
            },
            sb_json: r#"{"name":"The Starlight Harbor","author":"SmartBook Classics","direction":"en-uk","chapters":[{"chapterName":"Chapter 1: Arrival","paragraphs":[{"en":"The starlight illuminated the quiet harbor.","ru":"Зоряне світло освітило тиху гавань."},{"en":"A distant beacon guided the ship home through the mist.","ru":"Далекий маяк вів корабель додому крізь туман."},{"en":"Sailors gathered along the stone pier to share stories.","ru":"Моряки зібралися вздовж кам'яного причалу, щоб поділитися історіями."}]}]}"#,
        },
        BuiltinCatalogItem {
            entry: CatalogBookEntry {
                slug: "coffee-in-kyiv".to_string(),
                title: "Morning Coffee in Kyiv".to_string(),
                author: "SmartBook Originals".to_string(),
                level: "B1".to_string(),
                source_lang: "en".to_string(),
                target_lang: "uk".to_string(),
                summary: "Conversational dual-language story set in a cozy bookshop.".to_string(),
            },
            sb_json: r#"{"name":"Morning Coffee in Kyiv","author":"SmartBook Originals","direction":"en-uk","chapters":[{"chapterName":"Chapter 1: The Bookshop","paragraphs":[{"en":"Rain tapped softly against the tall café window.","ru":"Дощ тихо стукав у високе вікно кав'ярні."},{"en":"She opened her notebook and underlined an unfamiliar phrase.","ru":"Вона відкрила нотатник і підкреслила незнайому фразу."}]}]}"#,
        },
    ]
}

/// `GET /api/v1/catalog`
pub fn list_catalog() -> HttpResponse {
    let books = builtin_catalog().into_iter().map(|i| i.entry).collect();
    HttpResponse::json(200, &CatalogResponse { books })
}

/// `POST /api/v1/catalog/{slug}/import`
pub fn import_catalog_book(state: &ServerState, slug: &str) -> HttpResponse {
    let Some(item) = builtin_catalog().into_iter().find(|i| i.entry.slug == slug) else {
        return HttpResponse::error(404, "catalog book not found");
    };
    let filename = format!("{slug}.sb");
    match state.library.import_book_bytes(
        &filename,
        item.sb_json.as_bytes(),
        &item.entry.source_lang,
        &item.entry.target_lang,
    ) {
        Ok(meta) => HttpResponse::json(201, &meta),
        Err(err) => map_core_error(err),
    }
}

pub(crate) fn map_core_error(err: CoreError) -> HttpResponse {
    match err {
        CoreError::NotFound(msg) => HttpResponse::error(404, msg),
        CoreError::InvalidInput(msg)
        | CoreError::TranslationRejected(msg)
        | CoreError::InvalidFormat { message: msg, .. }
        | CoreError::UnsafeArchivePath(msg) => HttpResponse::error(400, msg),
        CoreError::TranslationUnavailable(msg) => HttpResponse::error(503, msg),
        CoreError::Io(msg) | CoreError::Storage(msg) => HttpResponse::error(500, msg),
    }
}
