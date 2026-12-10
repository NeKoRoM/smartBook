---
name: android-dynamic-instrumentation
description: >-
  Use when observing runtime behavior, method calls, storage writes, or network
  traffic of an authorized Android application on an emulator or test device
  using adb, Frida, or Objection.
---

# Android Dynamic Instrumentation (Authorized Testing)

## Overview

Static analysis shows what code exists; dynamic instrumentation verifies what an
application actually executes, stores, and transmits at runtime in a controlled
emulator or authorized test device (aligned with OWASP MASTG verification).

> Only run dynamic instrumentation against applications you own or have explicit
> authorization to audit.

## 1. Test Device & ADB Preparation

Verify connected device, ABI, and target package state:
```bash
adb devices -l
adb shell getprop ro.product.cpu.abi
adb shell pm list packages | grep -i <keyword>
```

Check app sandbox storage on a debug/rooted test device (MASVS-STORAGE verification):
```bash
adb shell "su -c 'ls -la /data/data/<package_name>/shared_prefs /data/data/<package_name>/databases'"
```

Capture filtered application logs:
```bash
adb logcat --pid="$(adb shell pidof -s <package_name>)"
```

## 2. Frida Server & Session Attachment

1. Confirm host `frida --version` matches the `frida-server` binary running on the test device.
2. Check active processes:
   ```bash
   frida-ps -Uai
   ```
3. Spawn and trace a target app with a read-only observation script:
   ```bash
   frida -U -f <package_name> -l observe.js
   ```

## 3. Non-Destructive Runtime Tracing Patterns

### Tracing Java/Kotlin method arguments and return values
```javascript
Java.perform(() => {
  const Target = Java.use("com.example.network.ApiClient");
  Target.buildRequest.implementation = function (endpoint, headers) {
    console.log(`[ApiClient.buildRequest] endpoint=${endpoint}`);
    return this.buildRequest(endpoint, headers);
  };
});
```

### Tracing native `.so` calls (`Interceptor.attach`)
```javascript
const libName = "libnative-lib.so";
const sym = Module.findExportByName(libName, "Java_com_example_Crypto_digest");
if (sym) {
  Interceptor.attach(sym, {
    onEnter(args) {
      console.log(`[native] entered ${libName} arg2=${args[2]}`);
    },
    onLeave(retval) {
      console.log(`[native] retval=${retval}`);
    }
  });
}
```

## 4. Objection Sandbox Inspection

For quick OWASP MASVS runtime checks without writing custom scripts:
```bash
objection -g <package_name> explore
```
Useful inspection commands inside Objection:
- `env`: Print app sandbox paths (`filesDir`, `cacheDir`, `externalCacheDir`).
- `android keystore list`: Inspect hardware/software Keystore aliases.
- `android hooking list classes`: Search loaded classes at runtime.

## Verification

Confirm dynamic findings by recording:
- Device model, Android API level, and ABI used during verification.
- Exact class/method or filesystem path observed at runtime alongside `logcat` or Frida output.
