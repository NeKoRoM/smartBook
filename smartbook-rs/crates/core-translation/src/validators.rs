//! Input and response validation for translation requests.

use core_model::{CoreError, CoreResult, TranslationRequest};

const MAX_TRANSLATION_CHARS: usize = 5000;

/// Validate a translation request before hitting caches or network providers.
pub fn validate_translation_request(req: &TranslationRequest) -> CoreResult<()> {
    let trimmed = req.text.trim();
    if trimmed.is_empty() {
        return Err(CoreError::TranslationRejected(
            "translation text is empty".to_string(),
        ));
    }
    if trimmed.chars().count() > MAX_TRANSLATION_CHARS {
        return Err(CoreError::TranslationRejected(format!(
            "translation text exceeds {MAX_TRANSLATION_CHARS} characters"
        )));
    }
    if req.direction.from.trim().is_empty() || req.direction.to.trim().is_empty() {
        return Err(CoreError::TranslationRejected(
            "translation direction languages must be non-empty".to_string(),
        ));
    }
    Ok(())
}

/// Reject empty strings, HTML error pages, or proxy/deprecation stub messages.
pub fn is_valid_translation_response(translated: &str) -> bool {
    let trimmed = translated.trim();
    if trimmed.is_empty() {
        return false;
    }
    let lower = trimmed.to_ascii_lowercase();
    !(lower.starts_with("<!doctype")
        || lower.starts_with("<html")
        || lower.contains("please update")
        || lower.contains("bad gateway")
        || lower.contains("service unavailable"))
}
