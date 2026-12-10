//! Multi-provider translation engine with local SQLite cache, offline dictionary, and adaptive failover.

mod byok_providers;
mod free_providers;
mod google_provider;
mod reverso_provider;
mod translation_orchestrator;
mod validators;

#[cfg(test)]
mod translation_tests;

pub use byok_providers::{ByokBackend, ByokKind};
pub use free_providers::{LingvaDirectBackend, MyMemoryDirectBackend};
pub use google_provider::GoogleDirectBackend;
pub use reverso_provider::ReversoDirectBackend;
pub use translation_orchestrator::{TranslationBackend, TranslationOrchestrator};
pub use validators::{is_valid_translation_response, validate_translation_request};
