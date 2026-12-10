package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0016J'\u0010\f\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\f\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001bR\u0014\u0010 \u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0014\u0010&\u001a\u00020$8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0014\u0010'\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001f¨\u0006("}, m150671d2 = {"Landroidx/compose/animation/core/MonoSpline;", "", "", "time", "", "y", "", "periodicBias", "<init>", "([F[[FF)V", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "(II)[[F", "h", "x", "y1", "y2", "t1", "t2", "e", "(FFFFFF)F", "Landroidx/compose/animation/core/AnimationVector;", "v", "index", "", "(FLandroidx/compose/animation/core/AnimationVector;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(F[F)V", "c", "[F", "timePoints", "[[F", "values", "tangents", "", "Z", "isExtrapolate", "slopeTemp", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ExperimentalAnimationSpecApi
public final class MonoSpline {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float[] timePoints;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float[][] values;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float[][] tangents;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean isExtrapolate = true;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float[] slopeTemp;

    public MonoSpline(float[] fArr, float[][] fArr2, float f3) {
        int i3;
        int length = fArr.length;
        int length2 = fArr2[0].length;
        this.slopeTemp = new float[length2];
        int i4 = length - 1;
        float[][] fArrM3416f = m3416f(i4, length2);
        float[][] fArrM3416f2 = m3416f(length, length2);
        for (int i5 = 0; i5 < length2; i5++) {
            int i6 = 0;
            while (i6 < i4) {
                int i7 = i6 + 1;
                float f4 = fArr[i7] - fArr[i6];
                float[] fArr3 = fArrM3416f[i6];
                float f5 = (fArr2[i7][i5] - fArr2[i6][i5]) / f4;
                fArr3[i5] = f5;
                if (i6 == 0) {
                    fArrM3416f2[i6][i5] = f5;
                } else {
                    fArrM3416f2[i6][i5] = (fArrM3416f[i6 - 1][i5] + f5) * 0.5f;
                }
                i6 = i7;
            }
            fArrM3416f2[i4][i5] = fArrM3416f[length - 2][i5];
        }
        if (!Float.isNaN(f3)) {
            for (int i8 = 0; i8 < length2; i8++) {
                float[] fArr4 = fArrM3416f[length - 2];
                float f6 = fArr4[i8] * (1 - f3);
                float[] fArr5 = fArrM3416f[0];
                float f7 = f6 + (fArr5[i8] * f3);
                fArr5[i8] = f7;
                fArr4[i8] = f7;
                fArrM3416f2[i4][i8] = f7;
                fArrM3416f2[0][i8] = f7;
            }
        }
        for (int i9 = 0; i9 < i4; i9++) {
            int i10 = 0;
            while (i10 < length2) {
                float f8 = fArrM3416f[i9][i10];
                if (f8 == 0.0f) {
                    fArrM3416f2[i9][i10] = 0.0f;
                    fArrM3416f2[i9 + 1][i10] = 0.0f;
                    i3 = length2;
                } else {
                    float f9 = fArrM3416f2[i9][i10] / f8;
                    int i11 = i9 + 1;
                    float f10 = fArrM3416f2[i11][i10] / f8;
                    i3 = length2;
                    float fHypot = (float) Math.hypot(f9, f10);
                    if (fHypot > 9.0d) {
                        float f11 = 3.0f / fHypot;
                        float[] fArr6 = fArrM3416f2[i9];
                        float[] fArr7 = fArrM3416f[i9];
                        fArr6[i10] = f9 * f11 * fArr7[i10];
                        fArrM3416f2[i11][i10] = f11 * f10 * fArr7[i10];
                    }
                }
                i10++;
                length2 = i3;
            }
        }
        this.timePoints = fArr;
        this.values = fArr2;
        this.tangents = fArrM3416f2;
    }

    /* JADX INFO: renamed from: a */
    private final float m3414a(float h3, float x2, float y2, float y3, float t2, float t3) {
        float f3 = x2 * x2;
        float f4 = 6;
        float f5 = f4 * x2;
        float f6 = (((((-6) * f3) * y3) + (y3 * f5)) + ((f4 * f3) * y2)) - (f5 * y2);
        float f7 = 3 * h3;
        return ((((f6 + ((f7 * t3) * f3)) + ((f7 * t2) * f3)) - (((2 * h3) * t3) * x2)) - (((4 * h3) * t2) * x2)) + (h3 * t2);
    }

    /* JADX INFO: renamed from: e */
    private final float m3415e(float h3, float x2, float y2, float y3, float t2, float t3) {
        float f3 = x2 * x2;
        float f4 = f3 * x2;
        float f5 = 3 * f3;
        float f6 = ((-2) * f4 * y3) + (y3 * f5);
        float f7 = 2;
        float f8 = t3 * h3;
        float f9 = ((f6 + ((f7 * f4) * y2)) - (f5 * y2)) + y2 + (f8 * f4);
        float f10 = h3 * t2;
        return (((f9 + (f4 * f10)) - (f8 * f3)) - (((f7 * h3) * t2) * f3)) + (f10 * x2);
    }

    /* JADX INFO: renamed from: f */
    private final float[][] m3416f(int a3, int b3) {
        float[][] fArr = new float[a3][];
        for (int i3 = 0; i3 < a3; i3++) {
            fArr[i3] = new float[b3];
        }
        return fArr;
    }

    /* JADX INFO: renamed from: b */
    public final void m3417b(float time, AnimationVector v2, int index) {
        float[] fArr = this.timePoints;
        int length = fArr.length;
        int i3 = 0;
        int length2 = this.values[0].length;
        if (this.isExtrapolate) {
            float f3 = fArr[0];
            if (time <= f3) {
                m3419d(f3, this.slopeTemp);
                for (int i4 = 0; i4 < length2; i4++) {
                    v2.mo3284e(i4, this.values[0][i4] + ((time - this.timePoints[0]) * this.slopeTemp[i4]));
                }
                return;
            }
            int i5 = length - 1;
            float f4 = fArr[i5];
            if (time >= f4) {
                m3419d(f4, this.slopeTemp);
                while (i3 < length2) {
                    v2.mo3284e(i3, this.values[i5][i3] + ((time - this.timePoints[i5]) * this.slopeTemp[i3]));
                    i3++;
                }
                return;
            }
        } else {
            if (time <= fArr[0]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    v2.mo3284e(i6, this.values[0][i6]);
                }
                return;
            }
            int i7 = length - 1;
            if (time >= fArr[i7]) {
                while (i3 < length2) {
                    v2.mo3284e(i3, this.values[i7][i3]);
                    i3++;
                }
                return;
            }
        }
        int i8 = length - 1;
        int i9 = index;
        while (i9 < i8) {
            if (time == this.timePoints[i9]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    v2.mo3284e(i10, this.values[i9][i10]);
                }
            }
            float[] fArr2 = this.timePoints;
            int i11 = i9 + 1;
            float f5 = fArr2[i11];
            if (time < f5) {
                float f6 = fArr2[i9];
                float f7 = f5 - f6;
                float f8 = (time - f6) / f7;
                for (int i12 = 0; i12 < length2; i12++) {
                    float[][] fArr3 = this.values;
                    float f9 = fArr3[i9][i12];
                    float f10 = fArr3[i11][i12];
                    float[][] fArr4 = this.tangents;
                    v2.mo3284e(i12, m3415e(f7, f8, f9, f10, fArr4[i9][i12], fArr4[i11][i12]));
                }
                return;
            }
            i9 = i11;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3418c(float time, AnimationVector v2, int index) {
        float[] fArr = this.timePoints;
        int length = fArr.length;
        int length2 = this.values[0].length;
        if (time <= fArr[0]) {
            for (int i3 = 0; i3 < length2; i3++) {
                v2.mo3284e(i3, this.tangents[0][i3]);
            }
            return;
        }
        int i4 = length - 1;
        if (time >= fArr[i4]) {
            for (int i5 = 0; i5 < length2; i5++) {
                v2.mo3284e(i5, this.tangents[i4][i5]);
            }
            return;
        }
        int i6 = index;
        while (i6 < i4) {
            float[] fArr2 = this.timePoints;
            int i7 = i6 + 1;
            float f3 = fArr2[i7];
            if (time <= f3) {
                float f4 = fArr2[i6];
                float f5 = f3 - f4;
                float f6 = (time - f4) / f5;
                for (int i8 = 0; i8 < length2; i8++) {
                    float[][] fArr3 = this.values;
                    float f7 = fArr3[i6][i8];
                    float f8 = fArr3[i7][i8];
                    float[][] fArr4 = this.tangents;
                    v2.mo3284e(i8, m3414a(f5, f6, f7, f8, fArr4[i6][i8], fArr4[i7][i8]) / f5);
                }
                return;
            }
            i6 = i7;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3419d(float time, float[] v2) {
        float f3;
        float[] fArr = this.timePoints;
        int length = fArr.length;
        int length2 = this.values[0].length;
        float f4 = fArr[0];
        if (time <= f4) {
            f3 = f4;
        } else {
            f3 = fArr[length - 1];
            if (time < f3) {
                f3 = time;
            }
        }
        int i3 = length - 1;
        int i4 = 0;
        while (i4 < i3) {
            float[] fArr2 = this.timePoints;
            int i5 = i4 + 1;
            float f5 = fArr2[i5];
            if (f3 <= f5) {
                float f6 = fArr2[i4];
                float f7 = f5 - f6;
                float f8 = (f3 - f6) / f7;
                for (int i6 = 0; i6 < length2; i6++) {
                    float[][] fArr3 = this.values;
                    float f9 = fArr3[i4][i6];
                    float f10 = fArr3[i5][i6];
                    float[][] fArr4 = this.tangents;
                    v2[i6] = m3414a(f7, f8, f9, f10, fArr4[i4][i6], fArr4[i5][i6]) / f7;
                }
                return;
            }
            i4 = i5;
        }
    }
}
