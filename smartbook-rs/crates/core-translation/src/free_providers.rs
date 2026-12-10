//! Free zero-key direct translation backends (`Lingva` and `MyMemory`).

use std::future::Future;
use std::pin::Pin;
use std::time::Instant;

use core_model::{
    CoreError, CoreResult, TranslationOutcome, TranslationProviderKind, TranslationRequest,
};
use serde_json::Value;

use crate::translation_orchestrator::TranslationBackend;
use crate::validators::is_valid_translation_response;

/// Direct client for Google Dict-Chrome (`clients5.google.com/translate_a/t`).
pub struct LingvaDirectBackend {
    client: reqwest::Client,
}

impl LingvaDirectBackend {
    /// Create a provider targeting `https://clients5.google.com`.
    pub fn new(client: reqwest::Client) -> Self {
        Self { client }
    }
}

impl TranslationBackend for LingvaDirectBackend {
    fn kind(&self) -> TranslationProviderKind {
        TranslationProviderKind::LingvaDirect
    }

    fn translate<'a>(
        &'a self,
        req: &'a TranslationRequest,
    ) -> Pin<Box<dyn Future<Output = CoreResult<TranslationOutcome>> + Send + 'a>> {
        Box::pin(async move {
            let started = Instant::now();
            let sl = urlencoding::encode(&req.direction.from);
            let tl = urlencoding::encode(&req.direction.to);
            let q = urlencoding::encode(req.text.trim());
            let mut outcome = crate::google_provider::fetch_clients5_mirror(
                &self.client,
                req,
                &sl,
                &tl,
                &q,
                started,
            )
            .await?;
            outcome.provider = TranslationProviderKind::LingvaDirect;
            Ok(outcome)
        })
    }
}

/// Direct client for MyMemory free translation API (`api.mymemory.translated.net`).
pub struct MyMemoryDirectBackend {
    client: reqwest::Client,
    base_url: String,
}

impl MyMemoryDirectBackend {
    /// Create a provider targeting `https://api.mymemory.translated.net`.
    pub fn new(client: reqwest::Client) -> Self {
        Self {
            client,
            base_url: "https://api.mymemory.translated.net".to_string(),
        }
    }
}

impl TranslationBackend for MyMemoryDirectBackend {
    fn kind(&self) -> TranslationProviderKind {
        TranslationProviderKind::MyMemoryDirect
    }

    fn translate<'a>(
        &'a self,
        req: &'a TranslationRequest,
    ) -> Pin<Box<dyn Future<Output = CoreResult<TranslationOutcome>> + Send + 'a>> {
        Box::pin(async move {
            let started = Instant::now();
            let q = urlencoding::encode(req.text.trim());
            let raw_pair = format!("{}|{}", req.direction.from, req.direction.to);
            let pair = urlencoding::encode(&raw_pair);
            let url = format!("{}/get?q={q}&langpair={pair}", self.base_url);

            let resp = self
                .client
                .get(&url)
                .header("Accept", "application/json")
                .send()
                .await
                .map_err(|err| {
                    CoreError::TranslationUnavailable(format!("mymemory request: {err}"))
                })?;

            if !resp.status().is_success() {
                return Err(CoreError::TranslationUnavailable(format!(
                    "mymemory HTTP {}",
                    resp.status()
                )));
            }

            let body: Value = resp.json().await.map_err(|err| {
                CoreError::TranslationUnavailable(format!("mymemory parse: {err}"))
            })?;
            let primary = body
                .get("responseData")
                .and_then(|d| d.get("translatedText"))
                .and_then(|v| v.as_str())
                .unwrap_or("")
                .trim()
                .to_string();

            if !is_valid_translation_response(&primary) {
                return Err(CoreError::TranslationUnavailable(
                    "mymemory returned empty translation".to_string(),
                ));
            }

            Ok(TranslationOutcome {
                source_text: req.text.trim().to_string(),
                primary_translation: primary,
                transcription: None,
                variants: Vec::new(),
                provider: TranslationProviderKind::MyMemoryDirect,
                from_cache: false,
                latency_ms: started.elapsed().as_millis() as u64,
            })
        })
    }
}
