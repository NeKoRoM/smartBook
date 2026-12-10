//! Unified book loader dispatching to format-specific parsers.

use crate::epub_parser::parse_epub;
use crate::fb2_parser::parse_fb2;
use crate::sb_parser::{parse_sb2, parse_sb_json};
use crate::srt_parser::parse_srt;
use crate::txt_parser::parse_txt;
use core_model::{BookDocument, BookFormat, CoreError, CoreResult};
use sha2::{Digest, Sha256};
use std::path::Path;

/// Compute lowercase hex SHA-256 digest for content deduplication.
pub fn compute_sha256_hex(bytes: &[u8]) -> String {
    let mut hasher = Sha256::new();
    hasher.update(bytes);
    let digest = hasher.finalize();
    let mut out = String::with_capacity(digest.len() * 2);
    for byte in digest {
        use std::fmt::Write;
        let _ = write!(&mut out, "{byte:02x}");
    }
    out
}

/// Load and parse a book from a filesystem path.
pub fn load_book_from_path(path: &Path, default_source_lang: &str) -> CoreResult<BookDocument> {
    if !path.is_file() {
        return Err(CoreError::NotFound(format!(
            "Book file not found: {}",
            path.display()
        )));
    }
    let filename = path
        .file_name()
        .and_then(|s| s.to_str())
        .ok_or_else(|| CoreError::InvalidInput("Invalid UTF-8 filename".to_string()))?;
    let bytes = std::fs::read(path).map_err(|e| CoreError::Io(e.to_string()))?;
    load_book_from_bytes(filename, &bytes, default_source_lang)
}

/// Load and parse a book from in-memory bytes based on its filename extension.
pub fn load_book_from_bytes(
    filename: &str,
    bytes: &[u8],
    default_source_lang: &str,
) -> CoreResult<BookDocument> {
    let format = BookFormat::from_filename(filename).ok_or_else(|| CoreError::InvalidFormat {
        format: "unknown".to_string(),
        message: format!("Unsupported extension for '{filename}'"),
    })?;

    match format {
        BookFormat::Fb2 => parse_fb2(filename, bytes),
        BookFormat::Epub => parse_epub(filename, bytes),
        BookFormat::Txt => parse_txt(filename, bytes, default_source_lang),
        BookFormat::Srt => parse_srt(filename, bytes, default_source_lang),
        BookFormat::Sb => parse_sb_json(bytes, BookFormat::Sb),
        BookFormat::Sb2 => parse_sb2(bytes),
    }
}
