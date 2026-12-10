package com.google.firebase.perf.logging;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
class LogWrapper {

    /* JADX INFO: renamed from: a */
    private static LogWrapper f91481a;

    private LogWrapper() {
    }

    /* JADX INFO: renamed from: c */
    public static synchronized LogWrapper m85785c() {
        try {
            if (f91481a == null) {
                f91481a = new LogWrapper();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f91481a;
    }

    /* JADX INFO: renamed from: a */
    void m85786a(String str) {
        Log.d("FirebasePerformance", str);
    }

    /* JADX INFO: renamed from: b */
    void m85787b(String str) {
        Log.e("FirebasePerformance", str);
    }

    /* JADX INFO: renamed from: d */
    void m85788d(String str) {
        Log.i("FirebasePerformance", str);
    }

    /* JADX INFO: renamed from: e */
    void m85789e(String str) {
        Log.w("FirebasePerformance", str);
    }
}
