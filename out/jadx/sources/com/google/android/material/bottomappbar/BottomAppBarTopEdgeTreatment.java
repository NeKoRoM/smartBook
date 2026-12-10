package com.google.android.material.bottomappbar;

import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;

/* JADX INFO: loaded from: classes11.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {

    /* JADX INFO: renamed from: b */
    private float f82444b;

    /* JADX INFO: renamed from: c */
    private float f82445c;

    /* JADX INFO: renamed from: d */
    private float f82446d;

    /* JADX INFO: renamed from: f */
    private float f82447f;

    /* JADX INFO: renamed from: g */
    private float f82448g;

    /* JADX INFO: renamed from: h */
    private float f82449h;

    @Override // com.google.android.material.shape.EdgeTreatment
    /* JADX INFO: renamed from: b */
    public void mo75153b(float f3, float f4, float f5, ShapePath shapePath) {
        float f6;
        float f7;
        float f8 = this.f82446d;
        if (f8 == 0.0f) {
            shapePath.m77686m(f3, 0.0f);
            return;
        }
        float f9 = ((this.f82445c * 2.0f) + f8) / 2.0f;
        float f10 = f5 * this.f82444b;
        float f11 = f4 + this.f82448g;
        float f12 = (this.f82447f * f5) + ((1.0f - f5) * f9);
        if (f12 / f9 >= 1.0f) {
            shapePath.m77686m(f3, 0.0f);
            return;
        }
        float f13 = this.f82449h;
        float f14 = f13 * f5;
        boolean z2 = f13 == -1.0f || Math.abs((f13 * 2.0f) - f8) < 0.1f;
        if (z2) {
            f6 = f12;
            f7 = 0.0f;
        } else {
            f7 = 1.75f;
            f6 = 0.0f;
        }
        float f15 = f9 + f10;
        float f16 = f6 + f10;
        float fSqrt = (float) Math.sqrt((f15 * f15) - (f16 * f16));
        float f17 = f11 - fSqrt;
        float f18 = f11 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f16));
        float f19 = (90.0f - degrees) + f7;
        shapePath.m77686m(f17, 0.0f);
        float f20 = f10 * 2.0f;
        shapePath.m77678a(f17 - f10, 0.0f, f17 + f10, f20, 270.0f, degrees);
        if (z2) {
            shapePath.m77678a(f11 - f9, (-f9) - f6, f11 + f9, f9 - f6, 180.0f - f19, (f19 * 2.0f) - 180.0f);
        } else {
            float f21 = this.f82445c;
            float f22 = f14 * 2.0f;
            float f23 = f11 - f9;
            shapePath.m77678a(f23, -(f14 + f21), f23 + f21 + f22, f21 + f14, 180.0f - f19, ((f19 * 2.0f) - 180.0f) / 2.0f);
            float f24 = f11 + f9;
            float f25 = this.f82445c;
            shapePath.m77686m(f24 - ((f25 / 2.0f) + f14), f25 + f14);
            float f26 = this.f82445c;
            shapePath.m77678a(f24 - (f22 + f26), -(f14 + f26), f24, f26 + f14, 90.0f, f19 - 90.0f);
        }
        shapePath.m77678a(f18 - f10, 0.0f, f18 + f10, f20, 270.0f - degrees, degrees);
        shapePath.m77686m(f3, 0.0f);
    }

    /* JADX INFO: renamed from: c */
    float m75154c() {
        return this.f82447f;
    }

    /* JADX INFO: renamed from: d */
    public float m75155d() {
        return this.f82449h;
    }

    /* JADX INFO: renamed from: e */
    float m75156e() {
        return this.f82445c;
    }

    /* JADX INFO: renamed from: f */
    float m75157f() {
        return this.f82444b;
    }

    /* JADX INFO: renamed from: h */
    public float m75158h() {
        return this.f82446d;
    }

    /* JADX INFO: renamed from: i */
    public float m75159i() {
        return this.f82448g;
    }

    /* JADX INFO: renamed from: l */
    void m75160l(float f3) {
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f82447f = f3;
    }

    /* JADX INFO: renamed from: m */
    public void m75161m(float f3) {
        this.f82449h = f3;
    }

    /* JADX INFO: renamed from: n */
    void m75162n(float f3) {
        this.f82445c = f3;
    }

    /* JADX INFO: renamed from: o */
    void m75163o(float f3) {
        this.f82444b = f3;
    }

    /* JADX INFO: renamed from: p */
    public void m75164p(float f3) {
        this.f82446d = f3;
    }

    /* JADX INFO: renamed from: q */
    void m75165q(float f3) {
        this.f82448g = f3;
    }
}
