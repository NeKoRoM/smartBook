#!/usr/bin/env python3
"""Zero-dependency Android package (APK/AAB/XAPK) triage and fingerprinting."""

from __future__ import annotations

import argparse
import json
import sys
import zipfile
from dataclasses import asdict, dataclass
from pathlib import Path
from typing import Literal

FrameworkName = Literal[
    "Native-Java-Kotlin",
    "Flutter",
    "React-Native",
    "Unity",
    "Xamarin-MAUI",
]

APK_SIG_BLOCK_MAGIC = b"APK Sig Block 42"


@dataclass(frozen=True)
class TriageReport:
    """Structured triage result for an Android archive."""

    path: str
    size_bytes: int
    container_type: str
    entry_count: int
    has_manifest: bool
    dex_files: list[str]
    abis: list[str]
    native_libs: dict[str, list[str]]
    frameworks: list[FrameworkName]
    v1_signature_files: list[str]
    has_apk_sig_block_v2_v3: bool
    split_apks: list[str]


@dataclass(frozen=True)
class TriageError:
    """Typed error returned when triage cannot inspect a file."""

    error: str
    path: str


TriageResult = TriageReport | TriageError


def detect_apk_sig_block(file_path: Path) -> bool:
    """Check whether the APK contains an APK Signing Block v2/v3 marker."""
    if not file_path.is_file():
        return False

    file_size = file_path.stat().st_size
    if file_size < len(APK_SIG_BLOCK_MAGIC):
        return False

    tail_size = min(file_size, 512 * 1024)
    with file_path.open("rb") as handle:
        handle.seek(max(0, file_size - tail_size))
        tail_bytes = handle.read(tail_size)
    return APK_SIG_BLOCK_MAGIC in tail_bytes


def classify_container(suffix: str, names: list[str]) -> str:
    """Infer package container format from extension and internal entries."""
    lower_names = {name.lower() for name in names}
    if suffix == ".aab" or "base/manifest/androidmanifest.xml" in lower_names:
        return "aab"
    if suffix in {".xapk", ".apkm"} or any(name.endswith(".apk") for name in lower_names):
        return "split-bundle"
    if suffix == ".apk" or "androidmanifest.xml" in lower_names:
        return "apk"
    return "zip-archive"


def detect_frameworks(names: list[str], so_basenames: set[str]) -> list[FrameworkName]:
    """Identify application frameworks from archive entries and .so names."""
    lower_names = [name.lower() for name in names]
    detected: list[FrameworkName] = []

    is_flutter = (
        "libflutter.so" in so_basenames
        or "libapp.so" in so_basenames
        or any(name.startswith("assets/flutter_assets/") for name in lower_names)
    )
    if is_flutter:
        detected.append("Flutter")

    is_react_native = (
        "assets/index.android.bundle" in lower_names
        or "libreactnativejni.so" in so_basenames
        or "libhermes.so" in so_basenames
        or "libjsc.so" in so_basenames
    )
    if is_react_native:
        detected.append("React-Native")

    is_unity = (
        "libunity.so" in so_basenames
        or "libil2cpp.so" in so_basenames
        or any(name.startswith("assets/bin/data/") for name in lower_names)
    )
    if is_unity:
        detected.append("Unity")

    is_xamarin = (
        "libmonodroid.so" in so_basenames
        or "libmonosgen-2.0.so" in so_basenames
        or any(name.startswith("assemblies/") and name.endswith(".dll") for name in lower_names)
    )
    if is_xamarin:
        detected.append("Xamarin-MAUI")

    has_dex = any(name.endswith(".dex") for name in lower_names)
    if has_dex and not detected:
        detected.append("Native-Java-Kotlin")
    elif has_dex and "Native-Java-Kotlin" not in detected:
        detected.append("Native-Java-Kotlin")

    return detected


