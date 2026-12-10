package com.applovin.impl;

import android.opengl.Matrix;

/* JADX INFO: renamed from: com.applovin.impl.j9 */
/* JADX INFO: loaded from: classes5.dex */
final class C4502j9 {

    /* JADX INFO: renamed from: a */
    private final float[] f55451a = new float[16];

    /* JADX INFO: renamed from: b */
    private final float[] f55452b = new float[16];

    /* JADX INFO: renamed from: c */
    private final C4333eo f55453c = new C4333eo();

    /* JADX INFO: renamed from: d */
    private boolean f55454d;

    /* JADX INFO: renamed from: a */
    public static void m48957a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f3 = fArr2[10];
        float f4 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f4 * f4));
        float f5 = fArr2[10] / fSqrt;
        fArr[0] = f5;
        float f6 = fArr2[8];
        fArr[2] = f6 / fSqrt;
        fArr[8] = (-f6) / fSqrt;
        fArr[10] = f5;
    }

    /* JADX INFO: renamed from: b */
    private static void m48958b(float[] fArr, float[] fArr2) {
        float f3 = fArr2[0];
        float f4 = -fArr2[1];
        float f5 = -fArr2[2];
        float length = Matrix.length(f3, f4, f5);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f3 / length, f4 / length, f5 / length);
        } else {
            Matrix.setIdentityM(fArr, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48959a() {
        this.f55453c.m47677a();
        this.f55454d = false;
    }

    /* JADX INFO: renamed from: a */
    public void m48960a(long j3, float[] fArr) {
        this.f55453c.m47678a(j3, fArr);
    }

    /* JADX INFO: renamed from: a */
    public boolean m48961a(float[] fArr, long j3) {
        float[] fArr2 = (float[]) this.f55453c.m47681c(j3);
        if (fArr2 == null) {
            return false;
        }
        m48958b(this.f55452b, fArr2);
        if (!this.f55454d) {
            m48957a(this.f55451a, this.f55452b);
            this.f55454d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f55451a, 0, this.f55452b, 0);
        return true;
    }
}
