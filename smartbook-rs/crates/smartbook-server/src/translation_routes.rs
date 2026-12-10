//! Mock & local translation endpoints compatible with Google GTX, Reverso, DeepL, OpenAI, Claude, and unified API.

use std::time::Duration;

use core_model::{Direction, TranslationOutcome, TranslationProviderKind, TranslationVariant};
use core_text::normalize_word;
use serde::Deserialize;
use serde_json::{json, Value};

use crate::http_codec::{HttpRequest, HttpResponse};
use crate::server_contract::{FaultMode, UnifiedTranslateRequest, UnifiedTranslateResponse};
use crate::server_state::ServerState;

#[derive(Debug, Deserialize)]
struct ReversoBody {
    from: Option<String>,
    to: Option<String>,
    input: String,
}

#[derive(Debug, Deserialize)]
struct DeepLBody {
    text: Vec<String>,
    source_lang: Option<String>,
    target_lang: String,
}

#[derive(Debug, Deserialize)]
struct OpenAiMessage {
    role: String,
    content: String,
}

#[derive(Debug, Deserialize)]
struct OpenAiBody {
    messages: Vec<OpenAiMessage>,
}

#[derive(Debug, Deserialize)]
struct ClaudeBody {
    messages: Vec<OpenAiMessage>,
}

/// Handle `GET /translate_a/single` (Google GTX format).
pub async fn handle_google_gtx(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let cfg = state.current_fault_config();
    maybe_delay(cfg.artificial_delay_ms).await;
    let mode = req
        .header("x-simulate-mode")
        .and_then(parse_fault_mode)
        .unwrap_or(cfg.google);
    if let Some(err) = fault_response(mode, "google") {
        return err;
    }

    let q = req.query_param("q").unwrap_or("").trim();
    if q.is_empty() {
        return HttpResponse::error(400, "missing q parameter");
    }
    let sl = req.query_param("sl").unwrap_or("en");
    let tl = req.query_param("tl").unwrap_or("uk");
    let outcome =
        resolve_local_translation(state, q, sl, tl, TranslationProviderKind::GoogleDirect);

    let variants_json: Vec<Value> = outcome
        .variants
        .iter()
        .map(|v| {
            json!([
                v.part_of_speech.as_deref().unwrap_or("noun"),
                v.translations
            ])
        })
        .collect();

    let payload = json!([
        [[
            outcome.primary_translation,
            q,
            Value::Null,
            outcome.transcription
        ]],
        variants_json
    ]);
    HttpResponse::json(200, &payload)
}

/// Handle `POST /translate/v1/translation` (Reverso Context format).
pub async fn handle_reverso(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let cfg = state.current_fault_config();
    maybe_delay(cfg.artificial_delay_ms).await;
    if let Some(err) = fault_response(cfg.reverso, "reverso") {
        return err;
    }

    let body: ReversoBody = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    let sl = reverso_to_iso(body.from.as_deref().unwrap_or("eng"));
    let tl = reverso_to_iso(body.to.as_deref().unwrap_or("ukr"));
    let outcome = resolve_local_translation(
        state,
        &body.input,
        &sl,
        &tl,
        TranslationProviderKind::ReversoDirect,
    );

    let context_results: Vec<Value> = outcome
        .variants
        .iter()
        .flat_map(|v| v.translations.iter().cloned())
        .map(|tr| {
            json!({
                "translation": tr,
                "sourceExamples": [format!("Sample with {}", body.input)],
                "targetExamples": [format!("Приклад з {tr}")]
            })
        })
        .collect();

    let payload = json!({
        "translation": [outcome.primary_translation],
        "contextResults": { "results": context_results }
    });
    HttpResponse::json(200, &payload)
}