def extract_native_libs(names: list[str]) -> dict[str, list[str]]:
    """Group native .so libraries by ABI directory."""
    grouped: dict[str, list[str]] = {}
    for entry in names:
        parts = entry.split("/")
        if len(parts) >= 3 and parts[0] == "lib" and entry.endswith(".so"):
            abi = parts[1]
            lib_name = parts[-1]
            grouped.setdefault(abi, [])
            if lib_name not in grouped[abi]:
                grouped[abi].append(lib_name)
    for abi in grouped:
        grouped[abi].sort()
    return dict(sorted(grouped.items()))


def triage_package(target: Path) -> TriageResult:
    """Inspect an Android package archive without unpacking it to disk."""
    if not target.exists():
        return TriageError(error="File does not exist", path=str(target))
    if not target.is_file():
        return TriageError(error="Target is not a file", path=str(target))
    if not zipfile.is_zipfile(target):
        return TriageError(error="File is not a valid ZIP/APK archive", path=str(target))

    with zipfile.ZipFile(target, "r") as archive:
        names = archive.namelist()

    native_libs = extract_native_libs(names)
    so_basenames = {lib for libs in native_libs.values() for lib in libs}
    dex_files = sorted(name for name in names if name.endswith(".dex") and "/" not in name)
    if not dex_files:
        dex_files = sorted(name for name in names if name.endswith(".dex"))

    v1_sigs = sorted(
        name
        for name in names
        if name.startswith("META-INF/")
        and name.upper().endswith((".RSA", ".DSA", ".EC"))
    )
    split_apks = sorted(name for name in names if name.lower().endswith(".apk"))
    has_manifest = any(
        name in {"AndroidManifest.xml", "base/manifest/AndroidManifest.xml"}
        for name in names
    )

    return TriageReport(
        path=str(target),
        size_bytes=target.stat().st_size,
        container_type=classify_container(target.suffix.lower(), names),
        entry_count=len(names),
        has_manifest=has_manifest,
        dex_files=dex_files,
        abis=sorted(native_libs.keys()),
        native_libs=native_libs,
        frameworks=detect_frameworks(names, so_basenames),
        v1_signature_files=v1_sigs,
        has_apk_sig_block_v2_v3=detect_apk_sig_block(target),
        split_apks=split_apks,
    )


def format_report_text(report: TriageReport) -> str:
    """Format a triage report as a readable terminal summary."""
    lines = [
        f"Package: {report.path}",
        f"Container: {report.container_type} ({report.size_bytes} bytes, {report.entry_count} entries)",
        f"Manifest present: {report.has_manifest}",
        f"Frameworks: {', '.join(report.frameworks) if report.frameworks else 'Unknown'}",
        f"DEX files ({len(report.dex_files)}): {', '.join(report.dex_files) if report.dex_files else 'None'}",
        f"ABIs: {', '.join(report.abis) if report.abis else 'None (platform-independent)'}",
        f"Signatures: v1={len(report.v1_signature_files)}, v2/v3_block={report.has_apk_sig_block_v2_v3}",
    ]
    for abi, libs in report.native_libs.items():
        lines.append(f"  lib/{abi} ({len(libs)}): {', '.join(libs)}")
    if report.split_apks:
        lines.append(f"Split APKs ({len(report.split_apks)}): {', '.join(report.split_apks)}")
    return "\n".join(lines)


def main(argv: list[str] | None = None) -> int:
    """CLI entrypoint for APK triage."""
    parser = argparse.ArgumentParser(description="Fingerprint an Android APK/AAB/XAPK archive.")
    parser.add_argument("package", type=Path, help="Path to the Android package file")
    parser.add_argument("--json", action="store_true", help="Emit JSON output")
    args = parser.parse_args(argv)

    result = triage_package(args.package)
    if isinstance(result, TriageError):
        if args.json:
            print(json.dumps(asdict(result), indent=2))
        else:
            print(f"ERROR: {result.error} ({result.path})", file=sys.stderr)
        return 1

    if args.json:
        print(json.dumps(asdict(result), indent=2))
    else:
        print(format_report_text(result))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
