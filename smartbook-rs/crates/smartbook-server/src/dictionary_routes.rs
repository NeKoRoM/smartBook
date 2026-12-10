//! Dictionary cards, known-word statuses, offline dictionary seeding, and reading stats routes.

use core_app::CardExportFormat;
use core_model::{Direction, KnownWord, TranslationOutcome, TranslationProviderKind};
use core_storage::OfflineDictEntry;
use serde::Serialize;

use crate::http_codec::{HttpRequest, HttpResponse};
use crate::library_routes::map_core_error;
use crate::server_contract::{
    CardReviewRequest, CardsResponse, GlobalStatsResponse, OfflineDictSeedItem, RecordStatsRequest,
    SaveCardRequest, SeededCountResponse, StatsResponse, UpdateCardRequest, WordStatusRequest,
};
use crate::server_state::ServerState;

#[derive(Debug, Serialize)]
struct OkResponse {
    ok: bool,
}

#[derive(Debug, Serialize)]
struct WordStatusesResponse {
    words: Vec<KnownWord>,
}

/// `GET /api/v1/cards`
pub fn list_cards(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let lang = req.query_param("lang");
    let limit = req
        .query_param("limit")
        .and_then(|v| v.parse().ok())
        .unwrap_or(100);
    match state.dictionary.list_cards(lang, limit) {
        Ok(cards) => HttpResponse::json(200, &CardsResponse { cards }),
        Err(err) => map_core_error(err),
    }
}

/// `POST /api/v1/cards`
pub fn save_card(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let body: SaveCardRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    let outcome = TranslationOutcome {
        source_text: body.word,
        primary_translation: body.translation,
        transcription: body.transcription,
        variants: Vec::new(),
        provider: TranslationProviderKind::LocalCache,
        from_cache: true,
        latency_ms: 0,
    };
    match state.dictionary.save_card_from_outcome(
        &outcome,
        &body.source_lang,
        &body.target_lang,
        body.context_sentence,
        body.book_id,
    ) {
        Ok(card) => HttpResponse::json(201, &card),
        Err(err) => map_core_error(err),
    }
}

/// `PUT /api/v1/cards/{id}`
pub fn update_card(state: &ServerState, card_id: i64, req: &HttpRequest) -> HttpResponse {
    let body: UpdateCardRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    match state.dictionary.update_card(
        card_id,
        &body.translation,
        body.transcription.as_deref(),
        body.context_sentence.as_deref(),
    ) {
        Ok(card) => HttpResponse::json(200, &card),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/cards/export?format=csv|anki|txt&lang=...`
pub fn export_cards(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let lang = req.query_param("lang");
    let fmt = match req.query_param("format").unwrap_or("csv") {
        "anki" | "tsv" => CardExportFormat::AnkiTsv,
        "txt" => CardExportFormat::Txt,
        _ => CardExportFormat::Csv,
    };
    let mime = match fmt {
        CardExportFormat::Csv => "text/csv; charset=utf-8",
        CardExportFormat::AnkiTsv => "text/tab-separated-values; charset=utf-8",
        CardExportFormat::Txt => "text/plain; charset=utf-8",
    };
    match state.dictionary.export_cards(lang, fmt) {
        Ok(content) => HttpResponse::text(200, mime, content.into_bytes()),
        Err(err) => map_core_error(err),
    }
}

/// `DELETE /api/v1/cards/{id}`
pub fn delete_card(state: &ServerState, card_id: i64) -> HttpResponse {
    match state.dictionary.delete_card(card_id) {
        Ok(()) => HttpResponse::text(204, "text/plain; charset=utf-8", Vec::new()),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/words/status?lang=...`
pub fn list_word_statuses(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let lang = req.query_param("lang").unwrap_or("en");
    match state.store.list_word_statuses(lang) {
        Ok(words) => HttpResponse::json(200, &WordStatusesResponse { words }),
        Err(err) => map_core_error(err),
    }
}

/// `PUT /api/v1/words/status`
pub fn set_word_status(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let body: WordStatusRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    match state
        .dictionary
        .mark_word_status(&body.word, &body.source_lang, body.status)
    {
        Ok(()) => HttpResponse::json(200, &OkResponse { ok: true }),
        Err(err) => map_core_error(err),
    }
}

/// `POST /api/v1/dictionary/offline`
pub fn seed_offline_dictionary(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let items: Vec<OfflineDictSeedItem> = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    let entries: Vec<OfflineDictEntry> = items
        .into_iter()
        .map(|item| OfflineDictEntry {
            normalized_word: item.word,
            direction: Direction::new(item.from, item.to),
            primary_translation: item.translation,
            transcription: item.transcription,
            variants: Vec::new(),
        })
        .collect();
    match state.store.insert_offline_dictionary_entries(&entries) {
        Ok(inserted) => HttpResponse::json(200, &SeededCountResponse { inserted }),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/books/{id}/stats`
pub fn get_stats(state: &ServerState, book_id: i64) -> HttpResponse {
    match state.library.get_reading_stats(book_id) {
        Ok(stats) => HttpResponse::json(200, &StatsResponse { stats }),
        Err(err) => map_core_error(err),
    }
}

/// `POST /api/v1/statistics/time`
pub fn record_stats(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let body: RecordStatsRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    match state.store.record_reading_progress(
        body.book_id,
        body.delta_seconds,
        body.words_read,
        body.translation_clicks,
        body.finished,
    ) {
        Ok(stats) => HttpResponse::json(200, &StatsResponse { stats }),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/cards/due`
pub fn list_due_cards(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let lang = req.query_param("lang");
    let limit = req
        .query_param("limit")
        .and_then(|v| v.parse().ok())
        .unwrap_or(100);
    match state.dictionary.list_due_review_cards(lang, limit) {
        Ok(cards) => HttpResponse::json(200, &CardsResponse { cards }),
        Err(err) => map_core_error(err),
    }
}

/// `POST /api/v1/cards/{id}/review`
pub fn record_card_review(state: &ServerState, card_id: i64, req: &HttpRequest) -> HttpResponse {
    let body: CardReviewRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    match state
        .dictionary
        .record_card_review(card_id, body.remembered)
    {
        Ok(card) => HttpResponse::json(200, &card),
        Err(err) => map_core_error(err),
    }
}

/// `GET /api/v1/statistics/global`
pub fn get_global_stats(state: &ServerState) -> HttpResponse {
    match state.library.get_global_reading_stats() {
        Ok(stats) => HttpResponse::json(200, &GlobalStatsResponse { stats }),
        Err(err) => map_core_error(err),
    }
}
