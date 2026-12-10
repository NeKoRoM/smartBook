package com.google.android.exoplayer2.video.spherical;

import android.opengl.Matrix;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.TimedValueQueue;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class FrameRotationQueue {

    /* JADX INFO: renamed from: a */
    private final float[] f80898a = new float[16];

    /* JADX INFO: renamed from: b */
    private final float[] f80899b = new float[16];

    /* JADX INFO: renamed from: c */
    private final TimedValueQueue f80900c = new TimedValueQueue();

    /* JADX INFO: renamed from: d */
    private boolean f80901d;

    /* JADX INFO: renamed from: a */
    public static void m74320a(float[] fArr, float[] fArr2) {
        GlUtil.m73709l(fArr);
        float f3 = fArr2[10];
        float f4 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f4 * f4));
        float f5 = fArr2[10];
        fArr[0] = f5 / fSqrt;
        float f6 = fArr2[8];
        fArr[2] = f6 / fSqrt;
        fArr[8] = (-f6) / fSqrt;
        fArr[10] = f5 / fSqrt;
    }

    /* JADX INFO: renamed from: b */
    private static void m74321b(float[] fArr, float[] fArr2) {
        float f3 = fArr2[0];
        float f4 = -fArr2[1];
        float f5 = -fArr2[2];
        float length = Matrix.length(f3, f4, f5);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f3 / length, f4 / length, f5 / length);
        } else {
            GlUtil.m73709l(fArr);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m74322c(float[] fArr, long j3) {
        float[] fArr2 = (float[]) this.f80900c.m73935j(j3);
        if (fArr2 == null) {
            return false;
        }
        m74321b(this.f80899b, fArr2);
        if (!this.f80901d) {
            m74320a(this.f80898a, this.f80899b);
            this.f80901d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f80898a, 0, this.f80899b, 0);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void m74323d() {
        this.f80900c.m73932c();
        this.f80901d = false;
    }

    /* JADX INFO: renamed from: e */
    public void m74324e(long j3, float[] fArr) {
        this.f80900c.m73931a(j3, fArr);
    }
}
