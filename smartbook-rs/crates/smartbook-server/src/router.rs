//! HTTP router and server lifecycle helpers (`serve_on` and `spawn_test_server`).

use std::net::SocketAddr;
use std::sync::Arc;

use tokio::net::TcpListener;
use tokio::task::JoinHandle;

use crate::dictionary_routes;
use crate::http_codec::{read_http_request, write_http_response, HttpRequest, HttpResponse};
use crate::library_routes;
use crate::server_contract::{HealthResponse, ProviderFaultConfig};
use crate::server_state::ServerState;
use crate::translation_routes;

/// Handle to a background test server bound to an ephemeral localhost port.
pub struct TestServerHandle {
    pub base_url: String,
    pub state: Arc<ServerState>,
    task: JoinHandle<()>,
}

impl Drop for TestServerHandle {
    fn drop(&mut self) {
        self.task.abort();
    }
}

/// Spawn an isolated test server on `127.0.0.1:0` and return its base URL and handle.
pub async fn spawn_test_server(state: Arc<ServerState>) -> std::io::Result<TestServerHandle> {
    let listener = TcpListener::bind("127.0.0.1:0").await?;
    let addr = listener.local_addr()?;
    let state_clone = Arc::clone(&state);
    let task = tokio::spawn(async move {
        let _ = serve_listener(listener, state_clone).await;
    });
    Ok(TestServerHandle {
        base_url: format!("http://{addr}"),
        state,
        task,
    })
}

/// Bind to `addr` and serve requests until shutdown.
pub async fn serve_on(addr: SocketAddr, state: Arc<ServerState>) -> std::io::Result<()> {
    let listener = TcpListener::bind(addr).await?;
    serve_listener(listener, state).await
}

async fn serve_listener(listener: TcpListener, state: Arc<ServerState>) -> std::io::Result<()> {
    loop {
        let (mut stream, _) = listener.accept().await?;
        let state_ref = Arc::clone(&state);
        tokio::spawn(async move {
            if let Ok(Some(req)) = read_http_request(&mut stream).await {
                let resp = route_request(&state_ref, &req).await;
                let _ = write_http_response(&mut stream, &resp).await;
            }
        });
    }
}

