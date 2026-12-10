package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: classes9.dex */
public class GammaEvaluator {
    /* JADX INFO: renamed from: a */
    private static float m44303a(float f3) {
        return f3 <= 0.04045f ? f3 / 12.92f : (float) Math.pow((f3 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* JADX INFO: renamed from: b */
    private static float m44304b(float f3) {
        return f3 <= 0.0031308f ? f3 * 12.92f : (float) ((Math.pow(f3, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* JADX INFO: renamed from: c */
    public static int m44305c(float f3, int i3, int i4) {
        if (i3 == i4) {
            return i3;
        }
        float f4 = ((i3 >> 24) & 255) / 255.0f;
        float fM44303a = m44303a(((i3 >> 16) & 255) / 255.0f);
        float fM44303a2 = m44303a(((i3 >> 8) & 255) / 255.0f);
        float fM44303a3 = m44303a((i3 & 255) / 255.0f);
        float fM44303a4 = m44303a(((i4 >> 16) & 255) / 255.0f);
        float f5 = f4 + (((((i4 >> 24) & 255) / 255.0f) - f4) * f3);
        float fM44303a5 = fM44303a2 + ((m44303a(((i4 >> 8) & 255) / 255.0f) - fM44303a2) * f3);
        float fM44303a6 = fM44303a3 + (f3 * (m44303a((i4 & 255) / 255.0f) - fM44303a3));
        return (Math.round(m44304b(fM44303a + ((fM44303a4 - fM44303a) * f3)) * 255.0f) << 16) | (Math.round(f5 * 255.0f) << 24) | (Math.round(m44304b(fM44303a5) * 255.0f) << 8) | Math.round(m44304b(fM44303a6) * 255.0f);
    }
}
