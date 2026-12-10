package com.apm.insight.p034l;

import android.util.Log;
import com.apm.insight.C3944i;

/* JADX INFO: renamed from: com.apm.insight.l.p */
/* JADX INFO: loaded from: classes13.dex */
public final class C3981p {
    /* JADX INFO: renamed from: a */
    public static void m45041a(Object obj) {
        if (C3944i.m44758i().isDebugMode()) {
            Log.i("npth", String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45042a(String str) {
        if (C3944i.m44758i().isDebugMode()) {
            Log.w("npth", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45043a(String str, Object obj) {
        if (C3944i.m44758i().isDebugMode()) {
            Log.i("npth", str + " " + obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45044a(String str, Object obj, Throwable th) {
        if (C3944i.m44758i().isDebugMode()) {
            Log.e("npth", str + " " + obj, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45045a(String str, Throwable th) {
        if (C3944i.m44758i().isDebugMode()) {
            Log.e("npth", str + " NPTH Catch Error", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45046a(Throwable th) {
        if (C3944i.m44758i().isDebugMode()) {
            Log.e("npth", "NPTH Catch Error", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m45047b(Object obj) {
        if (C3944i.m44758i().isDebugMode()) {
            Log.d("npth", String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m45048b(Throwable th) {
        if (C3944i.m44758i().isDebugMode()) {
            Log.w("npth", "NPTH Catch Error", th);
        }
    }
}
