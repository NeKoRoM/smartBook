//! Core SQLite connection wrapper for SmartBook persistence.

use std::path::Path;
use std::sync::Mutex;

use core_model::{CoreError, CoreResult};
use rusqlite::Connection;

use crate::sqlite_schema::initialize_schema;

/// Thread-safe SQLite store managing SmartBook library, reading progress, and caches.
pub struct SqliteStore {
    pub(crate) conn: Mutex<Connection>,
}

impl SqliteStore {
    /// Open or create a persistent SQLite database at `path` with WAL mode enabled.
    pub fn open(path: &Path) -> CoreResult<Self> {
        if let Some(parent) = path.parent() {
            if !parent.as_os_str().is_empty() {
                std::fs::create_dir_all(parent).map_err(|err| CoreError::Io(err.to_string()))?;
            }
        }
        let conn = Connection::open(path).map_err(|err| {
            CoreError::Storage(format!("failed to open {}: {err}", path.display()))
        })?;
        conn.pragma_update(None, "journal_mode", "WAL")
            .map_err(|err| CoreError::Storage(format!("failed to enable WAL: {err}")))?;
        initialize_schema(&conn)?;
        Ok(Self {
            conn: Mutex::new(conn),
        })
    }

    /// Open an isolated in-memory SQLite database (useful for tests).
    pub fn open_in_memory() -> CoreResult<Self> {
        let conn = Connection::open_in_memory()
            .map_err(|err| CoreError::Storage(format!("failed to open in-memory db: {err}")))?;
        initialize_schema(&conn)?;
        Ok(Self {
            conn: Mutex::new(conn),
        })
    }

    pub(crate) fn lock_conn(&self) -> CoreResult<std::sync::MutexGuard<'_, Connection>> {
        self.conn
            .lock()
            .map_err(|_| CoreError::Storage("sqlite mutex poisoned".to_string()))
    }
}
