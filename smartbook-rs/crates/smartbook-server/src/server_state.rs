//! Shared thread-safe state for `smartbook-server`.

use std::sync::{Arc, RwLock};

use core_app::{DictionaryService, LibraryService, ReaderSession};
use core_model::{CoreResult, Direction, TranslationVariant};
use core_storage::{OfflineDictEntry, SqliteStore};
use core_translation::TranslationOrchestrator;

use crate::server_contract::ProviderFaultConfig;

/// Shared server state holding SQLite store, application services, and fault config.
pub struct ServerState {
    pub store: Arc<SqliteStore>,
    pub library: LibraryService,
    pub reader: ReaderSession,
    pub dictionary: DictionaryService,
    pub fault_config: RwLock<ProviderFaultConfig>,
}

impl ServerState {
    /// Initialize `ServerState` backed by `store` and seeded with starter offline dictionary entries.
    pub fn new(store: Arc<SqliteStore>) -> CoreResult<Self> {
        seed_default_dictionary(&store)?;
        let orchestrator = Arc::new(TranslationOrchestrator::new(Arc::clone(&store), Vec::new()));
        Ok(Self {
            library: LibraryService::new(Arc::clone(&store)),
            reader: ReaderSession::new(Arc::clone(&store)),
            dictionary: DictionaryService::new(Arc::clone(&store), orchestrator),
            store,
            fault_config: RwLock::new(ProviderFaultConfig::default()),
        })
    }

    /// Read a snapshot of the active fault-injection configuration.
    pub fn current_fault_config(&self) -> ProviderFaultConfig {
        self.fault_config
            .read()
            .map(|g| g.clone())
            .unwrap_or_default()
    }

    /// Replace the active fault-injection configuration.
    pub fn set_fault_config(&self, cfg: ProviderFaultConfig) {
        if let Ok(mut guard) = self.fault_config.write() {
            *guard = cfg;
        }
    }
}

fn seed_default_dictionary(store: &SqliteStore) -> CoreResult<()> {
    let en_uk = Direction::new("en", "uk");
    let starter = vec![
        OfflineDictEntry {
            normalized_word: "lantern".to_string(),
            direction: en_uk.clone(),
            primary_translation: "ліхтар".to_string(),
            transcription: Some("ˈlæntərn".to_string()),
            variants: vec![TranslationVariant {
                part_of_speech: Some("noun".to_string()),
                translations: vec!["ліхтар".to_string(), "маяк".to_string()],
                examples: vec!["The lantern glowed in the dark.".to_string()],
            }],
        },
        OfflineDictEntry {
            normalized_word: "lighthouse".to_string(),
            direction: en_uk.clone(),
            primary_translation: "маяк".to_string(),
            transcription: Some("ˈlaɪthaʊs".to_string()),
            variants: vec![TranslationVariant {
                part_of_speech: Some("noun".to_string()),
                translations: vec!["маяк".to_string()],
                examples: vec!["The lighthouse stood on the cliff.".to_string()],
            }],
        },
        OfflineDictEntry {
            normalized_word: "starlight".to_string(),
            direction: en_uk.clone(),
            primary_translation: "зоряне світло".to_string(),
            transcription: Some("ˈstɑːrlaɪt".to_string()),
            variants: vec![TranslationVariant {
                part_of_speech: Some("noun".to_string()),
                translations: vec!["зоряне світло".to_string(), "сяйво зірок".to_string()],
                examples: Vec::new(),
            }],
        },
        OfflineDictEntry {
            normalized_word: "harbor".to_string(),
            direction: en_uk,
            primary_translation: "гавань".to_string(),
            transcription: Some("ˈhɑːrbər".to_string()),
            variants: vec![TranslationVariant {
                part_of_speech: Some("noun".to_string()),
                translations: vec!["гавань".to_string(), "порт".to_string()],
                examples: Vec::new(),
            }],
        },
    ];
    store.insert_offline_dictionary_entries(&starter)?;
    Ok(())
}
