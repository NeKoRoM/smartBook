//! Translation direction, provider, and result domain models.

use serde::{Deserialize, Serialize};

/// Language translation pair (ISO-639-1 codes, e.g., `en` -> `uk`).
#[derive(Debug, Clone, PartialEq, Eq, Hash, Serialize, Deserialize)]
pub struct Direction {
    pub from: String,
    pub to: String,
}

impl Direction {
    /// Construct a normalized lowercase language direction pair.
    pub fn new(from: impl Into<String>, to: impl Into<String>) -> Self {
        Self {
            from: from.into().trim().to_ascii_lowercase(),
            to: to.into().trim().to_ascii_lowercase(),
        }
    }

    /// Canonical `from-to` key used in caches and databases.
    pub fn key(&self) -> String {
        format!("{}-{}", self.from, self.to)
    }
}

/// Supported translation backends and local engines.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash, Serialize, Deserialize)]
pub enum TranslationProviderKind {
    LocalCache,
    OfflineDictionary,
    GoogleDirect,
    LingvaDirect,
    MyMemoryDirect,
    ReversoDirect,
    DeeplByok,
    OpenAiByok,
    ClaudeByok,
    OpenRouterByok,
}

impl TranslationProviderKind {
    /// Stable string identifier persisted in SQLite.
    pub fn id(self) -> &'static str {
        match self {
            Self::LocalCache => "local_cache",
            Self::OfflineDictionary => "offline_dict",
            Self::GoogleDirect => "google_direct",
            Self::LingvaDirect => "lingva_direct",
            Self::MyMemoryDirect => "mymemory_direct",
            Self::ReversoDirect => "reverso_direct",
            Self::DeeplByok => "deepl_byok",
            Self::OpenAiByok => "openai_byok",
            Self::ClaudeByok => "claude_byok",
            Self::OpenRouterByok => "openrouter_byok",
        }
    }
}

/// Input parameters for translating a word or text fragment.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct TranslationRequest {
    pub text: String,
    pub direction: Direction,
    pub context_sentence: Option<String>,
    pub book_id: Option<i64>,
    pub is_single_word: bool,
}

/// Dictionary/translation entry returned to the reader UI.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct TranslationVariant {
    pub part_of_speech: Option<String>,
    pub translations: Vec<String>,
    pub examples: Vec<String>,
}

/// Successful translation result with provenance metadata.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct TranslationOutcome {
    pub source_text: String,
    pub primary_translation: String,
    pub transcription: Option<String>,
    pub variants: Vec<TranslationVariant>,
    pub provider: TranslationProviderKind,
    pub from_cache: bool,
    pub latency_ms: u64,
}

/// Measured provider latency for adaptive ordering.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize)]
pub struct ProviderLatency {
    pub provider: TranslationProviderKind,
    pub avg_ms: u64,
    pub failure_count: u32,
}

/// Contextual linguistic/AI analysis mode matching SmartBook's translation sheet chips.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize)]
#[serde(rename_all = "snake_case")]
pub enum ExplainMode {
    #[default]
    Explanation,
    Definitions,
    Examples,
    Synonyms,
    Grammar,
    InitialForm,
    Etymology,
    Transcription,
}

impl ExplainMode {
    /// Human-readable label for UI display and offline fallback headers.
    pub fn label(self) -> &'static str {
        match self {
            Self::Explanation => "Explanation",
            Self::Definitions => "Definitions",
            Self::Examples => "Examples",
            Self::Synonyms => "Synonyms",
            Self::Grammar => "Grammar",
            Self::InitialForm => "Initial form",
            Self::Etymology => "Etymology",
            Self::Transcription => "Transcription",
        }
    }

    /// Instruction sent to AI BYOK backends for this analysis mode.
    pub fn prompt_instruction(self, target_lang: &str) -> String {
        match self {
            Self::Explanation => format!(
                "Explain briefly in {target_lang} the meaning and nuance in this context"
            ),
            Self::Definitions => format!("Provide concise dictionary definitions in {target_lang}"),
            Self::Examples => {
                format!("Provide 2-3 short example sentences with {target_lang} translations")
            }
            Self::Synonyms => format!("List common synonyms and near-synonyms with {target_lang} notes"),
            Self::Grammar => format!(
                "Explain grammatical role, part of speech, and inflection in {target_lang}"
            ),
            Self::InitialForm => format!(
                "Show the base dictionary lemma / initial form and explain inflections in {target_lang}"
            ),
            Self::Etymology => format!("Briefly explain the word origin and etymology in {target_lang}"),
            Self::Transcription => {
                "Provide IPA transcription and phonetic pronunciation guide".to_string()
            }
        }
    }
}
