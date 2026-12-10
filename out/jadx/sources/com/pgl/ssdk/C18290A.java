package com.pgl.ssdk;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: com.pgl.ssdk.A */
/* JADX INFO: loaded from: classes12.dex */
public class C18290A {

    /* JADX INFO: renamed from: a */
    public static int f130425a;

    /* JADX INFO: renamed from: b */
    public static int f130426b;

    /* JADX INFO: renamed from: c */
    public static int f130427c;

    /* JADX INFO: renamed from: a */
    private static void m119191a(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            f130425a = point.x;
            f130426b = point.y;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m119192b(Context context) {
        try {
            m119191a(context);
            if (context != null) {
                try {
                    new DisplayMetrics();
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    float f3 = displayMetrics.density;
                    f130427c = displayMetrics.densityDpi;
                } catch (Throwable unused) {
                }
            }
            new DisplayMetrics();
            float f4 = context.getResources().getDisplayMetrics().xdpi;
        } catch (Throwable unused2) {
        }
        return f130427c + "[<!>]" + f130425a + StringUtils.COMMA + f130426b + "[<!>]";
    }
}
