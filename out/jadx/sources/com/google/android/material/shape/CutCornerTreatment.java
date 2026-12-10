package com.google.android.material.shape;

/* JADX INFO: loaded from: classes4.dex */
public class CutCornerTreatment extends CornerTreatment {

    /* JADX INFO: renamed from: a */
    float f84261a = -1.0f;

    @Override // com.google.android.material.shape.CornerTreatment
    /* JADX INFO: renamed from: b */
    public void mo77513b(ShapePath shapePath, float f3, float f4, float f5) {
        shapePath.m77689p(0.0f, f5 * f4, 180.0f, 180.0f - f3);
        double d3 = f5;
        double d4 = f4;
        shapePath.m77686m((float) (Math.sin(Math.toRadians(f3)) * d3 * d4), (float) (Math.sin(Math.toRadians(90.0f - f3)) * d3 * d4));
    }
}