async fn route_request(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let method = req.method.as_str();
    let path = req.path.as_str();

    if method == "OPTIONS" {
        return HttpResponse::text(204, "text/plain; charset=utf-8", Vec::new());
    }

    // Translation provider endpoints (compatible with Google, Reverso, DeepL, OpenAI, Claude)
    match (method, path) {
        ("GET", "/translate_a/single") => {
            return translation_routes::handle_google_gtx(state, req).await
        }
        ("POST", "/translate/v1/translation") => {
            return translation_routes::handle_reverso(state, req).await;
        }
        ("POST", "/v2/translate") => return translation_routes::handle_deepl(state, req).await,
        ("POST", "/v1/chat/completions") => {
            return translation_routes::handle_openai(state, req).await;
        }
        ("POST", "/v1/messages") => return translation_routes::handle_claude(state, req).await,
        ("POST", "/api/v1/translate") => {
            return translation_routes::handle_unified_translate(state, req).await;
        }
        ("POST", "/api/v1/explain") => {
            return translation_routes::handle_explain(state, req).await;
        }
        _ => {}
    }

    // Health & fault injection
    match (method, path) {
        ("GET", "/api/v1/health") => {
            let books_count = state.library.list_books().map(|b| b.len()).unwrap_or(0);
            let cards_count = state
                .dictionary
                .list_cards(None, 10_000)
                .map(|c| c.len())
                .unwrap_or(0);
            return HttpResponse::json(
                200,
                &HealthResponse {
                    status: "ok".to_string(),
                    books_count,
                    cards_count,
                    fault_config: state.current_fault_config(),
                },
            );
        }
        ("GET", "/api/v1/test/fault-mode") => {
            return HttpResponse::json(200, &state.current_fault_config());
        }
        ("POST", "/api/v1/test/fault-mode") => {
            let cfg: ProviderFaultConfig = match req.json() {
                Ok(c) => c,
                Err(resp) => return resp,
            };
            state.set_fault_config(cfg.clone());
            return HttpResponse::json(200, &cfg);
        }
        _ => {}
    }

    // Dictionary, words & statistics
    match (method, path) {
        ("GET", "/api/v1/cards") => return dictionary_routes::list_cards(state, req),
        ("GET", "/api/v1/cards/due") => return dictionary_routes::list_due_cards(state, req),
        ("GET", "/api/v1/cards/export") => return dictionary_routes::export_cards(state, req),
        ("POST", "/api/v1/cards") => return dictionary_routes::save_card(state, req),
        ("GET", "/api/v1/words/status") => {
            return dictionary_routes::list_word_statuses(state, req)
        }
        ("PUT", "/api/v1/words/status") => return dictionary_routes::set_word_status(state, req),
        ("GET", "/api/v1/catalog") => return library_routes::list_catalog(),
        ("POST", "/api/v1/dictionary/offline") => {
            return dictionary_routes::seed_offline_dictionary(state, req);
        }
        ("POST", "/api/v1/statistics/time") => return dictionary_routes::record_stats(state, req),
        ("GET", "/api/v1/statistics/global") => return dictionary_routes::get_global_stats(state),
        ("GET", "/api/v1/settings") => match state.reader.get_settings() {
            Ok(settings) => return HttpResponse::json(200, &settings),
            Err(err) => return library_routes::map_core_error(err),
        },
        ("PUT", "/api/v1/settings") => {
            let settings: core_model::ReaderSettings = match req.json() {
                Ok(s) => s,
                Err(resp) => return resp,
            };
            match state.reader.save_settings(&settings) {
                Ok(()) => return HttpResponse::json(200, &settings),
                Err(err) => return library_routes::map_core_error(err),
            }
        }
        _ => {}
    }

    if let Some(rest) = path.strip_prefix("/api/v1/catalog/") {
        if let Some(slug) = rest.strip_suffix("/import") {
            if method == "POST" {
                return library_routes::import_catalog_book(state, slug);
            }
        }
    }

    if let Some(rest) = path.strip_prefix("/api/v1/cards/") {
        if let Some(id_str) = rest.strip_suffix("/review") {
            if method == "POST" {
                if let Ok(card_id) = id_str.parse::<i64>() {
                    return dictionary_routes::record_card_review(state, card_id, req);
                }
            }
        }
        if let Ok(card_id) = rest.parse::<i64>() {
            match method {
                "PUT" => return dictionary_routes::update_card(state, card_id, req),
                "DELETE" => return dictionary_routes::delete_card(state, card_id),
                _ => {}
            }
        }
    }

    if let Some(id_str) = path.strip_prefix("/api/v1/highlights/") {
        if method == "DELETE" {
            if let Ok(hid) = id_str.parse::<i64>() {
                return library_routes::delete_highlight(state, hid);
            }
        }
    }

    // Books & reader endpoints
    match (method, path) {
        ("GET", "/api/v1/books") => return library_routes::list_books(state),
        ("POST", "/api/v1/books/import") => return library_routes::import_book(state, req),
        ("GET", "/api/v1/search") => return library_routes::search_all_books(state, req),
        _ => {}
    }

    if let Some(rest) = path.strip_prefix("/api/v1/books/") {
        return route_book_subpath(state, method, rest, req);
    }

    HttpResponse::error(404, format!("route not found: {method} {path}"))
}

fn route_book_subpath(
    state: &ServerState,
    method: &str,
    rest: &str,
    req: &HttpRequest,
) -> HttpResponse {
    let mut segments = rest.splitn(3, '/');
    let Some(id_str) = segments.next() else {
        return HttpResponse::error(404, "missing book id");
    };
    let Ok(book_id) = id_str.parse::<i64>() else {
        return HttpResponse::error(400, "invalid book id");
    };

    let sub = segments.next().unwrap_or("");
    let tail = segments.next();

    match (method, sub) {
        ("GET", "") => library_routes::get_book(state, book_id),
        ("PATCH", "") => library_routes::update_book_settings(state, book_id, req),
        ("DELETE", "") => library_routes::delete_book(state, book_id),
        ("GET", "cover") => library_routes::get_book_cover(state, book_id),
        ("GET", "media") => library_routes::get_book_media(state, book_id, req),
        ("GET", "export") => library_routes::export_book_sb(state, book_id),
        ("GET", "toc") => library_routes::list_toc(state, book_id),
        ("GET", "chapters") => {
            let chapter_path = tail.or_else(|| req.query_param("path"));
            library_routes::open_chapter(state, book_id, chapter_path)
        }
        ("PUT", "chapters") if tail == Some("paragraph") => {
            library_routes::update_paragraph_translation(state, book_id, req)
        }
        ("GET", "vocabulary") if tail == Some("top") => {
            library_routes::top_unknown_words(state, book_id, req)
        }
        ("GET", "search") => library_routes::search_book(state, book_id, req),
        ("GET", "bookmark") => library_routes::get_bookmark(state, book_id),
        ("PUT", "bookmark") => library_routes::save_bookmark(state, book_id, req),
        ("GET", "highlights") => library_routes::list_highlights(state, book_id, req),
        ("POST", "highlights") => library_routes::add_highlight(state, book_id, req),
        ("GET", "tts") => library_routes::get_tts_queue(state, book_id, req),
        ("GET", "stats") => dictionary_routes::get_stats(state, book_id),
        _ => HttpResponse::error(404, format!("unknown book subroute: {method} {sub}")),
    }
}
