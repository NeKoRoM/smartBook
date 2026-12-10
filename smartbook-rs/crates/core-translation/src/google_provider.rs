//! Direct Google Translate GTX client (no SmartBook proxy server required).

use std::future::Future;
use std::pin::Pin;
use std::time::Instant;

use core_model::{
    CoreError, CoreResult, TranslationOutcome, TranslationProviderKind, TranslationRequest,
    TranslationVariant,
};
use serde_json::Value;

use crate::translation_orchestrator::TranslationBackend;
use crate::validators::is_valid_translation_response;

/// Direct client for `translate.googleapis.com/translate_a/single`.
pub struct GoogleDirectBackend {
    client: reqwest::Client,
    base_url: String,
}

impl GoogleDirectBackend {
    /// Create a provider targeting the public Google Translate GTX endpoint.
    pub fn new(client: reqwest::Client) -> Self {
        Self::with_base_url(client, "https://translate.googleapis.com")
    }

    /// Create a provider with a custom base URL (useful for local mock HTTP tests).
    pub fn with_base_url(client: reqwest::Client, base_url: impl Into<String>) -> Self {
        Self {
            client,
            base_url: base_url.into().trim_end_matches('/').to_string(),
        }
    }
}

impl TranslationBackend for GoogleDirectBackend {
    fn kind(&self) -> TranslationProviderKind {
        TranslationProviderKind::GoogleDirect
    }

    fn translate<'a>(
        &'a self,
        req: &'a TranslationRequest,
    ) -> Pin<Box<dyn Future<Output = CoreResult<TranslationOutcome>> + Send + 'a>> {
        Box::pin(async move {
            let started = Instant::now();
            let encoded_q = urlencoding::encode(req.text.trim());
            let sl = urlencoding::encode(&req.direction.from);
            let tl = urlencoding::encode(&req.direction.to);
            let url = format!(
                "{}/translate_a/single?client=gtx&sl={sl}&tl={tl}&dt=t&dt=bd&dt=rm&q={encoded_q}",
                self.base_url
            );

            let resp = self
                .client
                .get(&url)
                .header(
                    "User-Agent",
                    "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Mobile Safari/537.36",
                )
                .header("Accept", "application/json, text/plain, */*")
                .send()
                .await
                .map_err(|err| {
                    CoreError::TranslationUnavailable(format!("google request: {err}"))
                })?;

            if !resp.status().is_success() {
                if self.base_url == "https://translate.googleapis.com" {
                    if let Ok(mirror_out) =
                        fetch_clients5_mirror(&self.client, req, &sl, &tl, &encoded_q, started)
                            .await
                    {
                        return Ok(mirror_out);
                    }
                }
                return Err(CoreError::TranslationUnavailable(format!(
                    "google HTTP {}",
                    resp.status()
                )));
            }

            let json: Value = resp
                .json()
                .await
                .map_err(|err| CoreError::TranslationUnavailable(format!("google json: {err}")))?;

            parse_google_gtx_json(&req.text, &json, started.elapsed().as_millis() as u64)
        })
    }
}

/// Fallback to Google's `clients5.google.com/translate_a/t` mirror when `translate.googleapis.com` rate-limits.
pub(crate) async fn fetch_clients5_mirror(
    client: &reqwest::Client,
    req: &TranslationRequest,
    sl: &str,
    tl: &str,
    encoded_q: &str,
    started: Instant,
) -> CoreResult<TranslationOutcome> {
    let url = format!(
        "https://clients5.google.com/translate_a/t?client=dict-chrome-ex&sl={sl}&tl={tl}&q={encoded_q}"
    );
    let resp = client
        .get(&url)
        .header("User-Agent", "Mozilla/5.0")
        .send()
        .await
        .map_err(|err| CoreError::TranslationUnavailable(format!("clients5 request: {err}")))?;
    if !resp.status().is_success() {
        return Err(CoreError::TranslationUnavailable(format!(
            "clients5 HTTP {}",
            resp.status()
        )));
    }
    let body: Value = resp
        .json()
        .await
        .map_err(|err| CoreError::TranslationUnavailable(format!("clients5 json: {err}")))?;
    let primary = body
        .as_array()
        .and_then(|arr| arr.first())
        .and_then(|first| {
            first.as_str().or_else(|| {
                first
                    .as_array()
                    .and_then(|inner| inner.first())
                    .and_then(|v| v.as_str())
            })
        })
        .unwrap_or("")
        .trim()
        .to_string();
    if !is_valid_translation_response(&primary) {
        return Err(CoreError::TranslationUnavailable(
            "clients5 returned empty translation".to_string(),
        ));
    }
    Ok(TranslationOutcome {
        source_text: req.text.trim().to_string(),
        primary_translation: primary,
        transcription: None,
        variants: Vec::new(),
        provider: TranslationProviderKind::GoogleDirect,
        from_cache: false,
        latency_ms: started.elapsed().as_millis() as u64,
    })
}

fn parse_google_gtx_json(
    source_text: &str,
    json: &Value,
    latency_ms: u64,
) -> CoreResult<TranslationOutcome> {
    let root = json.as_array().ok_or_else(|| {
        CoreError::TranslationUnavailable("google response is not a JSON array".to_string())
    })?;

    let mut primary_parts = Vec::new();
    let mut transcription: Option<String> = None;

    if let Some(sentences) = root.first().and_then(Value::as_array) {
        for item in sentences {
            let Some(arr) = item.as_array() else {
                continue;
            };
            if let Some(part) = arr.first().and_then(Value::as_str) {
                primary_parts.push(part);
            }
            if transcription.is_none() {
                if let Some(translit) = arr.get(3).and_then(Value::as_str) {
                    if !translit.trim().is_empty() {
                        transcription = Some(translit.trim().to_string());
                    }
                }
            }
        }
    }

    let primary = primary_parts.concat().trim().to_string();
    if !is_valid_translation_response(&primary) {
        return Err(CoreError::TranslationUnavailable(
            "google returned empty or invalid translation".to_string(),
        ));
    }

    let mut variants = Vec::new();
    if let Some(dict_entries) = root.get(1).and_then(Value::as_array) {
        for entry in dict_entries {
            let Some(arr) = entry.as_array() else {
                continue;
            };
            let pos = arr.first().and_then(Value::as_str).map(str::to_string);
            let terms = arr
                .get(1)
                .and_then(Value::as_array)
                .map(|items| {
                    items
                        .iter()
                        .filter_map(Value::as_str)
                        .map(str::to_string)
                        .collect::<Vec<_>>()
                })
                .unwrap_or_default();
            if !terms.is_empty() {
                variants.push(TranslationVariant {
                    part_of_speech: pos,
                    translations: terms,
                    examples: Vec::new(),
                });
            }
        }
    }

    Ok(TranslationOutcome {
        source_text: source_text.to_string(),
        primary_translation: primary,
        transcription,
        variants,
        provider: TranslationProviderKind::GoogleDirect,
        from_cache: false,
        latency_ms,
    })
}
