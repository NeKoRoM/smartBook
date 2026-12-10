package com.p346my.tracker.obfuscated;

import android.util.Log;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.z0 */
/* JADX INFO: loaded from: classes12.dex */
public final class C18276z0 {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f130354a;

    /* JADX INFO: renamed from: a */
    public static void m119114a(String str) {
        if (f130354a) {
            if (str == null) {
                str = "null";
            }
            Log.d("[myTracker]", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m119115a(String str, Throwable th) {
        if (f130354a) {
            if (str == null) {
                str = "null";
            }
            Log.d("[myTracker]", str, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m119116a(boolean z2) {
        f130354a = z2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m119117a() {
        return f130354a;
    }

    /* JADX INFO: renamed from: b */
    public static void m119118b(String str) {
        if (f130354a) {
            if (str == null) {
                str = "null";
            }
            Log.e("[myTracker]", str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m119119b(String str, Throwable th) {
        if (f130354a) {
            if (str == null) {
                str = "null";
            }
            Log.e("[myTracker]", str, th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m119120c(String str) {
        if (str == null) {
            str = "null";
        }
        Log.i("[myTracker]", str);
    }
}
