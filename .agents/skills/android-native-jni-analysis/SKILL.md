---
name: android-native-jni-analysis
description: >-
  Use when an APK contains native .so libraries under lib/<abi>/, JNI
  System.loadLibrary() bridges, or cross-platform runtimes such as Flutter
  (libapp.so), React Native Hermes, or Unity (libil2cpp.so).
---

# Android Native (.so), JNI & Cross-Platform Analysis

## Overview

Java/Kotlin decompilers (`jadx`) cannot inspect native ARM/x86 machine code or
cross-platform AOT snapshots. Extract the target ABI binaries from `lib/<abi>/`
and route them to the matching native or runtime analyzer.

## 1. Extract & Inspect ELF Shared Libraries

Prefer `arm64-v8a` for clean 64-bit AArch64 analysis:
```bash
unzip -q <app.apk> "lib/arm64-v8a/*.so" -d out/native
```

Quick inspection using host binary tools:
```bash
file out/native/lib/arm64-v8a/*.so
llvm-objdump -T out/native/lib/arm64-v8a/<target>.so | grep -E "Java_|JNI_OnLoad"
strings -n 6 out/native/lib/arm64-v8a/<target>.so | head -n 100
```

## 2. Tracing JNI Bridges

JNI exposes native functions to Java/Kotlin in two ways:
1. **Static export naming:** Exported symbol matches `Java_<package>_<Class>_<method>`.
   - Search `jadx` output for `System.loadLibrary("...")` and `external fun` / `native` declarations.
2. **Dynamic registration (`JNI_OnLoad`):** When exports are stripped, look for `JNI_OnLoad` calling `(*env)->RegisterNatives(env, clazz, methods, count)`.
   - The `JNINativeMethod` table holds structs of `{ const char* name; const char* signature; void* fnPtr; }`.

## 3. Decompiling Native `.so` in Ghidra

1. Import the `arm64-v8a` `.so` into a Ghidra project (`AARCH64:LE:64:v8A`).
2. Or run headless analysis:
   ```bash
   analyzeHeadless /tmp/ghidra_proj NativeAnalysis \
     -import out/native/lib/arm64-v8a/<target>.so \
     -scriptPath <scripts>
   ```
3. Load JNI type definitions (`jni.h` / `ghidra-jni`) so `JNIEnv*` first parameters resolve `(*env)->GetStringUTFChars` and `RegisterNatives` calls instead of raw pointer offsets.

## 4. Cross-Platform Runtime Routing

| Runtime | Primary Artifact(s) | Analysis Approach |
| :--- | :--- | :--- |
| **Flutter (Dart AOT)** | `lib/<abi>/libapp.so`, `libflutter.so` | Run `blutter` on the extracted `lib/arm64-v8a/` folder to recover Dart classes, object pool strings, and pseudo-Dart functions. |
| **React Native (Hermes)** | `assets/index.android.bundle` (magic `c6 1f bc 03`) | Verify header with `file` / `xxd`, then run `hermes-dec` (`hbc-disassembler` / `hbc-decompiler`) to recover JS functions and strings. |
| **React Native (Plain JS)** | `assets/index.android.bundle` (UTF-8 JS) | Format with `prettier` or `js-beautify` and search for API base URLs and fetch calls. |
| **Unity (IL2CPP)** | `lib/<abi>/libil2cpp.so` + `assets/bin/Data/Managed/Metadata/global-metadata.dat` | Run `Il2CppDumper` to produce `dump.cs` (C# signatures/offsets) and `ghidra_with_struct.py` for Ghidra symbol recovery. |

## Verification

Confirm native analysis findings by:
- Recording the exact ABI (`arm64-v8a`, `armeabi-v7a`) and `.so` filename.
- Mapping each analyzed native function back to its Java/Kotlin `native`/`external` declaration or `RegisterNatives` entry.
