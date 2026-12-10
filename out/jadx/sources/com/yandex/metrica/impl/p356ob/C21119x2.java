package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x2 */
/* JADX INFO: loaded from: classes13.dex */
public class C21119x2 {
    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: a */
    private Point m133368a(@NonNull Display display) {
        if (display != null) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getRealMetrics(displayMetrics);
                return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public C21092w2 m133369a(@NonNull Context context) {
        Point pointM133368a;
        int i3;
        int i4;
        float f3;
        Display display;
        try {
            if (C20345U2.m131417a(30)) {
                try {
                    display = context.getDisplay();
                } catch (Throwable unused) {
                    display = null;
                }
            } else {
                display = null;
            }
            if (display == null) {
                display = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            }
            pointM133368a = display != null ? m133368a(display) : null;
        } catch (Throwable unused2) {
        }
        if (pointM133368a == null) {
            return null;
        }
        int iMax = Math.max(pointM133368a.x, pointM133368a.y);
        int iMin = Math.min(pointM133368a.x, pointM133368a.y);
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            i3 = displayMetrics.densityDpi;
            try {
                f3 = displayMetrics.density;
                i4 = i3;
            } catch (Throwable unused3) {
                i4 = i3;
                f3 = 0.0f;
            }
        } catch (Throwable unused4) {
            i3 = 0;
        }
        return new C21092w2(iMax, iMin, i4, f3, C20523b2.m131837a(context, pointM133368a));
    }
}
