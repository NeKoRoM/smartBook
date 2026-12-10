//! Adaptive multi-provider translation orchestrator.

use std::collections::HashMap;
use std::future::Future;
use std::pin::Pin;
use std::sync::{Arc, RwLock};

use core_model::{
    CoreError, CoreResult, Direction, ExplainMode, ProviderLatency, TranslationOutcome,
    TranslationProviderKind, TranslationRequest,
};
use core_storage::SqliteStore;

use crate::validators::validate_translation_request;

/// Async translation provider interface.
pub trait TranslationBackend: Send + Sync {
    /// Provider kind identifier.
    fn kind(&self) -> TranslationProviderKind;

    /// Translate the validated request.
    fn translate<'a>(
        &'a self,
        req: &'a TranslationRequest,
    ) -> Pin<Box<dyn Future<Output = CoreResult<TranslationOutcome>> + Send + 'a>>;
}

#[derive(Debug, Clone, Copy, Default)]
struct ProviderHealth {
    avg_ms: u64,
    failure_count: u32,
}

/// Orchestrates local SQLite cache, offline dictionary, and ordered HTTP backends with failover.
pub struct TranslationOrchestrator {
    store: Arc<SqliteStore>,
    backends: Vec<Arc<dyn TranslationBackend>>,
    health: RwLock<HashMap<TranslationProviderKind, ProviderHealth>>,
}

impl TranslationOrchestrator {
    /// Create an orchestrator backed by `store` and the supplied ordered `backends`.
    pub fn new(store: Arc<SqliteStore>, backends: Vec<Arc<dyn TranslationBackend>>) -> Self {
        Self {
            store,
            backends,
            health: RwLock::new(HashMap::new()),
        }
    }

    /// Translate `req` using local cache -> offline dictionary -> adaptive online failover.
    pub async fn translate(&self, req: &TranslationRequest) -> CoreResult<TranslationOutcome> {
        self.translate_with_preferred(req, None).await
    }

    /// Translate `req`, optionally prioritizing a user-selected `preferred` provider (bypassing cache).
    pub async fn translate_with_preferred(
        &self,
        req: &TranslationRequest,
        preferred: Option<TranslationProviderKind>,
    ) -> CoreResult<TranslationOutcome> {
        validate_translation_request(req)?;

        if preferred.is_none() {
            if let Some(cached) = self
                .store
                .get_cached_translation(&req.text, &req.direction)?
            {
                return Ok(cached);
            }

            if req.is_single_word {
                if let Some(offline) = self
                    .store
                    .lookup_offline_dictionary(&req.text, &req.direction)?
                {
                    return Ok(offline);
                }
            }
        } else if preferred == Some(TranslationProviderKind::OfflineDictionary)
            && req.is_single_word
        {
            if let Some(offline) = self
                .store
                .lookup_offline_dictionary(&req.text, &req.direction)?
            {
                return Ok(offline);
            }
        }

        let mut ordered = self.ordered_backends();
        if let Some(pref) = preferred {
            let is_byok = matches!(
                pref,
                TranslationProviderKind::DeeplByok
                    | TranslationProviderKind::OpenAiByok
                    | TranslationProviderKind::ClaudeByok
                    | TranslationProviderKind::OpenRouterByok
            );
            if is_byok && !ordered.iter().any(|b| b.kind() == pref) {
                return Err(CoreError::TranslationUnavailable(format!(
                    "{} API key is not configured in Settings",
                    pref.id()
                )));
            }
            ordered.sort_by_key(|b| if b.kind() == pref { 0 } else { 1 });
        }
        let mut last_err: Option<CoreError> = None;

        for backend in ordered {
            match backend.translate(req).await {
                Ok(outcome) => {
                    self.record_success(backend.kind(), outcome.latency_ms);
                    let _ = self
                        .store
                        .put_cached_translation(&req.text, &req.direction, &outcome);
                    return Ok(outcome);
                }
                Err(err) => {
                    self.record_failure(backend.kind());
                    last_err = Some(err);
                }
            }
        }

        if let Some(offline) = offline_glossary_fallback(&self.store, req)? {
            return Ok(offline);
        }

        Err(last_err.unwrap_or_else(|| {
            CoreError::TranslationUnavailable("no translation providers configured".to_string())
        }))
    }

    /// Explain a word or phrase in context using AI BYOK or structured dictionary/linguistic fallback.
    pub async fn explain_in_context(
        &self,
        text: &str,
        context_sentence: Option<&str>,
        direction: &Direction,
        mode: ExplainMode,
    ) -> CoreResult<String> {
        let instruction = mode.prompt_instruction(&direction.to);
        let context_prompt = match context_sentence.filter(|s| !s.trim().is_empty()) {
            Some(ctx) => format!("{instruction}. Context: \"{}\"", ctx.trim()),
            None => instruction,
        };
        let ai_req = TranslationRequest {
            text: text.trim().to_string(),
            direction: direction.clone(),
            context_sentence: Some(context_prompt),
            book_id: None,
            is_single_word: false,
        };
        validate_translation_request(&ai_req)?;

        for backend in self.ordered_backends() {
            if matches!(
                backend.kind(),
                TranslationProviderKind::OpenAiByok
                    | TranslationProviderKind::ClaudeByok
                    | TranslationProviderKind::OpenRouterByok
            ) {
                if let Ok(out) = backend.translate(&ai_req).await {
                    return Ok(out.primary_translation);
                }
            }
        }

        let fallback_req = TranslationRequest {
            text: text.trim().to_string(),
            direction: direction.clone(),
            context_sentence: context_sentence.map(str::to_string),
            book_id: None,
            is_single_word: !text.trim().contains(char::is_whitespace),
        };
        let outcome = self.translate(&fallback_req).await?;
        Ok(format_offline_explanation(&outcome, context_sentence, mode))
    }

