package com.applovin.impl;

import android.os.Looper;

/* JADX INFO: renamed from: com.applovin.impl.p6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4822p6 {

    /* JADX INFO: renamed from: a */
    private static final Thread f57348a = Looper.getMainLooper().getThread();

    /* JADX INFO: renamed from: a */
    public static void m50636a(String str, Object... objArr) {
        m50638a((Throwable) null, str, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static void m50637a(Throwable th) {
    }

    /* JADX INFO: renamed from: a */
    public static void m50638a(Throwable th, String str, Object... objArr) {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50639a(Object obj) {
        return m50640a(obj, "Null value not expected", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50640a(Object obj, String str, Object... objArr) {
        return m50642a(obj != null, str, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50641a(boolean z2) {
        return m50642a(z2, "Assertion failed", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50642a(boolean z2, String str, Object... objArr) {
        if (!z2) {
            m50636a(str, objArr);
        }
        return z2;
    }
}
