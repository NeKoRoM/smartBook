---
name: android-apk-triage
description: >-
  Use when starting static or dynamic analysis on an Android package (.apk,
  .xapk, .aab, or .dex) before selecting decompilers or native reverse
  engineering tools.
---

# Android APK Triage & Fingerprinting

## Overview

Fingerprint an Android package first so you do not waste time running Java
decompilers on a Flutter, Unity, or React Native binary—or miss missing CLI
dependencies.

## Workflow

1. **Check local tooling availability**
   Run a quick capability check before invoking external binaries:
   ```bash
   for cmd in jadx apktool aapt2 apksigner keytool ghidra adb frida; do
     command -v "$cmd" >/dev/null 2>&1 && echo "OK: $cmd" || echo "MISSING: $cmd"
   done
   ```
   If tools are missing on macOS, consult [macos-tooling.md](./references/macos-tooling.md).

2. **Run zero-dependency package triage**
   Execute the bundled Python 3 inspector (works even without `jadx` or `apktool`):
   ```bash
   python3 .agents/skills/android-apk-triage/scripts/apk_triage.py <path-to-package>
   ```
   This reports:
   - Container type (`.apk`, `.xapk`/split bundle, `.aab`) and DEX count (`classes*.dex`)
   - Detected frameworks (Native Java/Kotlin/Compose, Flutter, React Native, Unity, Xamarin/.NET MAUI)
   - Target ABIs (`arm64-v8a`, `armeabi-v7a`, `x86_64`, `x86`) and native `.so` libraries
   - Signing block presence (`META-INF/*.RSA|DSA|EC`, v2/v3 APK Signature Scheme markers)

3. **Inspect signing certificate metadata** (if `keytool` or `apksigner` is available)
   ```bash
   apksigner verify --print-certs <app.apk>
   # Fallback using unzip + keytool when apksigner is absent:
   unzip -p <app.apk> "META-INF/*.RSA" | keytool -printcert
   ```

4. **Route to the matching specialized skill**

| Signal Observed | Next Skill to Load |
| :--- | :--- |
| Need permissions, exported IPC components, deep links, or Smali | `android-manifest-and-resources` |
| Native Java/Kotlin/Compose (`classes*.dex`) | `android-dex-decompilation` |
| Custom `.so` in `lib/<abi>/`, Flutter, Hermes, or IL2CPP | `android-native-jni-analysis` |
| Need runtime tracing on emulator or authorized test device | `android-dynamic-instrumentation` |

## Handling Split APKs (`.xapk` / `.apkm`)

If the input is a split bundle (`.xapk` or directory of APKs):
- Unpack the outer archive into an isolated scratch folder.
- Triage `base.apk` (or `<pkg>.apk`) for DEX/manifest and `config.<abi>.apk` for native `.so` libraries.
- Never inspect or extract untrusted archives with paths containing `..` (Zip Slip).

## Verification

Confirm triage is complete only when you have recorded:
- Exact framework stack and primary ABI(s)
- Number of DEX files and presence of `lib/<abi>/*.so`
- Verified tool availability for the chosen next phase
