package com.bytedance.adsdk.p085Sg.p091vc;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.vc.Sg */
/* JADX INFO: loaded from: classes10.dex */
public class C5768Sg {
    /* JADX INFO: renamed from: Sg */
    private static float m56405Sg(float f3) {
        return f3 <= 0.04045f ? f3 / 12.92f : (float) Math.pow((f3 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    private static float YFl(float f3) {
        return f3 <= 0.0031308f ? f3 * 12.92f : (float) ((Math.pow(f3, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int YFl(float f3, int i3, int i4) {
        if (i3 == i4) {
            return i3;
        }
        float f4 = ((i3 >> 24) & 255) / 255.0f;
        float fM56405Sg = m56405Sg(((i3 >> 16) & 255) / 255.0f);
        float fM56405Sg2 = m56405Sg(((i3 >> 8) & 255) / 255.0f);
        float fM56405Sg3 = m56405Sg((i3 & 255) / 255.0f);
        float fM56405Sg4 = m56405Sg(((i4 >> 16) & 255) / 255.0f);
        float f5 = f4 + (((((i4 >> 24) & 255) / 255.0f) - f4) * f3);
        float fM56405Sg5 = fM56405Sg2 + ((m56405Sg(((i4 >> 8) & 255) / 255.0f) - fM56405Sg2) * f3);
        float fM56405Sg6 = fM56405Sg3 + (f3 * (m56405Sg((i4 & 255) / 255.0f) - fM56405Sg3));
        return (Math.round(YFl(fM56405Sg + ((fM56405Sg4 - fM56405Sg) * f3)) * 255.0f) << 16) | (Math.round(f5 * 255.0f) << 24) | (Math.round(YFl(fM56405Sg5) * 255.0f) << 8) | Math.round(YFl(fM56405Sg6) * 255.0f);
    }
}
