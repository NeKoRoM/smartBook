package androidx.media3.exoplayer.video.spherical;

import android.opengl.Matrix;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.TimedValueQueue;

/* JADX INFO: loaded from: classes14.dex */
final class FrameRotationQueue {

    /* JADX INFO: renamed from: a */
    private final float[] f43829a;

    /* JADX INFO: renamed from: b */
    private final float[] f43830b;

    /* JADX INFO: renamed from: c */
    private final TimedValueQueue f43831c;

    /* JADX INFO: renamed from: d */
    private boolean f43832d;

    /* JADX INFO: renamed from: a */
    public static void m37109a(float[] fArr, float[] fArr2) {
        GlUtil.m32722k(fArr);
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
    private static void m37110b(float[] fArr, float[] fArr2) {
        float f3 = fArr2[0];
        float f4 = -fArr2[1];
        float f5 = -fArr2[2];
        float length = Matrix.length(f3, f4, f5);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f3 / length, f4 / length, f5 / length);
        } else {
            GlUtil.m32722k(fArr);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m37111c(float[] fArr, long j3) {
        float[] fArr2 = (float[]) this.f43831c.m32900j(j3);
        if (fArr2 == null) {
            return false;
        }
        m37110b(this.f43830b, fArr2);
        if (!this.f43832d) {
            m37109a(this.f43829a, this.f43830b);
            this.f43832d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f43829a, 0, this.f43830b, 0);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void m37112d() {
        this.f43831c.m32897c();
        this.f43832d = false;
    }

    /* JADX INFO: renamed from: e */
    public void m37113e(long j3, float[] fArr) {
        this.f43831c.m32896a(j3, fArr);
    }
}
