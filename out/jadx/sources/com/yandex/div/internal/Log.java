package com.yandex.div.internal;

import com.yandex.div.logging.Severity;

/* JADX INFO: loaded from: classes8.dex */
public class Log {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f135486a;

    /* JADX INFO: renamed from: b */
    private static volatile Severity f135487b = Severity.VERBOSE;

    /* JADX INFO: renamed from: a */
    public static void m123252a(String str, String str2) {
        if (m123255d(Severity.DEBUG)) {
            android.util.Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m123253b(String str, String str2) {
        if (m123255d(Severity.ERROR)) {
            android.util.Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m123254c(String str, String str2, Throwable th) {
        if (m123255d(Severity.ERROR)) {
            android.util.Log.e(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: d */
    static boolean m123255d(Severity severity) {
        if (m123256e()) {
            return f135487b.m124213b(severity);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m123256e() {
        return f135486a;
    }

    /* JADX INFO: renamed from: f */
    public static void m123257f(String str, String str2) {
        if (m123255d(Severity.WARNING)) {
            android.util.Log.w(str, str2);
        }
    }
}
