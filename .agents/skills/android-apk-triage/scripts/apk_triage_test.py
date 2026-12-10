#!/usr/bin/env python3
"""Unit tests for apk_triage.py using synthetic ZIP/APK fixtures."""

from __future__ import annotations

import json
import tempfile
import unittest
import zipfile
from pathlib import Path

from apk_triage import (
    APK_SIG_BLOCK_MAGIC,
    TriageError,
    TriageReport,
    main,
    triage_package,
)


def build_synthetic_archive(
    dest: Path,
    entries: dict[str, bytes],
    append_sig_magic: bool = False,
) -> Path:
    """Create a synthetic APK/ZIP archive on disk for testing."""
    with zipfile.ZipFile(dest, "w") as archive:
        for name, content in entries.items():
            archive.writestr(name, content)
    if append_sig_magic:
        with dest.open("ab") as handle:
            handle.write(b"\x00" * 16 + APK_SIG_BLOCK_MAGIC + b"\x00" * 8)
    return dest


class ApkTriageTest(unittest.TestCase):
    """Verify framework detection, native library grouping, and error handling."""

    def test_native_kotlin_apk_with_jni(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            apk = build_synthetic_archive(
                Path(tmp) / "native.apk",
                {
                    "AndroidManifest.xml": b"axml",
                    "classes.dex": b"dex1",
                    "classes2.dex": b"dex2",
                    "lib/arm64-v8a/libcrypto.so": b"elf",
                    "lib/arm64-v8a/libbridge.so": b"elf",
                    "META-INF/CERT.RSA": b"sig",
                },
                append_sig_magic=True,
            )
            result = triage_package(apk)
            self.assertIsInstance(result, TriageReport)
            assert isinstance(result, TriageReport)
            self.assertEqual(result.container_type, "apk")
            self.assertTrue(result.has_manifest)
            self.assertEqual(result.dex_files, ["classes.dex", "classes2.dex"])
            self.assertEqual(result.abis, ["arm64-v8a"])
            self.assertEqual(
                result.native_libs["arm64-v8a"],
                ["libbridge.so", "libcrypto.so"],
            )
            self.assertEqual(result.frameworks, ["Native-Java-Kotlin"])
            self.assertEqual(result.v1_signature_files, ["META-INF/CERT.RSA"])
            self.assertTrue(result.has_apk_sig_block_v2_v3)

    def test_flutter_apk_detection(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            apk = build_synthetic_archive(
                Path(tmp) / "flutter.apk",
                {
                    "AndroidManifest.xml": b"axml",
                    "classes.dex": b"dex",
                    "lib/arm64-v8a/libflutter.so": b"elf",
                    "lib/arm64-v8a/libapp.so": b"elf",
                    "assets/flutter_assets/kernel_blob.bin": b"blob",
                },
            )
            result = triage_package(apk)
            assert isinstance(result, TriageReport)
            self.assertIn("Flutter", result.frameworks)
            self.assertIn("Native-Java-Kotlin", result.frameworks)

    def test_react_native_hermes_and_unity_detection(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            rn_apk = build_synthetic_archive(
                Path(tmp) / "rn.apk",
                {
                    "AndroidManifest.xml": b"axml",
                    "classes.dex": b"dex",
                    "assets/index.android.bundle": b"hermes",
                    "lib/arm64-v8a/libhermes.so": b"elf",
                },
            )
            rn_result = triage_package(rn_apk)
            assert isinstance(rn_result, TriageReport)
            self.assertIn("React-Native", rn_result.frameworks)

            unity_apk = build_synthetic_archive(
                Path(tmp) / "unity.apk",
                {
                    "AndroidManifest.xml": b"axml",
                    "classes.dex": b"dex",
                    "lib/arm64-v8a/libunity.so": b"elf",
                    "lib/arm64-v8a/libil2cpp.so": b"elf",
                    "assets/bin/Data/Managed/Metadata/global-metadata.dat": b"meta",
                },
            )
            unity_result = triage_package(unity_apk)
            assert isinstance(unity_result, TriageReport)
            self.assertIn("Unity", unity_result.frameworks)

    def test_missing_or_invalid_file_returns_error(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            missing = Path(tmp) / "does-not-exist.apk"
            missing_result = triage_package(missing)
            self.assertIsInstance(missing_result, TriageError)
            self.assertEqual(main([str(missing)]), 1)

            not_zip = Path(tmp) / "bad.apk"
            not_zip.write_text("plain text", encoding="utf-8")
            bad_result = triage_package(not_zip)
            self.assertIsInstance(bad_result, TriageError)
            self.assertEqual(main(["--json", str(not_zip)]), 1)

    def test_cli_json_output(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            apk = build_synthetic_archive(
                Path(tmp) / "app.xapk",
                {"base.apk": b"zip", "config.arm64_v8a.apk": b"zip"},
            )
            result = triage_package(apk)
            assert isinstance(result, TriageReport)
            self.assertEqual(result.container_type, "split-bundle")
            self.assertEqual(result.split_apks, ["base.apk", "config.arm64_v8a.apk"])
            payload = json.dumps(result.split_apks)
            self.assertIn("base.apk", payload)


if __name__ == "__main__":
    unittest.main()
