package com.google.android.material.shape;

/* JADX INFO: loaded from: classes5.dex */
public class TriangleEdgeTreatment extends EdgeTreatment {

    /* JADX INFO: renamed from: b */
    private final float f84417b;

    /* JADX INFO: renamed from: c */
    private final boolean f84418c;

    @Override // com.google.android.material.shape.EdgeTreatment
    /* JADX INFO: renamed from: b */
    public void mo75153b(float f3, float f4, float f5, ShapePath shapePath) {
        if (!this.f84418c) {
            float f6 = this.f84417b;
            shapePath.m77687n(f4 - (f6 * f5), 0.0f, f4, (-f6) * f5);
            shapePath.m77687n(f4 + (this.f84417b * f5), 0.0f, f3, 0.0f);
        } else {
            shapePath.m77686m(f4 - (this.f84417b * f5), 0.0f);
            float f7 = this.f84417b;
            shapePath.m77687n(f4, f7 * f5, (f7 * f5) + f4, 0.0f);
            shapePath.m77686m(f3, 0.0f);
        }
    }
}
