//! End-to-end HTTP integration tests for `smartbook-server`.

use std::sync::Arc;

use core_model::{Direction, TranslationProviderKind, TranslationRequest};
use core_storage::SqliteStore;
use core_translation::{
    ByokBackend, ByokKind, GoogleDirectBackend, ReversoDirectBackend, TranslationOrchestrator,
};
use serde_json::{json, Value};

use crate::{spawn_test_server, FaultMode, ProviderFaultConfig, ServerState};

fn http_client() -> reqwest::Client {
    reqwest::Client::builder()
        .no_proxy()
        .build()
        .expect("no-proxy client")
}

#[tokio::test]
async fn library_reader_dictionary_and_stats_rest_lifecycle() {
    let store = Arc::new(SqliteStore::open_in_memory().expect("db"));
    let state = Arc::new(ServerState::new(store).expect("state"));
    let server = spawn_test_server(state).await.expect("spawn");
    let client = http_client();
    let base = &server.base_url;

    // 1. Health check
    let health: Value = client
        .get(format!("{base}/api/v1/health"))
        .send()
        .await
        .expect("health")
        .json()
        .await
        .expect("health json");
    assert_eq!(health["status"], "ok");

    // 2. Import .sb parallel book
    let sb_content = r#"{
      "name": "Harbor Lantern",
      "author": "Test Author",
      "direction": "en-uk",
      "chapters": [{
        "chapterName": "Chapter 1",
        "paragraphs": [
          {"en": "The lantern glowed near the harbor.", "ru": "Ліхтар світився біля гавані."},
          {"en": "Starlight fell on quiet water.", "ru": "Зоряне світло падало на тиху воду."}
        ]
      }]
    }"#;
    let imported: Value = client
        .post(format!("{base}/api/v1/books/import"))
        .json(&json!({
            "filename": "harbor.sb",
            "content": sb_content,
            "source_lang": "en",
            "target_lang": "uk"
        }))
        .send()
        .await
        .expect("import")
        .json()
        .await
        .expect("import json");
    let book_id = imported["id"].as_i64().expect("book_id");
    assert_eq!(imported["title"], "Harbor Lantern");

    // 3. List books & TOC & Chapter & FTS5 search & TTS
    let books: Value = client
        .get(format!("{base}/api/v1/books"))
        .send()
        .await
        .expect("books")
        .json()
        .await
        .expect("books json");
    assert_eq!(books["books"].as_array().expect("arr").len(), 1);

    let toc: Value = client
        .get(format!("{base}/api/v1/books/{book_id}/toc"))
        .send()
        .await
        .expect("toc")
        .json()
        .await
        .expect("toc json");
    let ch_path = toc["chapters"][0]["path"].as_str().expect("ch_path");

    let chapter: Value = client
        .get(format!("{base}/api/v1/books/{book_id}/chapters/{ch_path}"))
        .send()
        .await
        .expect("chapter")
        .json()
        .await
        .expect("chapter json");
    assert_eq!(chapter["paragraphs_count"], 2);

    let search: Value = client
        .get(format!("{base}/api/v1/books/{book_id}/search?q=lantern"))
        .send()
        .await
        .expect("search")
        .json()
        .await
        .expect("search json");
    assert_eq!(search["hits"].as_array().expect("hits").len(), 1);

    let tts: Value = client
        .get(format!(
            "{base}/api/v1/books/{book_id}/tts?chapter={ch_path}&start=1"
        ))
        .send()
        .await
        .expect("tts")
        .json()
        .await
        .expect("tts json");
    assert_eq!(tts["items"].as_array().expect("tts items").len(), 1);

    // 4. Bookmark, highlight, word status, card, and stats
    let bm_resp = client
        .put(format!("{base}/api/v1/books/{book_id}/bookmark"))
        .json(&json!({
            "chapter_path": ch_path,
            "paragraph_index": 1,
            "scroll_offset_px": 240,
            "delta_seconds": 30,
            "words_read": 10,
            "finished": false
        }))
        .send()
        .await
        .expect("put bookmark");
    assert_eq!(bm_resp.status().as_u16(), 200);

    let bm_get: Value = client
        .get(format!("{base}/api/v1/books/{book_id}/bookmark"))
        .send()
        .await
        .expect("get bookmark")
        .json()
        .await
        .expect("bm json");
    assert_eq!(bm_get["bookmark"]["paragraph_index"], 1);

    let hl_created: Value = client
        .post(format!("{base}/api/v1/books/{book_id}/highlights"))
        .json(&json!({
            "chapter_path": ch_path,
            "paragraph_index": 0,
            "start_byte": 4,
            "end_byte": 11,
            "color_hex": "#FFE082",
            "note": "key noun"
        }))
        .send()
        .await
        .expect("add highlight")
        .json()
        .await
        .expect("hl json");
    let hl_id = hl_created["id"].as_i64().expect("hl_id");

    let hl_list: Value = client
        .get(format!(
            "{base}/api/v1/books/{book_id}/highlights?chapter={ch_path}"
        ))
        .send()
        .await
        .expect("list highlights")
        .json()
        .await
        .expect("hl list");
    assert_eq!(hl_list["highlights"].as_array().expect("arr").len(), 1);

    let del_hl = client
        .delete(format!("{base}/api/v1/highlights/{hl_id}"))
        .send()
        .await
        .expect("del hl");
    assert_eq!(del_hl.status().as_u16(), 204);

    let status_put = client
        .put(format!("{base}/api/v1/words/status"))
        .json(&json!({ "word": "lantern", "source_lang": "en", "status": "Known" }))
        .send()
        .await
        .expect("put word status");
    assert_eq!(status_put.status().as_u16(), 200);

    let card: Value = client
        .post(format!("{base}/api/v1/cards"))
        .json(&json!({
            "word": "harbor",
            "translation": "гавань",
            "transcription": "ˈhɑːrbər",
            "context_sentence": "The lantern glowed near the harbor.",
            "source_lang": "en",
            "target_lang": "uk",
            "book_id": book_id
        }))
        .send()
        .await
        .expect("save card")
        .json()
        .await
        .expect("card json");
    let card_id = card["id"].as_i64().expect("card_id");
    assert_eq!(card["translation"], "гавань");

    let cards: Value = client
        .get(format!("{base}/api/v1/cards?lang=en"))
        .send()
        .await
        .expect("list cards")
        .json()
        .await
        .expect("cards json");
    assert_eq!(cards["cards"].as_array().expect("arr").len(), 1);

    let updated_card: Value = client
        .put(format!("{base}/api/v1/cards/{card_id}"))
        .json(&json!({
            "translation": "гавань, порт",
            "transcription": "ˈhɑːrbər",
            "context_sentence": "Safe harbor."
        }))
        .send()
        .await
        .expect("update card")
        .json()
        .await
        .expect("updated card json");
    assert_eq!(updated_card["translation"], "гавань, порт");

    let anki_export = client
        .get(format!("{base}/api/v1/cards/export?format=anki&lang=en"))
        .send()
        .await
        .expect("export anki")
        .text()
        .await
        .expect("anki text");
    assert!(anki_export.contains("harbor\tгавань, порт"));

    let global_search: Value = client
        .get(format!("{base}/api/v1/search?q=lantern"))
        .send()
        .await
        .expect("global search")
        .json()
        .await
        .expect("global search json");
    assert_eq!(global_search["hits"].as_array().expect("hits").len(), 1);

    let patched_book: Value = client
        .patch(format!("{base}/api/v1/books/{book_id}"))
        .json(&json!({
            "title": "Harbor Tales",
            "source_lang": "en",
            "target_lang": "uk",
            "is_parallel": false
        }))
        .send()
        .await
        .expect("patch book")
        .json()
        .await
        .expect("patched book json");
    assert_eq!(patched_book["title"], "Harbor Tales");

    let exported_sb = client
        .get(format!("{base}/api/v1/books/{book_id}/export"))
        .send()
        .await
        .expect("export sb")
        .text()
        .await
        .expect("sb text");
    assert!(exported_sb.contains("Harbor Tales"));

    let stats_post: Value = client
        .post(format!("{base}/api/v1/statistics/time"))
        .json(&json!({
            "book_id": book_id,
            "delta_seconds": 15,
            "words_read": 12,
            "translation_clicks": 2,
            "finished": true
        }))
        .send()
        .await
        .expect("stats post")
        .json()
        .await
        .expect("stats json");
    assert_eq!(stats_post["stats"]["total_seconds"], 45);
    assert_eq!(stats_post["stats"]["translation_clicks"], 2);
    assert_eq!(stats_post["stats"]["finished"], true);

    // Card update, SRS due/review, export, global stats, and book-wide highlights
    let updated_card: Value = client
        .put(format!("{base}/api/v1/cards/{card_id}"))
        .json(&json!({
            "translation": "рятівний маяк",
            "transcription": "ˈbiːkən",
            "context_sentence": "The beacon shone."
        }))
        .send()
        .await
        .expect("put card")
        .json()
        .await
        .expect("updated card json");
    assert_eq!(updated_card["translation"], "рятівний маяк");

    let due_cards: Value = client
        .get(format!("{base}/api/v1/cards/due"))
        .send()
        .await
        .expect("due cards")
        .json()
        .await
        .expect("due cards json");
    assert_eq!(due_cards["cards"].as_array().expect("cards").len(), 1);

    let reviewed: Value = client
        .post(format!("{base}/api/v1/cards/{card_id}/review"))
        .json(&json!({ "remembered": true }))
        .send()
        .await
        .expect("review card")
        .json()
        .await
        .expect("reviewed json");
    assert_eq!(reviewed["review_count"], 1);
    assert_eq!(reviewed["correct_count"], 1);

    let exported_anki = client
        .get(format!("{base}/api/v1/cards/export?format=anki"))
        .send()
        .await
        .expect("export anki")
        .text()
        .await
        .expect("anki text");
    assert!(exported_anki.contains("harbor\tрятівний маяк"));

    let global_stats: Value = client
        .get(format!("{base}/api/v1/statistics/global"))
        .send()
        .await
        .expect("global stats")
        .json()
        .await
        .expect("global stats json");
    assert_eq!(
        global_stats["stats"]["total_books"], 1,
        "global_stats={global_stats}"
    );
    assert_eq!(global_stats["stats"]["finished_books"], 1);

    let all_hl: Value = client
        .get(format!("{base}/api/v1/books/{book_id}/highlights"))
        .send()
        .await
        .expect("all highlights")
        .json()
        .await
        .expect("all hl json");
    assert!(all_hl["highlights"].is_array());

    // Parallator & Top Unknown Words endpoints
    let parallator_resp = client
        .put(format!("{base}/api/v1/books/{book_id}/chapters/paragraph"))
        .json(&json!({
            "chapter_path": "0",
            "paragraph_index": 0,
            "translation": "Оновлений паралельний переклад."
        }))
        .send()
        .await
        .expect("parallator put");
    assert_eq!(parallator_resp.status().as_u16(), 200);

    let top_vocab: Value = client
        .get(format!(
            "{base}/api/v1/books/{book_id}/vocabulary/top?limit=10"
        ))
        .send()
        .await
        .expect("top vocab")
        .json()
        .await
        .expect("top vocab json");
    assert!(!top_vocab["words"].as_array().expect("words").is_empty());

    let del_card = client
        .delete(format!("{base}/api/v1/cards/{card_id}"))
        .send()
        .await
        .expect("del card");
    assert_eq!(del_card.status().as_u16(), 204);

    let del_book = client
        .delete(format!("{base}/api/v1/books/{book_id}"))
        .send()
        .await
        .expect("del book");
    assert_eq!(del_book.status().as_u16(), 204);
}

