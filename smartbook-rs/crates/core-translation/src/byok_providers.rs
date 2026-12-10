//! Bring-Your-Own-Key (BYOK) translation backends: DeepL, OpenAI, Claude, and OpenRouter.

use std::future::Future;
use std::pin::Pin;
use std::time::Instant;

use core_model::{
    CoreError, CoreResult, TranslationOutcome, TranslationProviderKind, TranslationRequest,
};
use serde_json::{json, Value};

use crate::translation_orchestrator::TranslationBackend;
use crate::validators::is_valid_translation_response;

/// Supported BYOK provider configurations.
#[derive(Debug, Clone, PartialEq, Eq)]
pub enum ByokKind {
    DeepL,
    OpenAi { model: String },
    Claude { model: String },
    OpenRouter { model: String },
}

/// Configurable BYOK HTTP backend.
pub struct ByokBackend {
    client: reqwest::Client,
    kind: ByokKind,
    api_key: String,
    base_url: String,
}

impl ByokBackend {
    /// Create a BYOK backend using the provider's official default API base URL.
    pub fn new(client: reqwest::Client, kind: ByokKind, api_key: impl Into<String>) -> Self {
        let default_base = match &kind {
            ByokKind::DeepL => "https://api-free.deepl.com",
            ByokKind::OpenAi { .. } => "https://api.openai.com",
            ByokKind::Claude { .. } => "https://api.anthropic.com",
            ByokKind::OpenRouter { .. } => "https://openrouter.ai/api",
        };
        Self::with_base_url(client, kind, api_key, default_base)
    }

    /// Create a BYOK backend with a custom base URL (useful for local mock HTTP tests).
    pub fn with_base_url(
        client: reqwest::Client,
        kind: ByokKind,
        api_key: impl Into<String>,
        base_url: impl Into<String>,
    ) -> Self {
        Self {
            client,
            kind,
            api_key: api_key.into(),
            base_url: base_url.into().trim_end_matches('/').to_string(),
        }
    }
}

impl TranslationBackend for ByokBackend {
    fn kind(&self) -> TranslationProviderKind {
        match &self.kind {
            ByokKind::DeepL => TranslationProviderKind::DeeplByok,
            ByokKind::OpenAi { .. } => TranslationProviderKind::OpenAiByok,
            ByokKind::Claude { .. } => TranslationProviderKind::ClaudeByok,
            ByokKind::OpenRouter { .. } => TranslationProviderKind::OpenRouterByok,
        }
    }

    fn translate<'a>(
        &'a self,
        req: &'a TranslationRequest,
    ) -> Pin<Box<dyn Future<Output = CoreResult<TranslationOutcome>> + Send + 'a>> {
        Box::pin(async move {
            if self.api_key.trim().is_empty() {
                return Err(CoreError::TranslationUnavailable(
                    "BYOK API key is missing".to_string(),
                ));
            }
            let started = Instant::now();
            let translated = match &self.kind {
                ByokKind::DeepL => self.call_deepl(req).await?,
                ByokKind::OpenAi { model } => self.call_openai_compat(req, model).await?,
                ByokKind::OpenRouter { model } => self.call_openai_compat(req, model).await?,
                ByokKind::Claude { model } => self.call_claude(req, model).await?,
            };

            if !is_valid_translation_response(&translated) {
                return Err(CoreError::TranslationUnavailable(
                    "BYOK provider returned empty or invalid translation".to_string(),
                ));
            }

            Ok(TranslationOutcome {
                source_text: req.text.clone(),
                primary_translation: translated.trim().to_string(),
                transcription: None,
                variants: Vec::new(),
                provider: self.kind(),
                from_cache: false,
                latency_ms: started.elapsed().as_millis() as u64,
            })
        })
    }
}

