package com.google.android.datatransport.runtime.logging;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public final class Logging {
    /* JADX INFO: renamed from: a */
    private static String m66901a(String str, String str2) {
        String str3 = str + str2;
        return str3.length() > 23 ? str3.substring(0, 23) : str3;
    }

    /* JADX INFO: renamed from: b */
    public static void m66902b(String str, String str2, Object obj) {
        String strM66905e = m66905e(str);
        if (Log.isLoggable(strM66905e, 3)) {
            Log.d(strM66905e, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m66903c(String str, String str2, Object... objArr) {
        String strM66905e = m66905e(str);
        if (Log.isLoggable(strM66905e, 3)) {
            Log.d(strM66905e, String.format(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m66904d(String str, String str2, Throwable th) {
        String strM66905e = m66905e(str);
        if (Log.isLoggable(strM66905e, 6)) {
            Log.e(strM66905e, str2, th);
        }
    }

    /* JADX INFO: renamed from: e */
    private static String m66905e(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return m66901a("TRuntime.", str);
        }
        return "TRuntime." + str;
    }

    /* JADX INFO: renamed from: f */
    public static void m66906f(String str, String str2, Object obj) {
        String strM66905e = m66905e(str);
        if (Log.isLoggable(strM66905e, 4)) {
            Log.i(strM66905e, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m66907g(String str, String str2, Object obj) {
        String strM66905e = m66905e(str);
        if (Log.isLoggable(strM66905e, 5)) {
            Log.w(strM66905e, String.format(str2, obj));
        }
    }
}