#[tokio::test]
async fn translation_backends_and_fault_failover_against_local_server() {
    let server_store = Arc::new(SqliteStore::open_in_memory().expect("server db"));
    let state = Arc::new(ServerState::new(server_store).expect("state"));
    let server = spawn_test_server(state).await.expect("spawn");
    let client = http_client();
    let base = &server.base_url;

    // Seed custom entry via REST API
    let seed_resp = client
        .post(format!("{base}/api/v1/dictionary/offline"))
        .json(&json!([{
            "word": "compass",
            "from": "en",
            "to": "uk",
            "translation": "компас",
            "transcription": "ˈkʌmpəs"
        }]))
        .send()
        .await
        .expect("seed");
    assert_eq!(seed_resp.status().as_u16(), 200);

    // Unified translate endpoint
    let unified: Value = client
        .post(format!("{base}/api/v1/translate"))
        .json(&json!({
            "text": "compass",
            "from": "en",
            "to": "uk"
        }))
        .send()
        .await
        .expect("unified")
        .json()
        .await
        .expect("unified json");
    assert_eq!(unified["outcome"]["primary_translation"], "компас");

    // Client orchestrator talking to local server (Google -> Reverso -> DeepL -> OpenAI -> Claude)
    let client_store = Arc::new(SqliteStore::open_in_memory().expect("client db"));
    let orch = TranslationOrchestrator::new(
        client_store,
        vec![
            Arc::new(GoogleDirectBackend::with_base_url(client.clone(), base)),
            Arc::new(ReversoDirectBackend::with_base_url(client.clone(), base)),
            Arc::new(ByokBackend::with_base_url(
                client.clone(),
                ByokKind::DeepL,
                "k-deepl",
                base,
            )),
            Arc::new(ByokBackend::with_base_url(
                client.clone(),
                ByokKind::OpenAi {
                    model: "gpt-4o-mini".to_string(),
                },
                "k-openai",
                base,
            )),
            Arc::new(ByokBackend::with_base_url(
                client.clone(),
                ByokKind::Claude {
                    model: "claude-3-5-haiku-latest".to_string(),
                },
                "k-claude",
                base,
            )),
        ],
    );

    // Healthy: hits GoogleDirect first
    let first = orch
        .translate(&TranslationRequest {
            text: "lantern".to_string(),
            direction: Direction::new("en", "uk"),
            context_sentence: None,
            book_id: None,
            is_single_word: true,
        })
        .await
        .expect("google direct");
    assert_eq!(first.primary_translation, "ліхтар");
    assert_eq!(first.provider, TranslationProviderKind::GoogleDirect);

    // Inject faults: Google=503, Reverso=UpdateStub ("Please update..."), DeepL=EmptyResponse -> fails over to OpenAI!
    let fault_cfg = ProviderFaultConfig {
        google: FaultMode::Http503,
        reverso: FaultMode::UpdateStub,
        deepl: FaultMode::EmptyResponse,
        openai: FaultMode::Healthy,
        claude: FaultMode::Healthy,
        artificial_delay_ms: 0,
    };
    let set_fault = client
        .post(format!("{base}/api/v1/test/fault-mode"))
        .json(&fault_cfg)
        .send()
        .await
        .expect("set fault");
    assert_eq!(set_fault.status().as_u16(), 200);

    let failover = orch
        .translate(&TranslationRequest {
            text: "compass".to_string(),
            direction: Direction::new("en", "uk"),
            context_sentence: Some("Use the compass to find north.".to_string()),
            book_id: None,
            is_single_word: true,
        })
        .await
        .expect("failover to openai");
    assert_eq!(failover.primary_translation, "компас");
    assert_eq!(failover.provider, TranslationProviderKind::OpenAiByok);
}

