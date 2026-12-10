package com.google.android.material.shape;

/* JADX INFO: loaded from: classes11.dex */
public final class OffsetEdgeTreatment extends EdgeTreatment {

    /* JADX INFO: renamed from: b */
    private final EdgeTreatment f84319b;

    /* JADX INFO: renamed from: c */
    private final float f84320c;

    public OffsetEdgeTreatment(EdgeTreatment edgeTreatment, float f3) {
        this.f84319b = edgeTreatment;
        this.f84320c = f3;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    /* JADX INFO: renamed from: a */
    boolean mo77515a() {
        return this.f84319b.mo77515a();
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    /* JADX INFO: renamed from: b */
    public void mo75153b(float f3, float f4, float f5, ShapePath shapePath) {
        this.f84319b.mo75153b(f3, f4 - this.f84320c, f5, shapePath);
    }
}