impl ByokBackend {
    async fn call_deepl(&self, req: &TranslationRequest) -> CoreResult<String> {
        let url = format!("{}/v2/translate", self.base_url);
        let payload = json!({
            "text": [req.text.trim()],
            "source_lang": req.direction.from.to_ascii_uppercase(),
            "target_lang": req.direction.to.to_ascii_uppercase(),
        });
        let resp = self
            .client
            .post(&url)
            .header("Authorization", format!("DeepL-Auth-Key {}", self.api_key))
            .json(&payload)
            .send()
            .await
            .map_err(|err| CoreError::TranslationUnavailable(format!("deepl request: {err}")))?;

        if !resp.status().is_success() {
            return Err(CoreError::TranslationUnavailable(format!(
                "deepl HTTP {}",
                resp.status()
            )));
        }
        let body: Value = resp
            .json()
            .await
            .map_err(|err| CoreError::TranslationUnavailable(format!("deepl json: {err}")))?;
        body.get("translations")
            .and_then(Value::as_array)
            .and_then(|arr| arr.first())
            .and_then(|t| t.get("text"))
            .and_then(Value::as_str)
            .map(str::to_string)
            .ok_or_else(|| {
                CoreError::TranslationUnavailable("deepl response missing translation".to_string())
            })
    }

    async fn call_openai_compat(
        &self,
        req: &TranslationRequest,
        model: &str,
    ) -> CoreResult<String> {
        let url = format!("{}/v1/chat/completions", self.base_url);
        let prompt = build_context_prompt(req);
        let payload = json!({
            "model": model,
            "temperature": 0.1,
            "messages": [
                {"role": "system", "content": "You are a precise literary translator. Reply with only the translation."},
                {"role": "user", "content": prompt}
            ]
        });
        let resp = self
            .client
            .post(&url)
            .bearer_auth(&self.api_key)
            .json(&payload)
            .send()
            .await
            .map_err(|err| CoreError::TranslationUnavailable(format!("openai request: {err}")))?;

        if !resp.status().is_success() {
            return Err(CoreError::TranslationUnavailable(format!(
                "openai HTTP {}",
                resp.status()
            )));
        }
        let body: Value = resp
            .json()
            .await
            .map_err(|err| CoreError::TranslationUnavailable(format!("openai json: {err}")))?;
        body.get("choices")
            .and_then(Value::as_array)
            .and_then(|arr| arr.first())
            .and_then(|c| c.get("message"))
            .and_then(|m| m.get("content"))
            .and_then(Value::as_str)
            .map(str::to_string)
            .ok_or_else(|| {
                CoreError::TranslationUnavailable("openai response missing content".to_string())
            })
    }

    async fn call_claude(&self, req: &TranslationRequest, model: &str) -> CoreResult<String> {
        let url = format!("{}/v1/messages", self.base_url);
        let prompt = build_context_prompt(req);
        let payload = json!({
            "model": model,
            "max_tokens": 512,
            "system": "You are a precise literary translator. Reply with only the translation.",
            "messages": [
                {"role": "user", "content": prompt}
            ]
        });
        let resp = self
            .client
            .post(&url)
            .header("x-api-key", &self.api_key)
            .header("anthropic-version", "2023-06-01")
            .json(&payload)
            .send()
            .await
            .map_err(|err| CoreError::TranslationUnavailable(format!("claude request: {err}")))?;

        if !resp.status().is_success() {
            return Err(CoreError::TranslationUnavailable(format!(
                "claude HTTP {}",
                resp.status()
            )));
        }
        let body: Value = resp
            .json()
            .await
            .map_err(|err| CoreError::TranslationUnavailable(format!("claude json: {err}")))?;
        body.get("content")
            .and_then(Value::as_array)
            .and_then(|arr| arr.first())
            .and_then(|c| c.get("text"))
            .and_then(Value::as_str)
            .map(str::to_string)
            .ok_or_else(|| {
                CoreError::TranslationUnavailable("claude response missing text".to_string())
            })
    }
}

fn build_context_prompt(req: &TranslationRequest) -> String {
    match &req.context_sentence {
        Some(ctx) if !ctx.trim().is_empty() => format!(
            "Translate from {} to {} the phrase `{}` in the context of: \"{}\"",
            req.direction.from, req.direction.to, req.text, ctx
        ),
        _ => format!(
            "Translate from {} to {}: {}",
            req.direction.from, req.direction.to, req.text
        ),
    }
}
