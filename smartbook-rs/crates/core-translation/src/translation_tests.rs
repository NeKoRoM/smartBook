//! Unit and mocked HTTP integration tests for `core-translation`.

use std::sync::Arc;

use core_model::{
    CoreError, Direction, TranslationProviderKind, TranslationRequest, TranslationVariant,
};
use core_storage::{OfflineDictEntry, SqliteStore};
use tokio::io::{AsyncReadExt, AsyncWriteExt};
use tokio::net::TcpListener;

use crate::{
    ByokBackend, ByokKind, GoogleDirectBackend, ReversoDirectBackend, TranslationOrchestrator,
};

async fn spawn_mock_server(
    handler: impl Fn(&str) -> (&'static str, String) + Send + Sync + 'static,
) -> String {
    let listener = TcpListener::bind("127.0.0.1:0")
        .await
        .expect("bind mock server");
    let addr = listener.local_addr().expect("local_addr");
    let handler = Arc::new(handler);

    tokio::spawn(async move {
        loop {
            let Ok((mut socket, _)) = listener.accept().await else {
                break;
            };
            let h = Arc::clone(&handler);
            tokio::spawn(async move {
                let mut buf = [0u8; 4096];
                let n = socket.read(&mut buf).await.unwrap_or(0);
                let req_str = String::from_utf8_lossy(&buf[..n]);
                let (status, body) = h(&req_str);
                let resp = format!(
                    "HTTP/1.1 {status}\r\nContent-Type: application/json\r\nContent-Length: {}\r\nConnection: close\r\n\r\n{body}",
                    body.len()
                );
                let _ = socket.write_all(resp.as_bytes()).await;
            });
        }
    });

    format!("http://{addr}")
}

#[tokio::test]
async fn rejects_empty_and_oversized_requests() {
    let store = Arc::new(SqliteStore::open_in_memory().expect("db"));
    let orch = TranslationOrchestrator::new(store, Vec::new());

    let empty = TranslationRequest {
        text: "   ".to_string(),
        direction: Direction::new("en", "uk"),
        context_sentence: None,
        book_id: None,
        is_single_word: true,
    };
    let err = orch.translate(&empty).await.expect_err("empty rejected");
    assert!(matches!(err, CoreError::TranslationRejected(_)));

    let huge = TranslationRequest {
        text: "a".repeat(5001),
        direction: Direction::new("en", "uk"),
        context_sentence: None,
        book_id: None,
        is_single_word: false,
    };
    let err = orch.translate(&huge).await.expect_err("huge rejected");
    assert!(matches!(err, CoreError::TranslationRejected(_)));
}

#[tokio::test]
async fn offline_dictionary_and_cache_short_circuit_network() {
    let store = Arc::new(SqliteStore::open_in_memory().expect("db"));
    let dir = Direction::new("en", "uk");
    store
        .insert_offline_dictionary_entries(&[OfflineDictEntry {
            normalized_word: "beacon".to_string(),
            direction: dir.clone(),
            primary_translation: "маяк".to_string(),
            transcription: Some("ˈbiːkən".to_string()),
            variants: vec![TranslationVariant {
                part_of_speech: Some("noun".to_string()),
                translations: vec!["маяк".to_string()],
                examples: Vec::new(),
            }],
        }])
        .expect("insert offline dict");

    let orch = TranslationOrchestrator::new(store, Vec::new());
    let out = orch
        .translate(&TranslationRequest {
            text: "beacon".to_string(),
            direction: dir,
            context_sentence: None,
            book_id: None,
            is_single_word: true,
        })
        .await
        .expect("offline dict hit");
    assert_eq!(out.primary_translation, "маяк");
    assert_eq!(out.provider, TranslationProviderKind::OfflineDictionary);
}

#[tokio::test]
async fn google_gtx_parses_and_caches_and_fails_over_on_503() {
    let google_ok_url = spawn_mock_server(|_| {
        (
            "200 OK",
            r#"[[["ліхтар","lantern",null,"ˈlæntərn"]],[["noun",["ліхтар","фара"]]]]"#.to_string(),
        )
    })
    .await;

    let store = Arc::new(SqliteStore::open_in_memory().expect("db"));
    let client = reqwest::Client::builder()
        .no_proxy()
        .build()
        .expect("client");
    let orch = TranslationOrchestrator::new(
        Arc::clone(&store),
        vec![Arc::new(GoogleDirectBackend::with_base_url(
            client.clone(),
            google_ok_url,
        ))],
    );

    let req = TranslationRequest {
        text: "lantern".to_string(),
        direction: Direction::new("en", "uk"),
        context_sentence: None,
        book_id: None,
        is_single_word: true,
    };
    let out = orch.translate(&req).await.expect("google ok");
    assert_eq!(out.primary_translation, "ліхтар");
    assert_eq!(out.transcription.as_deref(), Some("ˈlæntərn"));
    assert_eq!(out.variants[0].part_of_speech.as_deref(), Some("noun"));
    assert_eq!(out.provider, TranslationProviderKind::GoogleDirect);

    // Second call hits LocalCache
    let cached = orch.translate(&req).await.expect("cache hit");
    assert_eq!(cached.provider, TranslationProviderKind::LocalCache);
    assert!(cached.from_cache);

    // Failover test: Google returns 503, Reverso returns "Please update", OpenAI BYOK succeeds
    let failing_google = spawn_mock_server(|_| ("503 Service Unavailable", "{}".to_string())).await;
    let bad_reverso = spawn_mock_server(|_| {
        (
            "200 OK",
            r#"{"translation":["Please update the app"]}"#.to_string(),
        )
    })
    .await;
    let good_openai = spawn_mock_server(|_| {
        (
            "200 OK",
            r#"{"choices":[{"message":{"content":"сутінки"}}]}"#.to_string(),
        )
    })
    .await;

    let failover_orch = TranslationOrchestrator::new(
        store,
        vec![
            Arc::new(GoogleDirectBackend::with_base_url(
                client.clone(),
                failing_google,
            )),
            Arc::new(ReversoDirectBackend::with_base_url(
                client.clone(),
                bad_reverso,
            )),
            Arc::new(ByokBackend::with_base_url(
                client,
                ByokKind::OpenAi {
                    model: "gpt-4o-mini".to_string(),
                },
                "test-key",
                good_openai,
            )),
        ],
    );

    let failover_out = failover_orch
        .translate(&TranslationRequest {
            text: "twilight".to_string(),
            direction: Direction::new("en", "uk"),
            context_sentence: Some("At twilight we walked home.".to_string()),
            book_id: None,
            is_single_word: true,
        })
        .await
        .expect("failover to openai");
    assert_eq!(failover_out.primary_translation, "сутінки");
    assert_eq!(failover_out.provider, TranslationProviderKind::OpenAiByok);

    let snapshot = failover_orch.latency_snapshot();
    assert_eq!(snapshot[0].failure_count, 1);
    assert_eq!(snapshot[1].failure_count, 1);
    assert_eq!(snapshot[2].failure_count, 0);

    let pinned = failover_orch
        .translate_with_preferred(
            &TranslationRequest {
                text: "twilight".to_string(),
                direction: Direction::new("en", "uk"),
                context_sentence: None,
                book_id: None,
                is_single_word: true,
            },
            Some(TranslationProviderKind::OpenAiByok),
        )
        .await
        .expect("preferred openai bypasses cache");
    assert_eq!(pinned.provider, TranslationProviderKind::OpenAiByok);
    assert!(!pinned.from_cache);
}
