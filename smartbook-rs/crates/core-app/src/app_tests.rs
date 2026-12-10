//! End-to-end integration tests for `core-app` services.

use std::sync::Arc;

use core_model::{Direction, TranslationRequest, WordStatus};
use core_storage::SqliteStore;
use core_translation::{GoogleDirectBackend, TranslationOrchestrator};
use tokio::io::{AsyncReadExt, AsyncWriteExt};
use tokio::net::TcpListener;

use crate::{
    build_tts_queue, CardExportFormat, DictionaryService, LibraryService, NewHighlightRequest,
    ReaderSession, SaveProgressRequest,
};

async fn spawn_mock_google() -> String {
    let listener = TcpListener::bind("127.0.0.1:0").await.expect("bind");
    let addr = listener.local_addr().expect("addr");
    tokio::spawn(async move {
        while let Ok((mut socket, _)) = listener.accept().await {
            tokio::spawn(async move {
                let mut buf = [0u8; 2048];
                let _ = socket.read(&mut buf).await;
                let body = r#"[[["маяк","lighthouse",null,"ˈlaɪthaʊs"]],[["noun",["маяк"]]]]"#;
                let resp = format!(
                    "HTTP/1.1 200 OK\r\nContent-Type: application/json\r\nContent-Length: {}\r\nConnection: close\r\n\r\n{body}",
                    body.len()
                );
                let _ = socket.write_all(resp.as_bytes()).await;
            });
        }
    });
    format!("http://{addr}")
}

#[tokio::test]
async fn full_reader_and_dictionary_workflow() {
    let store = Arc::new(SqliteStore::open_in_memory().expect("db"));
    let mock_url = spawn_mock_google().await;
    let client = reqwest::Client::builder()
        .no_proxy()
        .build()
        .expect("client");
    let orchestrator = Arc::new(TranslationOrchestrator::new(
        Arc::clone(&store),
        vec![Arc::new(GoogleDirectBackend::with_base_url(
            client, mock_url,
        ))],
    ));

    let library = LibraryService::new(Arc::clone(&store));
    let reader = ReaderSession::new(Arc::clone(&store));
    let dict = DictionaryService::new(Arc::clone(&store), orchestrator);

    let sb_json = r#"{
      "name": "Lighthouse Tale",
      "author": "A. Writer",
      "direction": "en-uk",
      "chapters": [{
        "chapterName": "Chapter One",
        "paragraphs": [
          {"en": "The lighthouse stood on the cliff.", "ru": "Маяк стояв на скелі."},
          {"en": "Waves crashed below.", "ru": "Хвилі розбивалися внизу."}
        ]
      }]
    }"#
    .as_bytes();

    let meta = library
        .import_book_bytes("tale.sb", sb_json, "en", "uk")
        .expect("import sb");
    assert_eq!(meta.title, "Lighthouse Tale");
    assert!(meta.is_parallel);

    let view = reader.open_chapter(meta.id, None).expect("open chapter");
    assert_eq!(view.paragraphs.len(), 2);
    assert_eq!(view.paragraphs[0].words[1].span.normalized, "lighthouse");
    assert_eq!(view.paragraphs[0].words[1].status, WordStatus::New);

    let tts = build_tts_queue(&view, 0);
    assert_eq!(tts.len(), 2);
    assert_eq!(tts[0].language, "en");

    let outcome = dict
        .translate_and_track(TranslationRequest {
            text: "lighthouse".to_string(),
            direction: Direction::new("en", "uk"),
            context_sentence: Some("The lighthouse stood on the cliff.".to_string()),
            book_id: Some(meta.id),
            is_single_word: true,
        })
        .await
        .expect("translate");
    assert_eq!(outcome.primary_translation, "маяк");

    let card = dict
        .save_card_from_outcome(
            &outcome,
            "en",
            "uk",
            Some("The lighthouse stood on the cliff.".to_string()),
            Some(meta.id),
        )
        .expect("save card");
    assert_eq!(card.word, "lighthouse");
    assert_eq!(dict.list_cards(Some("en"), 10).expect("cards").len(), 1);

    // Mark as Known and verify reader re-annotates the word
    dict.mark_word_status("lighthouse", "en", WordStatus::Known)
        .expect("mark known");
    let refreshed = reader.open_chapter(meta.id, None).expect("reopen");
    assert_eq!(refreshed.paragraphs[0].words[1].status, WordStatus::Known);

    let stats = reader
        .save_progress(SaveProgressRequest {
            book_id: meta.id,
            chapter_path: view.chapter_path.clone(),
            paragraph_index: 1,
            scroll_offset_px: 120,
            delta_seconds: 45,
            words_read: 10,
            finished: false,
        })
        .expect("save progress");
    assert_eq!(stats.translation_clicks, 1);
    assert_eq!(stats.total_seconds, 45);
    assert_eq!(stats.words_read, 10);

    // Update card, export CSV/Anki/TXT, list word statuses, and list all highlights
    let updated_card = dict
        .update_card(card.id, "маяк на скелі", Some("ˈlaɪthaʊs"), None)
        .expect("update card");
    assert_eq!(updated_card.translation, "маяк на скелі");

    let csv = dict
        .export_cards(Some("en"), CardExportFormat::Csv)
        .expect("export csv");
    assert!(csv.contains("lighthouse,маяк на скелі"));

    let anki = dict
        .export_cards(Some("en"), CardExportFormat::AnkiTsv)
        .expect("export anki");
    assert!(anki.contains("lighthouse\tмаяк на скелі [ˈlaɪthaʊs]"));

    let txt = dict
        .export_cards(Some("en"), CardExportFormat::Txt)
        .expect("export txt");
    assert!(txt.contains("lighthouse [ˈlaɪthaʊs] — маяк на скелі"));

    let statuses = dict.list_word_statuses("en").expect("word statuses");
    assert_eq!(statuses.len(), 1);
    assert_eq!(statuses[0].status, WordStatus::Known);

    let emp_id = reader
        .add_highlight(NewHighlightRequest {
            book_id: meta.id,
            chapter_path: view.chapter_path.clone(),
            paragraph_index: 0,
            start_byte: 0,
            end_byte: 10,
            color_hex: "#FFE082".to_string(),
            note: Some("note".to_string()),
        })
        .expect("add highlight");
    let all_highlights = reader
        .list_all_highlights(meta.id)
        .expect("list all highlights");
    assert_eq!(all_highlights.len(), 1);
    assert_eq!(all_highlights[0].id, emp_id);
}
