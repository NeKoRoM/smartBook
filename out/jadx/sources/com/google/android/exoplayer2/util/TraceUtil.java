package com.google.android.exoplayer2.util;

import android.os.Trace;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class TraceUtil {
    /* JADX INFO: renamed from: a */
    public static void m73948a(String str) {
        if (Util.f80617a >= 18) {
            m73949b(str);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m73949b(String str) {
        Trace.beginSection(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m73950c() {
        if (Util.f80617a >= 18) {
            m73951d();
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m73951d() {
        Trace.endSection();
    }
}
