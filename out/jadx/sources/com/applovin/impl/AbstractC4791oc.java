package com.applovin.impl;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: com.applovin.impl.oc */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC4791oc {

    /* JADX INFO: renamed from: a */
    private static int f57144a = 0;

    /* JADX INFO: renamed from: b */
    private static boolean f57145b = true;

    /* JADX INFO: renamed from: a */
    private static String m50443a(String str, Throwable th) {
        String strM50444a = m50444a(th);
        if (TextUtils.isEmpty(strM50444a)) {
            return str;
        }
        return str + "\n  " + strM50444a.replace("\n", "\n  ") + '\n';
    }

    /* JADX INFO: renamed from: a */
    public static String m50444a(Throwable th) {
        if (th == null) {
            return null;
        }
        if (m50449b(th)) {
            return "UnknownHostException (no network)";
        }
        return !f57145b ? th.getMessage() : Log.getStackTraceString(th).trim().replace("\t", "    ");
    }

    /* JADX INFO: renamed from: a */
    public static void m50445a(String str, String str2) {
        if (f57144a == 0) {
            Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m50446a(String str, String str2, Throwable th) {
        m50447b(str, m50443a(str2, th));
    }

    /* JADX INFO: renamed from: b */
    public static void m50447b(String str, String str2) {
        if (f57144a <= 3) {
            Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m50448b(String str, String str2, Throwable th) {
        m50450c(str, m50443a(str2, th));
    }

    /* JADX INFO: renamed from: b */
    private static boolean m50449b(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static void m50450c(String str, String str2) {
        if (f57144a <= 1) {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m50451c(String str, String str2, Throwable th) {
        m50452d(str, m50443a(str2, th));
    }

    /* JADX INFO: renamed from: d */
    public static void m50452d(String str, String str2) {
        if (f57144a <= 2) {
            Log.w(str, str2);
        }
    }
}
