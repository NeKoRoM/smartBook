package com.yandex.mobile.ads.impl;

import android.opengl.Matrix;

/* JADX INFO: loaded from: classes14.dex */
final class r80 {

    /* JADX INFO: renamed from: a */
    private final float[] f157592a = new float[16];

    /* JADX INFO: renamed from: b */
    private final float[] f157593b = new float[16];

    /* JADX INFO: renamed from: c */
    private final by1<float[]> f157594c = new by1<>();

    /* JADX INFO: renamed from: d */
    private boolean f157595d;

    /* JADX INFO: renamed from: a */
    public static void m140268a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f3 = fArr2[10];
        float f4 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f4 * f4) + (f3 * f3));
        float f5 = fArr2[10] / fSqrt;
        fArr[0] = f5;
        float f6 = fArr2[8];
        fArr[2] = f6 / fSqrt;
        fArr[8] = (-f6) / fSqrt;
        fArr[10] = f5;
    }

    /* JADX INFO: renamed from: a */
    public final void m140269a() {
        this.f157594c.m134648a();
        this.f157595d = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m140270a(long j3, float[] fArr) {
        float[] fArrM134650b = this.f157594c.m134650b(j3);
        if (fArrM134650b == null) {
            return;
        }
        float[] fArr2 = this.f157593b;
        float f3 = fArrM134650b[0];
        float f4 = -fArrM134650b[1];
        float f5 = -fArrM134650b[2];
        float length = Matrix.length(f3, f4, f5);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr2, 0, (float) Math.toDegrees(length), f3 / length, f4 / length, f5 / length);
        } else {
            Matrix.setIdentityM(fArr2, 0);
        }
        if (!this.f157595d) {
            m140268a(this.f157592a, this.f157593b);
            this.f157595d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f157592a, 0, this.f157593b, 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m140271b(long j3, float[] fArr) {
        this.f157594c.m134649a(fArr, j3);
    }
}
