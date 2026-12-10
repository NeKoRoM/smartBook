package io.appmetrica.analytics.impl;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qi */
/* JADX INFO: loaded from: classes13.dex */
public final class C24399qi {
    /* JADX INFO: renamed from: a */
    public static ScreenInfo m145733a(Context context) {
        Point point;
        int i3;
        float f3;
        Display display;
        try {
            if (AndroidUtils.isApiAchieved(30)) {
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
            point = display != null ? (Point) SystemServiceUtils.accessSystemServiceSafely(display, "getting display metrics", "Display", new C24373pi()) : null;
        } catch (Throwable unused2) {
        }
        if (point == null) {
            return null;
        }
        int iMax = Math.max(point.x, point.y);
        int iMin = Math.min(point.x, point.y);
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            i3 = displayMetrics.densityDpi;
            try {
                f3 = displayMetrics.density;
            } catch (Throwable unused3) {
                f3 = 0.0f;
            }
        } catch (Throwable unused4) {
            i3 = 0;
        }
        return new ScreenInfo(iMax, iMin, i3, f3);
    }
}
