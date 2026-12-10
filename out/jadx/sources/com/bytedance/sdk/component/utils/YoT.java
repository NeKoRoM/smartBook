package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes11.dex */
public class YoT {
    private static String AlY = "";

    /* JADX INFO: renamed from: Sg */
    private static int f64630Sg = 4;
    private static boolean YFl;

    /* JADX INFO: renamed from: tN */
    private static com.bytedance.sdk.component.YFl f64631tN;

    public static boolean AlY() {
        return YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public static String m57488Sg(String str, String str2) {
        if (TextUtils.isEmpty(AlY)) {
            return str;
        }
        return YFl(str2 + "]-[" + str);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57489Sg() {
        YFl = true;
        YFl(3);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57490Sg(String str) {
        if (YFl) {
            YFl("Logger", str);
        }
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

    public static void YFl(int i3) {
        f64630Sg = i3;
    }

    public static void YFl(String str) {
        AlY = str;
    }

    public static void YFl(String str, String str2) {
        if (f64631tN != null) {
            m57491tN(str);
        }
        if (YFl && str2 != null && f64630Sg <= 6) {
            Log.e(m57491tN(str), str2);
        }
    }

    public static void YFl(String str, String str2, String str3, Throwable th) {
        if (YFl) {
            YFl(m57488Sg(str, str2), str3, th);
        }
    }

    public static void YFl(String str, String str2, Throwable th) {
        if (f64631tN != null) {
            m57491tN(str);
        }
        if (YFl) {
            if (!(str2 == null && th == null) && f64630Sg <= 6) {
                Log.e(m57491tN(str), str2, th);
            }
        }
    }

    public static void YFl(String str, Object... objArr) {
        if (f64631tN != null) {
            m57491tN(str);
            YFl(objArr);
        }
        if (YFl && objArr != null && f64630Sg <= 6) {
            Log.e(m57491tN(str), YFl(objArr));
        }
    }

    public static boolean YFl() {
        return f64630Sg <= 3;
    }

    /* JADX INFO: renamed from: tN */
    public static String m57491tN(String str) {
        if (TextUtils.isEmpty(AlY)) {
            return str;
        }
        return YFl(C14170v8.i.f104246d + AlY + "]-[" + str + C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: tN */
    public static void m57492tN() {
        YFl = false;
        YFl(7);
    }
}
