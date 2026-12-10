//! Local test & development HTTP server covering SmartBook library, reader, dictionary, stats, and translation providers.

mod dictionary_routes;
mod http_codec;
mod library_routes;
mod router;
mod server_contract;
mod server_state;
mod translation_routes;

#[cfg(test)]
mod server_tests;

pub use router::{serve_on, spawn_test_server, TestServerHandle};
pub use server_contract::{FaultMode, ProviderFaultConfig};
pub use server_state::ServerState;
