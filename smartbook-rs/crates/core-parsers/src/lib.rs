//! Book format parsers for FB2, EPUB, TXT, SB, and SB2.

pub mod book_loader;
pub mod epub_parser;
pub mod fb2_parser;
pub mod sb_parser;
pub mod srt_parser;
pub mod txt_parser;
pub mod zip_guard;

pub use book_loader::{compute_sha256_hex, load_book_from_bytes, load_book_from_path};
