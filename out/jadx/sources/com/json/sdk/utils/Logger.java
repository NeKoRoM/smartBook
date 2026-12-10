package com.json.sdk.utils;

import android.text.TextUtils;
import android.util.Log;
import com.json.C13947qf;

/* JADX INFO: loaded from: classes12.dex */
public class Logger {

    /* JADX INFO: renamed from: a */
    private static boolean f103560a;

    /* JADX INFO: renamed from: d */
    public static void m98222d(String str, String str2) {
        if (f103560a) {
            Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m98223d(String str, String str2, Throwable th) {
        if (f103560a) {
            Log.d(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m98224e(String str, String str2) {
        if (f103560a) {
            Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m98225e(String str, String str2, Throwable th) {
        if (f103560a) {
            Log.e(str, str2, th);
        }
    }

    public static void enableLogging(int i3) {
        f103560a = C13947qf.d.MODE_0.m97599a() != i3;
    }

    /* JADX INFO: renamed from: i */
    public static void m98226i(String str, String str2) {
        if (f103560a) {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m98227i(String str, String str2, Throwable th) {
        if (!f103560a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, str2, th);
    }

    /* JADX INFO: renamed from: v */
    public static void m98228v(String str, String str2) {
        if (f103560a) {
            Log.v(str, str2);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m98229v(String str, String str2, Throwable th) {
        if (f103560a) {
            Log.v(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m98230w(String str, String str2) {
        if (f103560a) {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m98231w(String str, String str2, Throwable th) {
        if (f103560a) {
            Log.w(str, str2, th);
        }
    }
}
