package com.bytedance.sdk.component.adexpress.AlY;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.C6133qO;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class qsH {
    private static boolean YFl;

    private static float AlY(Context context) {
        try {
            if (YFl) {
                Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.DisplayMetrics");
                Method declaredMethod = clsLoadClass.getDeclaredMethod("getDeviceDensity", null);
                declaredMethod.setAccessible(true);
                return ((Integer) declaredMethod.invoke(clsLoadClass, null)).intValue() / 160.0f;
            }
        } catch (Exception unused) {
        }
        return context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: Sg */
    public static int m56894Sg(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN().mo57053Sg();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* JADX INFO: renamed from: Sg */
    public static int m56895Sg(Context context, float f3) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN().mo57053Sg();
        }
        float fAlY = AlY(context);
        if (fAlY <= 0.0f) {
            fAlY = 1.0f;
        }
        return (int) ((f3 / fAlY) + 0.5f);
    }

    public static float YFl(Context context, float f3) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN().mo57053Sg();
        }
        return (f3 * AlY(context)) + 0.5f;
    }

    public static int YFl(float f3, float f4, float f5, float f6) {
        return (((int) ((f3 * 255.0f) + 0.5f)) << 24) | (((int) ((f4 * 255.0f) + 0.5f)) << 16) | (((int) ((f5 * 255.0f) + 0.5f)) << 8) | ((int) ((f6 * 255.0f) + 0.5f));
    }

    public static int YFl(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN().mo57053Sg();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    private static String YFl(String str) {
        str.hashCode();
        switch (str) {
            case "ar":
                return "aa";
            case "ja":
                return "japan";
            case "ko":
                return "korea";
            case "ms":
                return "my";
            case "zh":
                return "cn";
            default:
                return str;
        }
    }

    /* JADX INFO: renamed from: tN */
    public static float m56896tN(Context context, float f3) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN().mo57053Sg();
        }
        return f3 * AlY(context);
    }

    /* JADX INFO: renamed from: tN */
    public static String m56897tN(Context context) {
        String language;
        try {
            Locale locale = Build.VERSION.SDK_INT >= 24 ? C6133qO.m57504Sg(context).getConfiguration().getLocales().get(0) : Locale.getDefault();
            language = locale.getLanguage();
            try {
                if (locale.getCountry().equals("TW")) {
                    language = "zhHant";
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            language = "";
        }
        return YFl(language);
    }
}
