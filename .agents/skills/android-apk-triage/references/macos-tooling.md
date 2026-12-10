# macOS Android Reverse Engineering Tooling

Reference commands for installing missing static and dynamic analysis tools on macOS via Homebrew and Python virtual environments.

## Core Static Analysis (Homebrew)

```bash
brew install jadx apktool android-platform-tools
```

- `jadx` / `jadx-gui`: Decompiles DEX/APK to Java/Kotlin-readable source.
- `apktool`: Decodes binary `AndroidManifest.xml`, `res/`, and disassembles DEX to Smali.
- `android-platform-tools`: Provides `adb` and `fastboot`.

## Android SDK Build Tools (`aapt2`, `apksigner`, `zipalign`)

If Android Studio or the Android command-line tools are installed:

```bash
export ANDROID_HOME="${ANDROID_HOME:-$HOME/Library/Android/sdk}"
ls "$ANDROID_HOME/build-tools"
```

Add the latest `build-tools/<version>` directory to `PATH` to use `aapt2`, `apksigner`, `d8`, and `zipalign`.

## Native Binary Analysis

```bash
brew install --cask ghidra
brew install radare2 binutils
```

- `ghidra`: Headless (`analyzeHeadless`) and GUI ARM64/ARMv7/x86_64 decompiler for JNI `.so` libraries.
- `llvm-objdump` / `gobjdump` / `otool`: Quick symbol and section inspection on ELF `.so` files.

## Dynamic Instrumentation (Authorized Test Devices / Emulators)

```bash
python3 -m pipx install frida-tools
python3 -m pipx install objection
```

Ensure the `frida-server` binary running on the emulator or rooted test device matches both:
1. The exact `frida --version` installed on the host.
2. The target device ABI (`adb shell getprop ro.product.cpu.abi`).

## Specialized Cross-Platform Extractors

- **Flutter (`libapp.so`):** `blutter` (Dart AOT snapshot analyzer, built from source with CMake + Capstone).
- **React Native Hermes (`index.android.bundle`):** `hermes-dec` (`hbc-decompiler` / `hbc-disassembler` via pipx/venv).
- **Unity (`libil2cpp.so` + `global-metadata.dat`):** `Il2CppDumper` (recovers C# type/method metadata and Ghidra naming scripts).
