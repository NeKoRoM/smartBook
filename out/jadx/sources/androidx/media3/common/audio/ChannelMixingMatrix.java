package androidx.media3.common.audio;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class ChannelMixingMatrix {

    /* JADX INFO: renamed from: a */
    private final int f39677a;

    /* JADX INFO: renamed from: b */
    private final int f39678b;

    /* JADX INFO: renamed from: c */
    private final float[] f39679c;

    /* JADX INFO: renamed from: d */
    private final boolean f39680d;

    /* JADX INFO: renamed from: e */
    private final boolean f39681e;

    /* JADX INFO: renamed from: f */
    private final boolean f39682f;

    public ChannelMixingMatrix(int i3, int i4, float[] fArr) {
        boolean z2 = false;
        Assertions.m32641b(i3 > 0, "Input channel count must be positive.");
        Assertions.m32641b(i4 > 0, "Output channel count must be positive.");
        Assertions.m32641b(fArr.length == i3 * i4, "Coefficient array length is invalid.");
        this.f39677a = i3;
        this.f39678b = i4;
        this.f39679c = m32532a(fArr);
        int i5 = 0;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = true;
        while (i5 < i3) {
            int i6 = 0;
            while (i6 < i4) {
                float fM32537e = m32537e(i5, i6);
                boolean z6 = i5 == i6;
                if (fM32537e != 1.0f && z6) {
                    z5 = false;
                }
                if (fM32537e != 0.0f) {
                    z3 = false;
                    if (!z6) {
                        z4 = false;
                    }
                }
                i6++;
            }
            i5++;
        }
        this.f39680d = z3;
        boolean z7 = m32540i() && z4;
        this.f39681e = z7;
        if (z7 && z5) {
            z2 = true;
        }
        this.f39682f = z2;
    }

    /* JADX INFO: renamed from: a */
    private static float[] m32532a(float[] fArr) {
        for (int i3 = 0; i3 < fArr.length; i3++) {
            if (fArr[i3] < 0.0f) {
                throw new IllegalArgumentException("Coefficient at index " + i3 + " is negative.");
            }
        }
        return fArr;
    }

    /* JADX INFO: renamed from: b */
    public static ChannelMixingMatrix m32533b(int i3, int i4) {
        return new ChannelMixingMatrix(i3, i4, m32534c(i3, i4));
    }

    /* JADX INFO: renamed from: c */
    private static float[] m32534c(int i3, int i4) {
        if (i3 == i4) {
            return m32535g(i4);
        }
        if (i3 == 1 && i4 == 2) {
            return new float[]{1.0f, 1.0f};
        }
        if (i3 == 2 && i4 == 1) {
            return new float[]{0.5f, 0.5f};
        }
        throw new UnsupportedOperationException("Default channel mixing coefficients for " + i3 + "->" + i4 + " are not yet implemented.");
    }

    /* JADX INFO: renamed from: g */
    private static float[] m32535g(int i3) {
        float[] fArr = new float[i3 * i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr[(i3 * i4) + i4] = 1.0f;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: d */
    public int m32536d() {
        return this.f39677a;
    }

    /* JADX INFO: renamed from: e */
    public float m32537e(int i3, int i4) {
        return this.f39679c[(i3 * this.f39678b) + i4];
    }

    /* JADX INFO: renamed from: f */
    public int m32538f() {
        return this.f39678b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m32539h() {
        return this.f39682f;
    }

    /* JADX INFO: renamed from: i */
    public boolean m32540i() {
        return this.f39677a == this.f39678b;
    }
}
