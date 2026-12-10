//! Lightweight HTTP/1.1 request parser and JSON response writer over `tokio::net::TcpStream`.

use std::collections::HashMap;

use serde::{de::DeserializeOwned, Serialize};
use tokio::io::{AsyncReadExt, AsyncWriteExt};
use tokio::net::TcpStream;

use crate::server_contract::ErrorResponse;

/// Parsed HTTP/1.1 request.
#[derive(Debug, Clone)]
pub struct HttpRequest {
    pub method: String,
    pub path: String,
    pub query: HashMap<String, String>,
    pub headers: HashMap<String, String>,
    pub body: Vec<u8>,
}

impl HttpRequest {
    /// Parse the JSON body into a typed DTO `T`.
    pub fn json<T: DeserializeOwned>(&self) -> Result<T, HttpResponse> {
        serde_json::from_slice(&self.body).map_err(|err| {
            HttpResponse::json(
                400,
                &ErrorResponse {
                    error: err.to_string(),
                },
            )
        })
    }

    /// Look up a query parameter by key.
    pub fn query_param(&self, key: &str) -> Option<&str> {
        self.query.get(key).map(String::as_str)
    }

    /// Look up a header value case-insensitively.
    #[allow(dead_code)]
    pub fn header(&self, name: &str) -> Option<&str> {
        self.headers
            .get(&name.to_ascii_lowercase())
            .map(String::as_str)
    }
}

/// Outgoing HTTP/1.1 response.
#[derive(Debug, Clone)]
pub struct HttpResponse {
    pub status_code: u16,
    pub reason: &'static str,
    pub content_type: &'static str,
    pub body: Vec<u8>,
}

impl HttpResponse {
    /// Build a JSON response with `status_code`.
    pub fn json<T: Serialize>(status_code: u16, payload: &T) -> Self {
        let body = serde_json::to_vec(payload).unwrap_or_else(|_| b"{}".to_vec());
        Self {
            status_code,
            reason: status_reason(status_code),
            content_type: "application/json; charset=utf-8",
            body,
        }
    }

    /// Build a plain-text or HTML response (useful for fault/stub simulation).
    pub fn text(status_code: u16, content_type: &'static str, body: impl Into<Vec<u8>>) -> Self {
        Self {
            status_code,
            reason: status_reason(status_code),
            content_type,
            body: body.into(),
        }
    }

    /// Build a standard JSON error response.
    pub fn error(status_code: u16, message: impl Into<String>) -> Self {
        Self::json(
            status_code,
            &ErrorResponse {
                error: message.into(),
            },
        )
    }
}

/// Read one complete HTTP/1.1 request from `stream` (supports `Content-Length`).
pub async fn read_http_request(stream: &mut TcpStream) -> std::io::Result<Option<HttpRequest>> {
    let mut buffer = Vec::with_capacity(4096);
    let mut temp = [0u8; 4096];

    let header_end = loop {
        if let Some(pos) = find_double_crlf(&buffer) {
            break pos;
        }
        let n = stream.read(&mut temp).await?;
        if n == 0 {
            return Ok(None);
        }
        buffer.extend_from_slice(&temp[..n]);
        if buffer.len() > 256 * 1024 {
            return Ok(None);
        }
    };

    let head_str = String::from_utf8_lossy(&buffer[..header_end]);
    let mut lines = head_str.split("\r\n");
    let Some(request_line) = lines.next() else {
        return Ok(None);
    };
    let mut parts = request_line.split_whitespace();
    let (Some(method), Some(raw_target)) = (parts.next(), parts.next()) else {
        return Ok(None);
    };

    let mut headers = HashMap::new();
    for line in lines {
        if let Some((k, v)) = line.split_once(':') {
            headers.insert(k.trim().to_ascii_lowercase(), v.trim().to_string());
        }
    }

    const MAX_BODY_BYTES: usize = 32 * 1024 * 1024;
    let content_length: usize = match headers.get("content-length") {
        Some(raw) => match raw.parse::<usize>() {
            Ok(len) if len <= MAX_BODY_BYTES => len,
            _ => return Ok(None),
        },
        None => 0,
    };

    let body_start = header_end + 4;
    let mut body = buffer[body_start..].to_vec();
    while body.len() < content_length {
        let remaining = content_length - body.len();
        let to_read = remaining.min(temp.len());
        let n = stream.read(&mut temp[..to_read]).await?;
        if n == 0 {
            break;
        }
        body.extend_from_slice(&temp[..n]);
    }
    body.truncate(content_length);

    let (path, query) = split_target(raw_target);
    Ok(Some(HttpRequest {
        method: method.to_ascii_uppercase(),
        path,
        query,
        headers,
        body,
    }))
}

/// Write an `HttpResponse` onto `stream` and flush.
pub async fn write_http_response(
    stream: &mut TcpStream,
    resp: &HttpResponse,
) -> std::io::Result<()> {
    let header = format!(
        "HTTP/1.1 {} {}\r\nContent-Type: {}\r\nContent-Length: {}\r\nAccess-Control-Allow-Origin: *\r\nConnection: close\r\n\r\n",
        resp.status_code,
        resp.reason,
        resp.content_type,
        resp.body.len()
    );
    stream.write_all(header.as_bytes()).await?;
    stream.write_all(&resp.body).await?;
    stream.flush().await
}

fn find_double_crlf(buf: &[u8]) -> Option<usize> {
    buf.windows(4).position(|w| w == b"\r\n\r\n")
}

fn split_target(raw: &str) -> (String, HashMap<String, String>) {
    let Some((path, qs)) = raw.split_once('?') else {
        return (raw.to_string(), HashMap::new());
    };
    let mut query = HashMap::new();
    for pair in qs.split('&') {
        if pair.is_empty() {
            continue;
        }
        let (k, v) = pair.split_once('=').unwrap_or((pair, ""));
        let dk = urlencoding::decode(k)
            .map(|s| s.into_owned())
            .unwrap_or_else(|_| k.to_string());
        let dv = urlencoding::decode(&v.replace('+', " "))
            .map(|s| s.into_owned())
            .unwrap_or_else(|_| v.to_string());
        query.insert(dk, dv);
    }
    (path.to_string(), query)
}

fn status_reason(code: u16) -> &'static str {
    match code {
        200 => "OK",
        201 => "Created",
        204 => "No Content",
        400 => "Bad Request",
        401 => "Unauthorized",
        404 => "Not Found",
        405 => "Method Not Allowed",
        503 => "Service Unavailable",
        _ => "Internal Server Error",
    }
}