#[tokio::test]
async fn srt_import_and_preferred_provider_translation_work() {
    let server_store = Arc::new(SqliteStore::open_in_memory().expect("server db"));
    let state = Arc::new(ServerState::new(server_store).expect("state"));
    let server = spawn_test_server(state).await.expect("spawn");
    let client = http_client();
    let base = &server.base_url;

    let srt_body = "1\n00:00:01,000 --> 00:00:03,000\n<i>The harbor is quiet.</i>\n\n";
    let imported: Value = client
        .post(format!("{base}/api/v1/books/import"))
        .json(&json!({
            "filename": "pilot.srt",
            "content": srt_body,
            "source_lang": "en",
            "target_lang": "uk"
        }))
        .send()
        .await
        .expect("import srt")
        .json()
        .await
        .expect("srt json");
    assert_eq!(imported["format"], "Srt");
    assert_eq!(imported["title"], "pilot");

    let tr: Value = client
        .post(format!("{base}/api/v1/translate"))
        .json(&json!({
            "text": "lantern",
            "from": "en",
            "to": "uk",
            "preferred_provider": "deepl"
        }))
        .send()
        .await
        .expect("preferred translate")
        .json()
        .await
        .expect("tr json");
    assert_eq!(tr["outcome"]["provider"], "DeeplByok");

    let explained: Value = client
        .post(format!("{base}/api/v1/explain"))
        .json(&json!({
            "text": "lantern",
            "from": "en",
            "to": "uk",
            "context_sentence": "She raised the lantern against the fog.",
            "mode": "grammar"
        }))
        .send()
        .await
        .expect("explain endpoint")
        .json()
        .await
        .expect("explain json");
    let note = explained["explanation"].as_str().expect("explanation str");
    assert!(note.contains("[Grammar]"));
    assert!(note.contains("lantern"));
    assert!(note.contains("She raised the lantern against the fog."));

    let catalog: Value = client
        .get(format!("{base}/api/v1/catalog"))
        .send()
        .await
        .expect("catalog list")
        .json()
        .await
        .expect("catalog json");
    assert!(!catalog["books"].as_array().expect("books").is_empty());

    let imported_cat: Value = client
        .post(format!("{base}/api/v1/catalog/starlight-harbor/import"))
        .send()
        .await
        .expect("import catalog")
        .json()
        .await
        .expect("imported cat json");
    assert_eq!(imported_cat["title"], "The Starlight Harbor");
}
