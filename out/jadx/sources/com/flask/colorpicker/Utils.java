package com.flask.colorpicker;

import android.graphics.Color;

/* JADX INFO: loaded from: classes13.dex */
public class Utils {
    /* JADX INFO: renamed from: a */
    public static int m66515a(float f3, int i3) {
        return (m66516b(f3) << 24) | (i3 & 16777215);
    }

    /* JADX INFO: renamed from: b */
    public static int m66516b(float f3) {
        return Math.round(f3 * 255.0f);
    }

    /* JADX INFO: renamed from: c */
    public static int m66517c(int i3, float f3) {
        float[] fArr = {0.0f, 0.0f, f3};
        Color.colorToHSV(i3, fArr);
        return Color.HSVToColor(fArr);
    }

    /* JADX INFO: renamed from: d */
    public static float m66518d(int i3) {
        return Color.alpha(i3) / 255.0f;
    }

    /* JADX INFO: renamed from: e */
    public static String m66519e(int i3, boolean z2) {
        return String.format(z2 ? "#%08X" : "#%06X", Integer.valueOf(i3 & (z2 ? -1 : 16777215))).toUpperCase();
    }

    /* JADX INFO: renamed from: f */
    public static float m66520f(int i3) {
        float[] fArr = new float[3];
        Color.colorToHSV(i3, fArr);
        return fArr[2];
    }
}