/// Handle `POST /v2/translate` (DeepL BYOK format).
pub async fn handle_deepl(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let cfg = state.current_fault_config();
    maybe_delay(cfg.artificial_delay_ms).await;
    if let Some(err) = fault_response(cfg.deepl, "deepl") {
        return err;
    }

    let body: DeepLBody = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    let src = body.source_lang.as_deref().unwrap_or("en");
    let trg = &body.target_lang;
    let translations: Vec<Value> = body
        .text
        .iter()
        .map(|item| {
            let out = resolve_local_translation(
                state,
                item,
                src,
                trg,
                TranslationProviderKind::DeeplByok,
            );
            json!({ "text": out.primary_translation })
        })
        .collect();

    HttpResponse::json(200, &json!({ "translations": translations }))
}

/// Handle `POST /v1/chat/completions` (OpenAI / OpenRouter BYOK format).
pub async fn handle_openai(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let cfg = state.current_fault_config();
    maybe_delay(cfg.artificial_delay_ms).await;
    if let Some(err) = fault_response(cfg.openai, "openai") {
        return err;
    }

    let body: OpenAiBody = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    let user_prompt = body
        .messages
        .iter()
        .rev()
        .find(|m| m.role == "user")
        .map(|m| m.content.as_str())
        .unwrap_or("");
    let phrase = extract_phrase_from_prompt(user_prompt);
    let out = resolve_local_translation(
        state,
        &phrase,
        "en",
        "uk",
        TranslationProviderKind::OpenAiByok,
    );

    HttpResponse::json(
        200,
        &json!({
            "choices": [{
                "message": { "role": "assistant", "content": out.primary_translation }
            }]
        }),
    )
}

/// Handle `POST /v1/messages` (Claude BYOK format).
pub async fn handle_claude(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let cfg = state.current_fault_config();
    maybe_delay(cfg.artificial_delay_ms).await;
    if let Some(err) = fault_response(cfg.claude, "claude") {
        return err;
    }

    let body: ClaudeBody = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    let user_prompt = body
        .messages
        .iter()
        .rev()
        .find(|m| m.role == "user")
        .map(|m| m.content.as_str())
        .unwrap_or("");
    let phrase = extract_phrase_from_prompt(user_prompt);
    let out = resolve_local_translation(
        state,
        &phrase,
        "en",
        "uk",
        TranslationProviderKind::ClaudeByok,
    );

    HttpResponse::json(
        200,
        &json!({
            "content": [{ "type": "text", "text": out.primary_translation }]
        }),
    )
}

/// Handle `POST /api/v1/translate` (unified REST endpoint).
pub async fn handle_unified_translate(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    let body: UnifiedTranslateRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    if body.text.trim().is_empty() {
        return HttpResponse::error(400, "text must not be empty");
    }
    let provider_kind = match body
        .preferred_provider
        .as_deref()
        .map(|s| s.trim().to_ascii_lowercase())
        .as_deref()
    {
        Some("google" | "google_direct") => TranslationProviderKind::GoogleDirect,
        Some("reverso" | "reverso_direct") => TranslationProviderKind::ReversoDirect,
        Some("deepl" | "deepl_byok") => TranslationProviderKind::DeeplByok,
        Some("openai" | "openai_byok") => TranslationProviderKind::OpenAiByok,
        Some("claude" | "claude_byok") => TranslationProviderKind::ClaudeByok,
        _ => TranslationProviderKind::OfflineDictionary,
    };
    let mut outcome =
        resolve_local_translation(state, &body.text, &body.from, &body.to, provider_kind);
    if let Some(ctx) = body.context_sentence.as_deref() {
        if !ctx.trim().is_empty() {
            if let Some(first_var) = outcome.variants.first_mut() {
                if first_var.examples.is_empty() {
                    first_var.examples.push(ctx.trim().to_string());
                }
            }
        }
    }
    if let Some(book_id) = body.book_id {
        let _ = state.store.record_reading_progress(book_id, 0, 0, 1, false);
    }
    HttpResponse::json(200, &UnifiedTranslateResponse { outcome })
}

