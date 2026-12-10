package com.airbnb.lottie.model.content;

import com.airbnb.lottie.utils.GammaEvaluator;
import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes9.dex */
public class GradientColor {

    /* JADX INFO: renamed from: a */
    private final float[] f51417a;

    /* JADX INFO: renamed from: b */
    private final int[] f51418b;

    public GradientColor(float[] fArr, int[] iArr) {
        this.f51417a = fArr;
        this.f51418b = iArr;
    }

    /* JADX INFO: renamed from: a */
    public int[] m43965a() {
        return this.f51418b;
    }

    /* JADX INFO: renamed from: b */
    public float[] m43966b() {
        return this.f51417a;
    }

    /* JADX INFO: renamed from: c */
    public int m43967c() {
        return this.f51418b.length;
    }

    /* JADX INFO: renamed from: d */
    public void m43968d(GradientColor gradientColor, GradientColor gradientColor2, float f3) {
        if (gradientColor.f51418b.length == gradientColor2.f51418b.length) {
            for (int i3 = 0; i3 < gradientColor.f51418b.length; i3++) {
                this.f51417a[i3] = MiscUtils.m44343i(gradientColor.f51417a[i3], gradientColor2.f51417a[i3], f3);
                this.f51418b[i3] = GammaEvaluator.m44305c(f3, gradientColor.f51418b[i3], gradientColor2.f51418b[i3]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + gradientColor.f51418b.length + " vs " + gradientColor2.f51418b.length + ")");
    }
}
