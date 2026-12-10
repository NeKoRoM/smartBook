//! SmartBook CLI for importing, reading, searching, and translating e-books locally.

use std::env;
use std::path::{Path, PathBuf};
use std::process::ExitCode;
use std::sync::Arc;
use std::time::Duration;

use core_app::{DictionaryService, LibraryService, ReaderSession};
use core_model::{Direction, TranslationRequest};
use core_storage::SqliteStore;
use core_translation::{
    GoogleDirectBackend, ReversoDirectBackend, TranslationBackend, TranslationOrchestrator,
};

#[tokio::main]
async fn main() -> ExitCode {
    let args: Vec<String> = env::args().collect();
    if args.len() < 2 {
        print_usage();
        return ExitCode::from(2);
    }

    let db_path = env::var("SMARTBOOK_DB")
        .map(PathBuf::from)
        .unwrap_or_else(|_| PathBuf::from("smartbook.db"));

    let store = match SqliteStore::open(&db_path) {
        Ok(s) => Arc::new(s),
        Err(err) => {
            eprintln!("Database error: {err}");
            return ExitCode::FAILURE;
        }
    };

    let custom_base = env::var("SMARTBOOK_TRANSLATE_BASE_URL").ok();
    let mut client_builder = reqwest::Client::builder().timeout(Duration::from_secs(12));
    if custom_base.is_some() {
        client_builder = client_builder.no_proxy();
    }
    let client = match client_builder.build() {
        Ok(c) => c,
        Err(err) => {
            eprintln!("HTTP client error: {err}");
            return ExitCode::FAILURE;
        }
    };

    let backends: Vec<Arc<dyn TranslationBackend>> = match custom_base.as_deref() {
        Some(base) if !base.trim().is_empty() => vec![
            Arc::new(GoogleDirectBackend::with_base_url(client.clone(), base)),
            Arc::new(ReversoDirectBackend::with_base_url(client, base)),
        ],
        _ => vec![
            Arc::new(GoogleDirectBackend::new(client.clone())),
            Arc::new(ReversoDirectBackend::new(client)),
        ],
    };
    let orchestrator = Arc::new(TranslationOrchestrator::new(Arc::clone(&store), backends));
    let library = LibraryService::new(Arc::clone(&store));
    let reader = ReaderSession::new(Arc::clone(&store));
    let dict = DictionaryService::new(store, orchestrator);

    match args[1].as_str() {
        "import" if args.len() >= 3 => {
            let path = Path::new(&args[2]);
            let src = args.get(3).map(String::as_str).unwrap_or("en");
            let trg = args.get(4).map(String::as_str).unwrap_or("uk");
            match library.import_book_file(path, src, trg) {
                Ok(meta) => {
                    println!(
                        "Imported #{}: {} by {} ({} chapters, {} words)",
                        meta.id, meta.title, meta.author, meta.total_chapters, meta.total_words
                    );
                    ExitCode::SUCCESS
                }
                Err(err) => {
                    eprintln!("Import failed: {err}");
                    ExitCode::FAILURE
                }
            }
        }
        "list" => match library.list_books() {
            Ok(books) => {
                for b in books {
                    println!(
                        "#{} [{}] {} — {} ({}->{}, {} words)",
                        b.id,
                        b.format.as_str(),
                        b.title,
                        b.author,
                        b.source_lang,
                        b.target_lang,
                        b.total_words
                    );
                }
                ExitCode::SUCCESS
            }
            Err(err) => {
                eprintln!("List failed: {err}");
                ExitCode::FAILURE
            }
        },
        "read" if args.len() >= 3 => {
            let Ok(book_id) = args[2].parse::<i64>() else {
                eprintln!("Invalid book_id");
                return ExitCode::from(2);
            };
            let chapter = args.get(3).map(String::as_str);
            match reader.open_chapter(book_id, chapter) {
                Ok(view) => {
                    println!("=== {} ({}) ===", view.chapter_title, view.chapter_path);
                    for p in view.paragraphs.iter().take(20) {
                        println!("[{}] {}", p.index, p.original);
                        if let Some(tr) = &p.translation {
                            println!("    -> {tr}");
                        }
                    }
                    ExitCode::SUCCESS
                }
                Err(err) => {
                    eprintln!("Read failed: {err}");
                    ExitCode::FAILURE
                }
            }
        }
        "translate" if args.len() >= 5 => {
            let req = TranslationRequest {
                text: args[2].clone(),
                direction: Direction::new(&args[3], &args[4]),
                context_sentence: None,
                book_id: None,
                is_single_word: !args[2].contains(char::is_whitespace),
            };
            match dict.translate_and_track(req).await {
                Ok(out) => {
                    println!(
                        "{} -> {} [{}]",
                        out.source_text,
                        out.primary_translation,
                        out.provider.id()
                    );
                    ExitCode::SUCCESS
                }
                Err(err) => {
                    eprintln!("Translate failed: {err}");
                    ExitCode::FAILURE
                }
            }
        }
        "search" if args.len() >= 4 => {
            let Ok(book_id) = args[2].parse::<i64>() else {
                eprintln!("Invalid book_id");
                return ExitCode::from(2);
            };
            match library.search_in_book(book_id, &args[3], 10) {
                Ok(hits) => {
                    for hit in hits {
                        println!(
                            "[{}:{}] {}",
                            hit.chapter_path, hit.paragraph_index, hit.original
                        );
                    }
                    ExitCode::SUCCESS
                }
                Err(err) => {
                    eprintln!("Search failed: {err}");
                    ExitCode::FAILURE
                }
            }
        }
        "import-dict" if args.len() >= 5 => {
            let path = Path::new(&args[2]);
            let bytes = match std::fs::read(path) {
                Ok(b) => b,
                Err(err) => {
                    eprintln!("Failed to read dictionary file: {err}");
                    return ExitCode::FAILURE;
                }
            };
            let filename = path
                .file_name()
                .and_then(|n| n.to_str())
                .unwrap_or("dict.tsv");
            match dict.import_offline_dictionary_bytes(filename, &bytes, &args[3], &args[4]) {
                Ok(count) => {
                    println!(
                        "Imported {count} offline dictionary entries ({}->{})",
                        args[3], args[4]
                    );
                    ExitCode::SUCCESS
                }
                Err(err) => {
                    eprintln!("Dictionary import failed: {err}");
                    ExitCode::FAILURE
                }
            }
        }
        "stats" => match library.get_global_reading_stats() {
            Ok(s) => {
                println!(
                    "Books: {} (finished: {}), Time: {}s, Words: {}, Clicks: {}, Cards: {} (due: {})",
                    s.total_books,
                    s.finished_books,
                    s.total_seconds,
                    s.total_words_read,
                    s.total_translation_clicks,
                    s.total_word_cards,
                    s.due_review_cards
                );
                ExitCode::SUCCESS
            }
            Err(err) => {
                eprintln!("Stats failed: {err}");
                ExitCode::FAILURE
            }
        },
        _ => {
            print_usage();
            ExitCode::from(2)
        }
    }
}

fn print_usage() {
    eprintln!(
        "Usage: smartbook-cli <command>\n\
         Commands:\n\
         \timport <file> [src_lang] [trg_lang]\n\
         \timport-dict <file> <from> <to>\n\
         \tlist\n\
         \tread <book_id> [chapter_path]\n\
         \ttranslate <text> <from> <to>\n\
         \tsearch <book_id> <query>\n\
         \tstats"
    );
}
