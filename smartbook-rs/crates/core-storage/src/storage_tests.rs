//! Integration tests for `core-storage` SQLite + FTS5 persistence.

use core_model::{
    BookDocument, BookFormat, Bookmark, Chapter, Direction, EmphasisSpan, MediaAsset, Paragraph,
    TranslationOutcome, TranslationProviderKind, TranslationVariant, WordSpan, WordStatus,
};

use crate::{NewWordCard, OfflineDictEntry, SqliteStore};

fn sample_document() -> BookDocument {
    BookDocument {
        title: "Test Book".to_string(),
        author: "Author".to_string(),
        source_lang: "en".to_string(),
        target_lang: "uk".to_string(),
        format: BookFormat::Txt,
        is_parallel: false,
        cover_bytes: None,
        media: Vec::new(),
        chapters: vec![Chapter {
            path: "ch-1".to_string(),
            title: "Chapter 1".to_string(),
            description: None,
            paragraphs: vec![
                Paragraph {
                    index: 0,
                    original: "The lantern glowed in the silent corridor.".to_string(),
                    translation: Some("Ліхтар світився у тихому коридорі.".to_string()),
                    image_ref: None,
                    is_heading: false,
                    words: vec![WordSpan {
                        start_byte: 4,
                        end_byte: 11,
                        surface: "lantern".to_string(),
                        normalized: "lantern".to_string(),
                    }],
                },
                Paragraph {
                    index: 1,
                    original: "Another quiet sentence.".to_string(),
                    translation: None,
                    image_ref: None,
                    is_heading: false,
                    words: Vec::new(),
                },
            ],
            sub_chapters: Vec::new(),
        }],
    }
}

#[test]
fn import_list_fts_and_bookmark_roundtrip() {
    let store = SqliteStore::open_in_memory().expect("in-memory sqlite");
    let doc = sample_document();
    let meta = store
        .import_book(&doc, "sample.txt", "hash-123", None)
        .expect("import_book");
    assert_eq!(meta.total_chapters, 1);

    // Deduplicates by content_hash
    let second = store
        .import_book(&doc, "sample-copy.txt", "hash-123", None)
        .expect("dedup import");
    assert_eq!(second.id, meta.id);

    let books = store.list_books().expect("list_books");
    assert_eq!(books.len(), 1);

    let toc = store.list_chapter_configs(meta.id).expect("toc");
    assert_eq!(toc.len(), 1);
    assert_eq!(toc[0].path, "ch-1");

    let ch = store
        .get_chapter(meta.id, "ch-1")
        .expect("get_chapter")
        .expect("chapter exists");
    assert_eq!(ch.paragraphs.len(), 2);
    assert_eq!(ch.paragraphs[0].words.len(), 1);

    let hits = store
        .search_book_text(meta.id, "lantern", 10)
        .expect("fts5 search");
    assert_eq!(hits.len(), 1);
    assert_eq!(hits[0].paragraph_index, 0);

    let global_hits = store
        .search_all_books("lantern", 10)
        .expect("global fts5 search");
    assert_eq!(global_hits.len(), 1);
    assert_eq!(global_hits[0].book_id, meta.id);
    assert_eq!(global_hits[0].book_title, "Test Book");

    let sb_json = store.export_book_sb_json(meta.id).expect("export sb json");
    assert!(sb_json.contains("Test Book"));
    assert!(sb_json.contains("The lantern glowed in the silent corridor."));

    // Parallator update + FTS5 update + Top unknown words
    store
        .update_paragraph_translation(meta.id, "ch-1", 1, Some("Інше тихе речення."))
        .expect("update_paragraph_translation");
    let ch_updated = store
        .get_chapter(meta.id, "ch-1")
        .expect("get_chapter")
        .expect("exists");
    assert_eq!(
        ch_updated.paragraphs[1].translation.as_deref(),
        Some("Інше тихе речення.")
    );
    let top_words = store.top_unknown_words(meta.id, 10).expect("top words");
    assert_eq!(top_words.len(), 1);
    assert_eq!(top_words[0].normalized, "lantern");
    assert_eq!(top_words[0].occurrences, 1);

    let bm = Bookmark {
        book_id: meta.id,
        chapter_path: "ch-1".to_string(),
        paragraph_index: 1,
        scroll_offset_px: 42,
        updated_at_epoch_ms: 1000,
    };
    store.save_bookmark(&bm).expect("save_bookmark");
    assert_eq!(store.get_bookmark(meta.id).expect("get_bookmark"), Some(bm));

    let emp_id = store
        .add_emphasis(&EmphasisSpan {
            id: 0,
            book_id: meta.id,
            chapter_path: "ch-1".to_string(),
            paragraph_index: 0,
            start_byte: 4,
            end_byte: 11,
            color_hex: "#FFE082".to_string(),
            note: Some("light".to_string()),
        })
        .expect("add_emphasis");
    assert_eq!(
        store
            .list_emphases(meta.id, "ch-1")
            .expect("list_emphases")
            .len(),
        1
    );
    store.delete_emphasis(emp_id).expect("delete_emphasis");
    assert!(store
        .list_emphases(meta.id, "ch-1")
        .expect("list_emphases")
        .is_empty());

    let stats = store
        .record_reading_progress(meta.id, 30, 50, 3, false)
        .expect("stats");
    assert_eq!(stats.total_seconds, 30);
    assert_eq!(stats.words_read, 50);
    assert_eq!(stats.translation_clicks, 3);

    let all_stats = store.list_all_reading_stats().expect("all stats");
    assert_eq!(all_stats.len(), 1);
    let global = store.get_global_reading_stats().expect("global stats");
    assert_eq!(global.total_books, 1);
    assert_eq!(global.total_seconds, 30);
    assert_eq!(global.total_words_read, 50);
    assert_eq!(global.total_translation_clicks, 3);
}

