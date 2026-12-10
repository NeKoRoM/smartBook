package com.dynatrace.android.lifecycle.activitytracking;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetrics;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetricsCollector;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetricsUtility;

/* JADX INFO: loaded from: classes.dex */
public class ActivityScreenMetricsCollector implements ScreenMetricsCollector {
    @Override // com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetricsCollector
    /* JADX INFO: renamed from: a */
    public ScreenMetrics mo61577a(Activity activity) {
        ScreenMetrics.Builder builder = new ScreenMetrics.Builder();
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        if (Build.VERSION.SDK_INT <= 29) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetricsM61592b = ScreenMetricsUtility.m61592b(defaultDisplay);
            builder.m61588g(displayMetricsM61592b.density);
            builder.m61587f(displayMetricsM61592b.densityDpi);
            Point pointM61591a = ScreenMetricsUtility.m61591a(defaultDisplay);
            builder.m61590i(pointM61591a.x);
            builder.m61589h(pointM61591a.y);
        } else {
            Rect bounds = windowManager.getMaximumWindowMetrics().getBounds();
            builder.m61590i(bounds.width());
            builder.m61589h(bounds.height());
            int i3 = activity.getResources().getConfiguration().densityDpi;
            builder.m61588g(i3 / 160.0f);
            builder.m61587f(i3);
        }
        return builder.m61586e();
    }
}
