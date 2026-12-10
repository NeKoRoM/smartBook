package com.fingerprintjs.android.fingerprint.tools;

import com.fingerprintjs.android.fingerprint.Fingerprinter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;", "added", "removed", "", "a", "(Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;Lcom/fingerprintjs/android/fingerprint/Fingerprinter$Version;)Z", "fingerprint_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class IdentificationVersionExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m66473a(Fingerprinter.Version version, Fingerprinter.Version added, Fingerprinter.Version version2) {
        Intrinsics.m151744j(version, "<this>");
        Intrinsics.m151744j(added, "added");
        return version.getIntValue() >= added.getIntValue() && (version2 == null || version.getIntValue() < version2.getIntValue());
    }
}
