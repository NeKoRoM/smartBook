package com.airbnb.lottie.model;

import android.graphics.PointF;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public class CubicCurveData {

    /* JADX INFO: renamed from: a */
    private final PointF f51355a;

    /* JADX INFO: renamed from: b */
    private final PointF f51356b;

    /* JADX INFO: renamed from: c */
    private final PointF f51357c;

    public CubicCurveData() {
        this.f51355a = new PointF();
        this.f51356b = new PointF();
        this.f51357c = new PointF();
    }

    public CubicCurveData(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f51355a = pointF;
        this.f51356b = pointF2;
        this.f51357c = pointF3;
    }

    /* JADX INFO: renamed from: a */
    public PointF m43914a() {
        return this.f51355a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m43915b() {
        return this.f51356b;
    }

    /* JADX INFO: renamed from: c */
    public PointF m43916c() {
        return this.f51357c;
    }

    /* JADX INFO: renamed from: d */
    public void m43917d(float f3, float f4) {
        this.f51355a.set(f3, f4);
    }

    /* JADX INFO: renamed from: e */
    public void m43918e(float f3, float f4) {
        this.f51356b.set(f3, f4);
    }

    /* JADX INFO: renamed from: f */
    public void m43919f(float f3, float f4) {
        this.f51357c.set(f3, f4);
    }

    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f51357c.x), Float.valueOf(this.f51357c.y), Float.valueOf(this.f51355a.x), Float.valueOf(this.f51355a.y), Float.valueOf(this.f51356b.x), Float.valueOf(this.f51356b.y));
    }
}
