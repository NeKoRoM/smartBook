package com.dynatrace.android.lifecycle.activitytracking.metrics;

import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes4.dex */
public final class ScreenMetricsUtility {

    /* JADX INFO: renamed from: a */
    private static final String f69050a = Global.f68522a + "DisplayMetricsUtility";

    /* JADX INFO: renamed from: a */
    public static Point m61591a(Display display) {
        Point point = new Point();
        display.getRealSize(point);
        return point;
    }

    /* JADX INFO: renamed from: b */
    public static DisplayMetrics m61592b(Display display) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealMetrics(displayMetrics);
        return displayMetrics;
    }
}
