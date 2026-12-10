package com.google.android.material.shape;

/* JADX INFO: loaded from: classes10.dex */
public final class MarkerEdgeTreatment extends EdgeTreatment {

    /* JADX INFO: renamed from: b */
    private final float f84268b;

    public MarkerEdgeTreatment(float f3) {
        this.f84268b = f3 - 0.001f;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    /* JADX INFO: renamed from: a */
    boolean mo77515a() {
        return true;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    /* JADX INFO: renamed from: b */
    public void mo75153b(float f3, float f4, float f5, ShapePath shapePath) {
        float fSqrt = (float) ((((double) this.f84268b) * Math.sqrt(2.0d)) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(this.f84268b, 2.0d) - Math.pow(fSqrt, 2.0d));
        shapePath.m77688o(f4 - fSqrt, ((float) (-((((double) this.f84268b) * Math.sqrt(2.0d)) - ((double) this.f84268b)))) + fSqrt2);
        shapePath.m77686m(f4, (float) (-((((double) this.f84268b) * Math.sqrt(2.0d)) - ((double) this.f84268b))));
        shapePath.m77686m(f4 + fSqrt, ((float) (-((((double) this.f84268b) * Math.sqrt(2.0d)) - ((double) this.f84268b)))) + fSqrt2);
    }
}
