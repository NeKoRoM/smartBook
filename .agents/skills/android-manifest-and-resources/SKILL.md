---
name: android-manifest-and-resources
description: >-
  Use when inspecting AndroidManifest.xml, permissions, exported IPC components,
  deep links, network security configs, resources, or Smali bytecode in an APK.
---

# Android Manifest, Resources & Smali Analysis

## Overview

`AndroidManifest.xml` inside an APK is binary AXML, not plain XML. Decode it
with `apktool` or `aapt2` before reading component declarations, permissions,
and attack surface boundaries.

## Decoding Manifest & Resources

### Fast metadata-only decode (skips DEX disassembly)
```bash
apktool d --no-src -f <app.apk> -o out/apktool-meta
```

### Full decode including Smali
```bash
apktool d -f <app.apk> -o out/apktool-full
```

### Raw AXML dump without full unpack (if `aapt2` is installed)
```bash
aapt2 dump xmltree <app.apk> --file AndroidManifest.xml
aapt2 dump badging <app.apk>
```

## Security & Architecture Checklist

Inspect the decoded `AndroidManifest.xml` and `res/xml/` systematically:

1. **Application flags**
   - `android:debuggable="true"` (exposes JDWP debugging in release builds)
   - `android:allowBackup="true"` (allows `adb backup` extraction unless restricted)
   - `android:usesCleartextTraffic="true"` and `android:networkSecurityConfig`

2. **Network Security Config (`res/xml/network_security_config.xml`)**
   - Check `<base-config>` and `<domain-config>` for `cleartextTrafficPermitted`.
   - Check `<trust-anchors>` (system vs user CAs) and `<pin-set>` certificate pins.

3. **Exported IPC Surface**
   Audit every component where `android:exported="true"` or an `<intent-filter>` is declared without a `signature`-level `android:permission`:
   - `<activity>` / `<activity-alias>`: Deep links (`<data android:scheme=... android:host=...>`), App Links (`android:autoVerify="true"`), WebView launch targets.
   - `<service>`: Bound/started services exposed to third-party apps.
   - `<receiver>`: Broadcast receivers accepting unauthenticated implicit intents.
   - `<provider>`: Content providers (`readPermission`, `writePermission`, `grantUriPermissions`, `<path-permission>`).

4. **Embedded Assets & Configurations**
   - `res/values/strings.xml`: Endpoints, Firebase config (`google_app_id`, `firebase_database_url`), feature flags.
   - `assets/`: Local databases, HTML/JS WebView bundles, protobuf schemas, config JSON/YAML files.

## Reading Smali (When JADX Fails)

When `jadx` fails to decompile a method (`// JADX INFO: Access modifiers changed` or `Code restructuring failed`), locate the corresponding `.smali` file in `out/apktool-full/smali*/`:
- Method signatures use JVM descriptors: `(Ljava/lang/String;I)Z`.
- Registers `p0..pN` hold parameters (`p0` is `this` for instance methods); `v0..vM` hold locals.
- Trace `invoke-virtual`, `invoke-static`, `invoke-direct`, `const-string`, and `iput`/`iget` instructions to reconstruct control flow accurately.

## Verification

Confirm analysis by verifying:
- `AndroidManifest.xml` is decoded as valid readable XML.
- Every exported component has its intent filters and required permissions documented.
