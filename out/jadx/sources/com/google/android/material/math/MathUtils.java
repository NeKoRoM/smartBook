package com.google.android.material.math;

/* JADX INFO: loaded from: classes2.dex */
public final class MathUtils {
    /* JADX INFO: renamed from: a */
    public static float m77067a(float f3, float f4, float f5, float f6) {
        return (float) Math.hypot(f5 - f3, f6 - f4);
    }

    /* JADX INFO: renamed from: b */
    public static float m77068b(float f3, float f4, float f5, float f6, float f7, float f8) {
        return m77071e(m77067a(f3, f4, f5, f6), m77067a(f3, f4, f7, f6), m77067a(f3, f4, f7, f8), m77067a(f3, f4, f5, f8));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m77069c(float f3, float f4, float f5) {
        return f3 + f5 >= f4;
    }

    /* JADX INFO: renamed from: d */
    public static float m77070d(float f3, float f4, float f5) {
        return ((1.0f - f5) * f3) + (f5 * f4);
    }

    /* JADX INFO: renamed from: e */
    private static float m77071e(float f3, float f4, float f5, float f6) {
        if (f3 > f4 && f3 > f5 && f3 > f6) {
            return f3;
        }
        if (f4 <= f5 || f4 <= f6) {
            return f5 > f6 ? f5 : f6;
        }
        return f4;
    }
}
