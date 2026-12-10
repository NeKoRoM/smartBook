//! Direct Reverso Context translation client with contextual examples.

use std::future::Future;
use std::pin::Pin;
use std::time::Instant;

use core_model::{
    CoreError, CoreResult, TranslationOutcome, TranslationProviderKind, TranslationRequest,
    TranslationVariant,
};
use serde_json::{json, Value};

use crate::translation_orchestrator::TranslationBackend;
use crate::validators::is_valid_translation_response;

/// Direct client for Reverso Context `/api/v1/translation`.
pub struct ReversoDirectBackend {
    client: reqwest::Client,
    base_url: String,
}

impl ReversoDirectBackend {
    /// Create a provider targeting the public Reverso API.
    pub fn new(client: reqwest::Client) -> Self {
        Self::with_base_url(client, "https://api.reverso.net")
    }

    /// Create a provider with a custom base URL (useful for local mock HTTP tests).
    pub fn with_base_url(client: reqwest::Client, base_url: impl Into<String>) -> Self {
        Self {
            client,
            base_url: base_url.into().trim_end_matches('/').to_string(),
        }
    }
}

impl TranslationBackend for ReversoDirectBackend {
    fn kind(&self) -> TranslationProviderKind {
        TranslationProviderKind::ReversoDirect
    }

    fn translate<'a>(
        &'a self,
        req: &'a TranslationRequest,
    ) -> Pin<Box<dyn Future<Output = CoreResult<TranslationOutcome>> + Send + 'a>> {
        Box::pin(async move {
            let started = Instant::now();
            let url = format!("{}/translate/v1/translation", self.base_url);
            let payload = json!({
                "format": "text",
                "from": reverso_lang_code(&req.direction.from),
                "to": reverso_lang_code(&req.direction.to),
                "input": req.text.trim(),
                "options": {
                    "sentenceSplitter": true,
                    "origin": "translation.web",
                    "contextResults": req.is_single_word,
                    "languageDetection": false
                }
            });

            let resp = self
                .client
                .post(&url)
                .header("User-Agent", "Mozilla/5.0")
                .json(&payload)
                .send()
                .await
                .map_err(|err| {
                    CoreError::TranslationUnavailable(format!("reverso request: {err}"))
                })?;

            if !resp.status().is_success() {
                return Err(CoreError::TranslationUnavailable(format!(
                    "reverso HTTP {}",
                    resp.status()
                )));
            }

            let json: Value = resp
                .json()
                .await
                .map_err(|err| CoreError::TranslationUnavailable(format!("reverso json: {err}")))?;

            parse_reverso_json(&req.text, &json, started.elapsed().as_millis() as u64)
        })
    }
}

fn reverso_lang_code(iso: &str) -> String {
    match iso.trim().to_ascii_lowercase().as_str() {
        "en" => "eng".to_string(),
        "uk" => "ukr".to_string(),
        "de" => "ger".to_string(),
        "fr" => "fra".to_string(),
        "es" => "spa".to_string(),
        "it" => "ita".to_string(),
        "pl" => "pol".to_string(),
        "pt" => "por".to_string(),
        "ru" => "rus".to_string(),
        other => other.to_string(),
    }
}

fn parse_reverso_json(
    source_text: &str,
    json: &Value,
    latency_ms: u64,
) -> CoreResult<TranslationOutcome> {
    let translations = json
        .get("translation")
        .and_then(Value::as_array)
        .ok_or_else(|| {
            CoreError::TranslationUnavailable("reverso missing translation array".to_string())
        })?;

    let primary = translations
        .iter()
        .filter_map(Value::as_str)
        .collect::<Vec<_>>()
        .join(" ")
        .trim()
        .to_string();

    if !is_valid_translation_response(&primary) {
        return Err(CoreError::TranslationUnavailable(
            "reverso returned empty or invalid translation".to_string(),
        ));
    }

    let mut variants = Vec::new();
    if let Some(results) = json
        .get("contextResults")
        .and_then(|c| c.get("results"))
        .and_then(Value::as_array)
    {
        let mut terms = Vec::new();
        let mut examples = Vec::new();
        for item in results.iter().take(5) {
            if let Some(t) = item.get("translation").and_then(Value::as_str) {
                terms.push(t.to_string());
            }
            if let (Some(src), Some(trg)) = (
                item.get("sourceExamples")
                    .and_then(Value::as_array)
                    .and_then(|a| a.first())
                    .and_then(Value::as_str),
                item.get("targetExamples")
                    .and_then(Value::as_array)
                    .and_then(|a| a.first())
                    .and_then(Value::as_str),
            ) {
                examples.push(format!("{src} -> {trg}"));
            }
        }
        if !terms.is_empty() {
            variants.push(TranslationVariant {
                part_of_speech: None,
                translations: terms,
                examples,
            });
        }
    }

    Ok(TranslationOutcome {
        source_text: source_text.to_string(),
        primary_translation: primary,
        transcription: None,
        variants,
        provider: TranslationProviderKind::ReversoDirect,
        from_cache: false,
        latency_ms,
    })
}
