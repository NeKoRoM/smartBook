package com.google.android.material.shape;

/* JADX INFO: loaded from: classes13.dex */
public class RoundedCornerTreatment extends CornerTreatment {

    /* JADX INFO: renamed from: a */
    float f84322a = -1.0f;

    @Override // com.google.android.material.shape.CornerTreatment
    /* JADX INFO: renamed from: b */
    public void mo77513b(ShapePath shapePath, float f3, float f4, float f5) {
        shapePath.m77689p(0.0f, f5 * f4, 180.0f, 180.0f - f3);
        float f6 = f5 * 2.0f * f4;
        shapePath.m77678a(0.0f, 0.0f, f6, f6, 180.0f, f3);
    }
}
