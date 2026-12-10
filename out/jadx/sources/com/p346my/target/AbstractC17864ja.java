package com.p346my.target;

import android.util.Log;

/* JADX INFO: renamed from: com.my.target.ja */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC17864ja {

    /* JADX INFO: renamed from: a */
    public static boolean f128336a;

    /* JADX INFO: renamed from: a */
    public static String m117086a(String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str3 = "";
        } else {
            str3 = str + ": ";
        }
        sb.append(str3);
        if (str2 == null) {
            str2 = "<empty log>";
        }
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m117087a(String str) {
        m117089b(null, str);
    }

    /* JADX INFO: renamed from: b */
    public static void m117088b(String str) {
        m117091c(null, str);
    }

    /* JADX INFO: renamed from: b */
    public static void m117089b(String str, String str2) {
        if (f128336a) {
            Log.d("[myTarget]", m117086a(str, str2));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m117090c(String str) {
        m117093d(null, str);
    }

    /* JADX INFO: renamed from: c */
    public static void m117091c(String str, String str2) {
        if (f128336a) {
            Log.e("[myTarget]", m117086a(str, str2));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m117092d(String str) {
        m117094e(null, str);
    }

    /* JADX INFO: renamed from: d */
    public static void m117093d(String str, String str2) {
        Log.i("[myTarget]", m117086a(str, str2));
    }

    /* JADX INFO: renamed from: e */
    public static void m117094e(String str, String str2) {
        if (f128336a) {
            Log.w("[myTarget]", m117086a(str, str2));
        }
    }
}
