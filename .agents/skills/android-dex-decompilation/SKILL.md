---
name: android-dex-decompilation
description: >-
  Use when decompiling Android DEX bytecode to Java or Kotlin, handling R8 or
  ProGuard obfuscation, or tracing app architecture, endpoints, and OWASP MASVS
  static security checks.
---

# Android DEX Decompilation & Static Code Analysis

## Overview

Decompile Dalvik bytecode (`classes*.dex`) with `jadx` to recover Java/Kotlin
source, recover obfuscated structure via Kotlin metadata and anchor strings,
and trace execution flows from UI entry points to storage and network layers.

## Decompilation with JADX

```bash
jadx --deobf --deobf-min 3 --show-bad-code --threads-count 4 -d out/jadx <app.apk>
```

Useful flags:
- `--deobf`: Generates deterministic alias names (`C0001a`, `m1234a`) for single-letter R8 identifiers.
- `--deobf-cfg-file <map.jobf>`: Reuses and persists custom renames across runs.
- `--show-bad-code`: Retains partially decompiled methods instead of dropping them silently.
- `--no-res`: Speeds up DEX-only decompilation when `apktool` already decoded resources.

## Navigating R8 / ProGuard Obfuscation

R8 strips local names and renames classes/methods, but key anchors remain:
1. **Unobfuscated entry points:** `Application`, `Activity`, `Service`, `BroadcastReceiver`, and `ContentProvider` subclasses referenced in `AndroidManifest.xml` cannot be renamed.
2. **`@kotlin.Metadata` annotations:** Check `d1`/`d2` arrays or JADX Kotlin metadata hints to identify `ViewModel`, `Repository`, `UseCase`, and data class field names.
3. **Logging & exceptions:** `Log.d`/`Timber`, `IllegalStateException("...")`, and `toString()` overrides frequently leak original class/method names.
4. **Serialization & DI annotations:** `@SerializedName`, `@Json`, `@SerialName`, `@GET`/`@POST` (Retrofit), `@Entity`/`@Dao` (Room), and Koin/Hilt modules preserve field and endpoint names.

## Architecture & Call-Flow Tracing

Follow this deterministic trace order inside `out/jadx/sources/`:
1. Start at `Application.onCreate()` to map initialization: DI container, crash reporting, certificate pinning, database setup, and native `System.loadLibrary()` calls.
2. Follow launcher `MainActivity` or deep-link `Activity` handlers to `ViewModel` / presenter classes.
3. Map network stack:
   - **OkHttp / Retrofit:** Search for `Retrofit.Builder`, `OkHttpClient.Builder`, `Interceptor`, `CertificatePinner`, `@GET`, `@POST`, `@Headers`.
   - **Ktor / Apollo GraphQL / gRPC:** Search for `HttpClient`, `ApolloClient`, `ManagedChannelBuilder`.

## Defensive OWASP MASVS Static Checks

| MASVS Category | High-Signal Search Patterns |
| :--- | :--- |
| **MASVS-STORAGE** | `getSharedPreferences`, `EncryptedSharedPreferences`, `MODE_WORLD_READABLE`, `SQLiteDatabase`, `openFileOutput`, `Environment.getExternalStorage` |
| **MASVS-CRYPTO** | `Cipher.getInstance("AES")` (defaults to ECB), `MessageDigest.getInstance("MD5"\|"SHA-1")`, hardcoded `SecretKeySpec` / `IvParameterSpec`, `java.util.Random` |
| **MASVS-NETWORK** | Custom `X509TrustManager` with empty `checkServerTrusted`, `HostnameVerifier` returning `true`, `WebViewClient.onReceivedSslError` calling `handler.proceed()` |
| **MASVS-PLATFORM** | `setJavaScriptEnabled(true)` + `addJavascriptInterface`, `setAllowFileAccess(true)`, implicit `Intent` with sensitive extras, `PendingIntent` missing `FLAG_IMMUTABLE` |

## Verification

Before reporting a static finding:
- Confirm the call site is reachable from an active entry point (not dead/unused library code).
- Cite the exact decompiled file path, class, and method name.
