package com.google.firebase.tracing;

import android.os.Trace;

/* JADX INFO: loaded from: classes5.dex */
public final class FirebaseTrace {
    /* JADX INFO: renamed from: a */
    public static void m87055a() {
        Trace.endSection();
    }

    /* JADX INFO: renamed from: b */
    public static void m87056b(String str) {
        Trace.beginSection(str);
    }
}
