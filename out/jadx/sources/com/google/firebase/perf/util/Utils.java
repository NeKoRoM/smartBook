package com.google.firebase.perf.util;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.firebase.perf.logging.AndroidLogger;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes12.dex */
public class Utils {

    /* JADX INFO: renamed from: a */
    private static Boolean f91723a;

    /* JADX INFO: renamed from: a */
    public static void m86095a(boolean z2, String str) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m86096b(Context context) {
        Boolean bool = f91723a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("firebase_performance_logcat_enabled", false));
            f91723a = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (PackageManager.NameNotFoundException | NullPointerException e3) {
            AndroidLogger.m85770e().m85771a("No perf logcat meta data found " + e3.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m86097c(long j3) {
        if (j3 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j3 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j3;
    }

    /* JADX INFO: renamed from: d */
    public static String m86098d(String str) {
        HttpUrl httpUrl = HttpUrl.parse(str);
        return httpUrl != null ? httpUrl.newBuilder().username("").password("").query(null).fragment(null).toString() : str;
    }

    /* JADX INFO: renamed from: e */
    public static String m86099e(String str, int i3) {
        HttpUrl httpUrl;
        int iLastIndexOf;
        if (str.length() <= i3) {
            return str;
        }
        if (str.charAt(i3) != '/' && (httpUrl = HttpUrl.parse(str)) != null) {
            return (httpUrl.encodedPath().lastIndexOf(47) < 0 || (iLastIndexOf = str.lastIndexOf(47, i3 + (-1))) < 0) ? str.substring(0, i3) : str.substring(0, iLastIndexOf);
        }
        return str.substring(0, i3);
    }
}