#[test]
fn vocabulary_offline_dict_and_cache_roundtrip() {
    let store = SqliteStore::open_in_memory().expect("in-memory sqlite");
    store
        .set_word_status("Lantern", "en", WordStatus::Known)
        .expect("set_word_status");
    let statuses = store.list_word_statuses("en").expect("list_word_statuses");
    assert_eq!(statuses.len(), 1);
    assert_eq!(statuses[0].status, WordStatus::Known);

    let card = store
        .save_word_card(&NewWordCard {
            word: "lantern".to_string(),
            normalized: "lantern".to_string(),
            translation: "ліхтар".to_string(),
            transcription: Some("ˈlæntərn".to_string()),
            context_sentence: Some("The lantern glowed.".to_string()),
            source_lang: "en".to_string(),
            target_lang: "uk".to_string(),
            book_id: None,
        })
        .expect("save_word_card");
    assert_eq!(
        store
            .list_word_cards(Some("en"), 10)
            .expect("list_word_cards")
            .len(),
        1
    );
    assert_eq!(
        store
            .list_due_review_cards(Some("en"), 10)
            .expect("due cards")
            .len(),
        1
    );
    let reviewed = store
        .record_card_review(card.id, true)
        .expect("record review");
    assert_eq!(reviewed.review_count, 1);
    assert_eq!(reviewed.correct_count, 1);
    assert!(store
        .list_due_review_cards(Some("en"), 10)
        .expect("due after review")
        .is_empty());

    store.delete_word_card(card.id).expect("delete_word_card");

    let dir = Direction::new("en", "uk");
    store
        .insert_offline_dictionary_entries(&[OfflineDictEntry {
            normalized_word: "lantern".to_string(),
            direction: dir.clone(),
            primary_translation: "ліхтар".to_string(),
            transcription: Some("ˈlæntərn".to_string()),
            variants: vec![TranslationVariant {
                part_of_speech: Some("noun".to_string()),
                translations: vec!["ліхтар".to_string(), "маяк".to_string()],
                examples: Vec::new(),
            }],
        }])
        .expect("insert offline dict");
    assert_eq!(
        store
            .count_offline_dictionary_entries(Some(&dir))
            .expect("count offline"),
        1
    );
    let offline = store
        .lookup_offline_dictionary("lantern", &dir)
        .expect("lookup_offline_dictionary")
        .expect("hit");
    assert_eq!(offline.primary_translation, "ліхтар");

    let outcome = TranslationOutcome {
        source_text: "Hello world".to_string(),
        primary_translation: "Привіт світ".to_string(),
        transcription: None,
        variants: Vec::new(),
        provider: TranslationProviderKind::GoogleDirect,
        from_cache: false,
        latency_ms: 120,
    };
    store
        .put_cached_translation("Hello   world", &dir, &outcome)
        .expect("put_cached_translation");
    let cached = store
        .get_cached_translation("hello world", &dir)
        .expect("get_cached_translation")
        .expect("cache hit");
    assert_eq!(cached.primary_translation, "Привіт світ");
    assert!(cached.from_cache);
}

#[test]
fn book_media_cover_and_updates_roundtrip() {
    let store = SqliteStore::open_in_memory().expect("in-memory sqlite");
    let mut doc = sample_document();
    doc.cover_bytes = Some(b"\x89PNG\r\n\x1a\n".to_vec());
    doc.media = vec![MediaAsset {
        id: "scene.png".to_string(),
        mime_type: Some("image/png".to_string()),
        bytes: b"\x89PNG\r\n\x1a\nSCENE".to_vec(),
    }];

    let meta = store
        .import_book(&doc, "media.fb2", "media-hash-1", None)
        .expect("import with media");
    assert_eq!(
        store.get_book_cover(meta.id).expect("cover"),
        Some(b"\x89PNG\r\n\x1a\n".to_vec())
    );
    let asset = store
        .get_book_media(meta.id, "scene.png")
        .expect("media")
        .expect("asset exists");
    assert_eq!(asset.bytes, b"\x89PNG\r\n\x1a\nSCENE");

    let updated = store
        .update_book_settings(meta.id, "Renamed Book", "de", "en", true)
        .expect("update book settings");
    assert_eq!(updated.title, "Renamed Book");
    assert_eq!(updated.source_lang, "de");
    assert_eq!(updated.target_lang, "en");
    assert!(updated.is_parallel);

    let card = store
        .save_word_card(&NewWordCard {
            word: "harbor".to_string(),
            normalized: "harbor".to_string(),
            translation: "порт".to_string(),
            transcription: None,
            context_sentence: None,
            source_lang: "en".to_string(),
            target_lang: "uk".to_string(),
            book_id: Some(meta.id),
        })
        .expect("save card");
    let edited = store
        .update_word_card(card.id, "гавань", Some("ˈhɑːrbər"), Some("Calm harbor."))
        .expect("update card");
    assert_eq!(edited.translation, "гавань");
    assert_eq!(edited.transcription.as_deref(), Some("ˈhɑːrbər"));
    assert_eq!(edited.context_sentence.as_deref(), Some("Calm harbor."));
}
