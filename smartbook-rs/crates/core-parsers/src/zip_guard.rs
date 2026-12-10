//! Zip Slip and archive path traversal guard.

use core_model::{CoreError, CoreResult};
use std::path::{Component, Path, PathBuf};

/// Validate a relative archive entry path and return a normalized `PathBuf`.
pub fn validate_archive_entry_path(entry_name: &str) -> CoreResult<PathBuf> {
    if entry_name.is_empty() || entry_name.contains('\0') || entry_name.contains('\\') {
        return Err(CoreError::UnsafeArchivePath(entry_name.to_string()));
    }
    let path = Path::new(entry_name);
    let mut clean = PathBuf::new();
    for component in path.components() {
        match component {
            Component::Normal(part) => clean.push(part),
            Component::CurDir => {}
            Component::ParentDir | Component::RootDir | Component::Prefix(_) => {
                return Err(CoreError::UnsafeArchivePath(entry_name.to_string()));
            }
        }
    }
    if clean.as_os_str().is_empty() {
        return Err(CoreError::UnsafeArchivePath(entry_name.to_string()));
    }
    Ok(clean)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn rejects_traversal_and_absolute_paths() {
        assert!(validate_archive_entry_path("../secret.txt").is_err());
        assert!(validate_archive_entry_path("a/../../b").is_err());
        assert!(validate_archive_entry_path("/etc/passwd").is_err());
        assert!(validate_archive_entry_path("a\\b.txt").is_err());
        assert!(validate_archive_entry_path("").is_err());
    }

    #[test]
    fn accepts_clean_relative_paths() {
        let p = validate_archive_entry_path("OEBPS/chapter1.xhtml").expect("valid path");
        assert_eq!(p, PathBuf::from("OEBPS/chapter1.xhtml"));
    }
}
