package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import android.util.Log;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes11.dex */
public class aIu {
    private static boolean YFl;

    /* JADX INFO: renamed from: Sg */
    public static void m60147Sg() {
        YFl = false;
    }

    /* JADX INFO: renamed from: Sg */
    public static void m60148Sg(String str, String str2) {
        if (YFl && str2 != null) {
            Log.e(YFl(str), str2);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m60149Sg(String str, String str2, Object... objArr) {
        m60150Sg(m60151tN(str, str2), objArr);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m60150Sg(String str, Object... objArr) {
        if (YFl && objArr != null) {
            Log.e(YFl(str), YFl(objArr));
        }
    }

    private static String YFl(String str) {
        if (TextUtils.isEmpty("PangleSDK-6304")) {
            return str;
        }
        return YFl("[PangleSDK-6304]-[" + str + C14170v8.i.f104248e);
    }

    private static String YFl(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                sb.append(obj.toString());
            } else {
                sb.append(" null ");
            }
            sb.append(" ");
        }
        return sb.toString();
    }

    public static void YFl() {
        YFl = true;
    }

    public static void YFl(String str, String str2) {
        if (YFl && str2 != null) {
            Log.d(YFl(str), str2);
        }
    }

    public static void YFl(String str, String str2, Object... objArr) {
        YFl(m60151tN(str, str2), objArr);
    }

    public static void YFl(String str, Object... objArr) {
        if (YFl && objArr != null) {
            Log.d(YFl(str), YFl(objArr));
        }
    }

    /* JADX INFO: renamed from: tN */
    private static String m60151tN(String str, String str2) {
        if (TextUtils.isEmpty("PangleSDK-6304")) {
            return str;
        }
        return YFl(str2 + "]-[" + str);
    }
}
