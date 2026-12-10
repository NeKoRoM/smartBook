package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.af */
/* JADX INFO: loaded from: classes11.dex */
public final class C16489af {

    /* JADX INFO: renamed from: a */
    public static boolean f123511a = true;

    /* JADX INFO: renamed from: b */
    public static boolean f123512b = true;

    /* JADX INFO: renamed from: c */
    public static boolean f123513c = true;

    /* JADX INFO: renamed from: d */
    public static boolean f123514d = false;

    /* JADX INFO: renamed from: e */
    public static boolean f123515e = true;

    /* JADX INFO: renamed from: f */
    public static boolean f123516f = false;

    /* JADX INFO: renamed from: g */
    public static boolean f123517g = true;

    /* JADX INFO: renamed from: h */
    public static boolean f123518h = true;

    static {
        if (MBridgeConstans.DEBUG) {
            return;
        }
        f123517g = false;
        f123511a = false;
        f123513c = false;
        f123518h = false;
        f123512b = false;
        f123516f = false;
        f123515e = false;
        f123514d = false;
    }

    /* JADX INFO: renamed from: a */
    private static String m112963a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return "MBRIDGE_" + str;
    }

    /* JADX INFO: renamed from: a */
    public static void m112964a(String str, String str2) {
        if (!f123511a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(m112963a(str), str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m112965a(String str, String str2, Throwable th) {
        if (!f123511a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(m112963a(str), str2, th);
    }

    /* JADX INFO: renamed from: a */
    public static void m112966a(String str, Throwable th) {
        if (!f123518h || th == null) {
            return;
        }
        Log.w(m112963a(str), th);
    }

    /* JADX INFO: renamed from: b */
    public static void m112967b(String str, String str2) {
        if (!f123512b || str2 == null) {
            return;
        }
        Log.e(m112963a(str), str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m112968b(String str, String str2, Throwable th) {
        if (!f123512b || str2 == null || th == null) {
            return;
        }
        Log.e(m112963a(str), str2, th);
    }

    /* JADX INFO: renamed from: c */
    public static void m112969c(String str, String str2) {
        if (!f123513c || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(m112963a(str), str2);
    }

    /* JADX INFO: renamed from: c */
    public static void m112970c(String str, String str2, Throwable th) {
        if (!f123518h || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(m112963a(str), str2, th);
    }

    /* JADX INFO: renamed from: d */
    public static void m112971d(String str, String str2) {
        if (!f123518h || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(m112963a(str), str2);
    }
}