fn resolve_local_translation(
    state: &ServerState,
    text: &str,
    from: &str,
    to: &str,
    provider: TranslationProviderKind,
) -> TranslationOutcome {
    let dir = Direction::new(from, to);
    let trimmed = text.trim();
    if let Ok(Some(cached)) = state.store.get_cached_translation(trimmed, &dir) {
        return TranslationOutcome {
            provider,
            from_cache: true,
            ..cached
        };
    }

    let norm = normalize_word(trimmed);
    if !norm.is_empty() {
        if let Ok(Some(hit)) = state.store.lookup_offline_dictionary(&norm, &dir) {
            return TranslationOutcome {
                source_text: trimmed.to_string(),
                provider,
                from_cache: false,
                ..hit
            };
        }
    }

    let synthetic = format!("[{}:{}] {}", dir.from, dir.to, trimmed);
    TranslationOutcome {
        source_text: trimmed.to_string(),
        primary_translation: synthetic.clone(),
        transcription: None,
        variants: vec![TranslationVariant {
            part_of_speech: None,
            translations: vec![synthetic],
            examples: Vec::new(),
        }],
        provider,
        from_cache: false,
        latency_ms: 1,
    }
}

fn fault_response(mode: FaultMode, provider: &str) -> Option<HttpResponse> {
    match mode {
        FaultMode::Healthy => None,
        FaultMode::Http503 => Some(HttpResponse::error(
            503,
            format!("{provider} simulated 503 outage"),
        )),
        FaultMode::UpdateStub => Some(HttpResponse::text(
            200,
            "text/html; charset=utf-8",
            "<html><body>Please update SmartBook to continue</body></html>",
        )),
        FaultMode::EmptyResponse => Some(HttpResponse::json(200, &json!([]))),
    }
}

fn parse_fault_mode(raw: &str) -> Option<FaultMode> {
    match raw.trim().to_ascii_lowercase().as_str() {
        "healthy" => Some(FaultMode::Healthy),
        "http_503" | "503" => Some(FaultMode::Http503),
        "update_stub" => Some(FaultMode::UpdateStub),
        "empty" | "empty_response" => Some(FaultMode::EmptyResponse),
        _ => None,
    }
}

async fn maybe_delay(ms: u64) {
    if ms > 0 {
        tokio::time::sleep(Duration::from_millis(ms)).await;
    }
}

fn reverso_to_iso(code: &str) -> String {
    match code.trim().to_ascii_lowercase().as_str() {
        "eng" => "en".to_string(),
        "ukr" => "uk".to_string(),
        "ger" => "de".to_string(),
        "fra" => "fr".to_string(),
        "spa" => "es".to_string(),
        other => other.to_string(),
    }
}

fn extract_phrase_from_prompt(prompt: &str) -> String {
    if let Some((_, after_tick)) = prompt.split_once('`') {
        if let Some((phrase, _)) = after_tick.split_once('`') {
            return phrase.trim().to_string();
        }
    }
    if let Some((_, tail)) = prompt.rsplit_once(':') {
        return tail.trim().to_string();
    }
    prompt.trim().to_string()
}

/// Handle `POST /api/v1/explain` (contextual AI/dictionary explanation).
pub async fn handle_explain(state: &ServerState, req: &HttpRequest) -> HttpResponse {
    use crate::server_contract::{ExplainRequest, ExplainResponse};
    let body: ExplainRequest = match req.json() {
        Ok(b) => b,
        Err(resp) => return resp,
    };
    if body.text.trim().is_empty() {
        return HttpResponse::error(400, "text must not be empty");
    }
    let outcome = resolve_local_translation(
        state,
        &body.text,
        &body.from,
        &body.to,
        TranslationProviderKind::OfflineDictionary,
    );
    let mut explanation = format!(
        "[{}] \"{}\" → {}",
        body.mode.label(),
        outcome.source_text,
        outcome.primary_translation
    );
    if let Some(ipa) = &outcome.transcription {
        explanation.push_str(&format!("\nPronunciation: [{ipa}]"));
    }
    if let Some(ctx) = body
        .context_sentence
        .as_deref()
        .filter(|s| !s.trim().is_empty())
    {
        explanation.push_str(&format!("\nContext: \"{}\"", ctx.trim()));
    }
    HttpResponse::json(200, &ExplainResponse { explanation })
}
