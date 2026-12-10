//! Typed domain errors shared across all SmartBook Rust crates.

use thiserror::Error;

/// Unified error type returned by core operations.
#[derive(Debug, Error)]
pub enum CoreError {
    /// Input path or archive is missing or unreadable.
    #[error("I/O error: {0}")]
    Io(String),

    /// Book format is unsupported or structurally invalid.
    #[error("Invalid book format ({format}): {message}")]
    InvalidFormat { format: String, message: String },

    /// Archive contains an unsafe path traversal entry.
    #[error("Unsafe archive path rejected: {0}")]
    UnsafeArchivePath(String),

    /// Requested book, chapter, or bookmark was not found.
    #[error("Not found: {0}")]
    NotFound(String),

    /// Database persistence failure.
    #[error("Storage error: {0}")]
    Storage(String),

    /// Translation validation rejected the input text.
    #[error("Translation rejected: {0}")]
    TranslationRejected(String),

    /// All configured translation providers failed or timed out.
    #[error("Translation failed across all providers: {0}")]
    TranslationUnavailable(String),

    /// Invalid input argument passed from caller or FFI boundary.
    #[error("Invalid input: {0}")]
    InvalidInput(String),
}

/// Convenience alias for fallible core operations.
pub type CoreResult<T> = Result<T, CoreError>;
