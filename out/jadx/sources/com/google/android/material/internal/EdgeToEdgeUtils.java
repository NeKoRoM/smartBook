package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.WindowCompat;
import com.google.android.material.color.MaterialColors;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class EdgeToEdgeUtils {
    /* JADX INFO: renamed from: a */
    public static void m76881a(Window window, boolean z2, Integer num, Integer num2) {
        boolean z3 = num == null || num.intValue() == 0;
        boolean z4 = num2 == null || num2.intValue() == 0;
        if (z3 || z4) {
            int iM75899b = MaterialColors.m75899b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z3) {
                num = Integer.valueOf(iM75899b);
            }
            if (z4) {
                num2 = Integer.valueOf(iM75899b);
            }
        }
        WindowCompat.m28143b(window, !z2);
        int iM76883c = m76883c(window.getContext(), z2);
        int iM76882b = m76882b(window.getContext(), z2);
        window.setStatusBarColor(iM76883c);
        window.setNavigationBarColor(iM76882b);
        m76886f(window, m76884d(iM76883c, MaterialColors.m75906i(num.intValue())));
        m76885e(window, m76884d(iM76882b, MaterialColors.m75906i(num2.intValue())));
    }

    /* JADX INFO: renamed from: b */
    private static int m76882b(Context context, boolean z2) {
        if (z2 && Build.VERSION.SDK_INT < 27) {
            return ColorUtils.m27088o(MaterialColors.m75899b(context, R.attr.navigationBarColor, -16777216), 128);
        }
        if (z2) {
            return 0;
        }
        return MaterialColors.m75899b(context, R.attr.navigationBarColor, -16777216);
    }

    /* JADX INFO: renamed from: c */
    private static int m76883c(Context context, boolean z2) {
        if (z2 && Build.VERSION.SDK_INT < 23) {
            return ColorUtils.m27088o(MaterialColors.m75899b(context, R.attr.statusBarColor, -16777216), 128);
        }
        if (z2) {
            return 0;
        }
        return MaterialColors.m75899b(context, R.attr.statusBarColor, -16777216);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m76884d(int i3, boolean z2) {
        return MaterialColors.m75906i(i3) || (i3 == 0 && z2);
    }

    /* JADX INFO: renamed from: e */
    public static void m76885e(Window window, boolean z2) {
        WindowCompat.m28142a(window, window.getDecorView()).m28263c(z2);
    }

    /* JADX INFO: renamed from: f */
    public static void m76886f(Window window, boolean z2) {
        WindowCompat.m28142a(window, window.getDecorView()).m28264d(z2);
    }
}