    /// Return current latency and failure counters for all configured online providers.
    pub fn latency_snapshot(&self) -> Vec<ProviderLatency> {
        let guard = self.health.read().ok();
        self.backends
            .iter()
            .map(|b| {
                let stats = guard
                    .as_ref()
                    .and_then(|map| map.get(&b.kind()).copied())
                    .unwrap_or_default();
                ProviderLatency {
                    provider: b.kind(),
                    avg_ms: stats.avg_ms,
                    failure_count: stats.failure_count,
                }
            })
            .collect()
    }

    fn ordered_backends(&self) -> Vec<Arc<dyn TranslationBackend>> {
        let snapshot = self
            .health
            .read()
            .ok()
            .map(|g| g.clone())
            .unwrap_or_default();
        let mut indexed: Vec<(usize, Arc<dyn TranslationBackend>)> =
            self.backends.iter().cloned().enumerate().collect();
        indexed.sort_by_key(|(idx, backend)| {
            let stats = snapshot.get(&backend.kind()).copied().unwrap_or_default();
            (stats.failure_count, stats.avg_ms, *idx)
        });
        indexed.into_iter().map(|(_, b)| b).collect()
    }

    fn record_success(&self, kind: TranslationProviderKind, latency_ms: u64) {
        if let Ok(mut guard) = self.health.write() {
            let entry = guard.entry(kind).or_default();
            entry.failure_count = 0;
            entry.avg_ms = if entry.avg_ms == 0 {
                latency_ms
            } else {
                (entry.avg_ms * 3 + latency_ms) / 4
            };
        }
    }

    fn record_failure(&self, kind: TranslationProviderKind) {
        if let Ok(mut guard) = self.health.write() {
            let entry = guard.entry(kind).or_default();
            entry.failure_count = entry.failure_count.saturating_add(1);
        }
    }
}

/// Build a word-by-word offline dictionary gloss when all online providers fail.
fn offline_glossary_fallback(
    store: &SqliteStore,
    req: &TranslationRequest,
) -> CoreResult<Option<TranslationOutcome>> {
    if let Some(exact) = store.lookup_offline_dictionary(&req.text, &req.direction)? {
        return Ok(Some(exact));
    }
    let tokens: Vec<&str> = req
        .text
        .split(|c: char| !c.is_alphabetic() && c != '\'' && c != '’' && c != '-')
        .map(str::trim)
        .filter(|w| w.len() >= 2)
        .take(12)
        .collect();
    if tokens.is_empty() {
        return Ok(None);
    }
    let mut glosses = Vec::new();
    for token in tokens {
        if let Some(hit) = store.lookup_offline_dictionary(token, &req.direction)? {
            glosses.push(format!("{token}: {}", hit.primary_translation));
        }
    }
    if glosses.is_empty() {
        return Ok(None);
    }
    Ok(Some(TranslationOutcome {
        source_text: req.text.trim().to_string(),
        primary_translation: glosses.join(" • "),
        transcription: None,
        variants: Vec::new(),
        provider: TranslationProviderKind::OfflineDictionary,
        from_cache: false,
        latency_ms: 0,
    }))
}

/// Format a deterministic offline/dictionary explanation tailored to `ExplainMode`.
fn format_offline_explanation(
    outcome: &TranslationOutcome,
    context_sentence: Option<&str>,
    mode: ExplainMode,
) -> String {
    let mut lines = vec![format!(
        "[{}] \"{}\" → {}",
        mode.label(),
        outcome.source_text,
        outcome.primary_translation
    )];
    match mode {
        ExplainMode::Transcription => {
            if let Some(ipa) = &outcome.transcription {
                lines.push(format!("IPA: [{ipa}]"));
            } else {
                lines.push(
                    "IPA transcription unavailable offline (configure OpenAI/Claude/Google)."
                        .to_string(),
                );
            }
        }
        ExplainMode::Grammar | ExplainMode::InitialForm => {
            let normalized = outcome.source_text.trim().to_ascii_lowercase();
            if !normalized.is_empty() {
                lines.push(format!("Normalized form: {normalized}"));
            }
            for v in outcome.variants.iter().take(3) {
                if let Some(pos) = &v.part_of_speech {
                    lines.push(format!("Part of speech: {pos}"));
                }
            }
        }
        ExplainMode::Synonyms | ExplainMode::Definitions => {
            for v in outcome.variants.iter().take(4) {
                let pos = v.part_of_speech.as_deref().unwrap_or("meaning");
                lines.push(format!("{pos}: {}", v.translations.join(", ")));
            }
        }
        ExplainMode::Examples | ExplainMode::Explanation | ExplainMode::Etymology => {
            if let Some(ctx) = context_sentence.filter(|s| !s.trim().is_empty()) {
                lines.push(format!("Context: \"{}\"", ctx.trim()));
            }
            if let Some(ipa) = &outcome.transcription {
                lines.push(format!("Pronunciation: [{ipa}]"));
            }
            for v in outcome.variants.iter().take(3) {
                let pos = v.part_of_speech.as_deref().unwrap_or("meaning");
                lines.push(format!("{pos}: {}", v.translations.join(", ")));
            }
        }
    }
    lines.join("\n")
}
