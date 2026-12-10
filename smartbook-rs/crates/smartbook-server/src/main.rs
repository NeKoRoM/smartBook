//! Standalone binary entrypoint for running `smartbook-server` locally.

use std::env;
use std::net::SocketAddr;
use std::path::PathBuf;
use std::sync::Arc;

use core_storage::SqliteStore;
use smartbook_server::{serve_on, ServerState};

#[tokio::main]
async fn main() {
    let addr_str =
        env::var("SMARTBOOK_SERVER_ADDR").unwrap_or_else(|_| "127.0.0.1:8080".to_string());
    let addr: SocketAddr = addr_str.parse().expect("valid SMARTBOOK_SERVER_ADDR");

    let db_path = env::var("SMARTBOOK_SERVER_DB")
        .map(PathBuf::from)
        .unwrap_or_else(|_| PathBuf::from("smartbook-server.db"));

    let store = Arc::new(SqliteStore::open(&db_path).expect("open server sqlite"));
    let state = Arc::new(ServerState::new(store).expect("init server state"));

    println!("SmartBook local test server listening on http://{addr}");
    println!("Database: {}", db_path.display());

    if let Err(err) = serve_on(addr, state).await {
        eprintln!("Server error: {err}");
        std::process::exit(1);
    }
}
