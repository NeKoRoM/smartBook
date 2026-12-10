package lecho.lib.hellocharts.util;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;

/* JADX INFO: loaded from: classes5.dex */
public class FloatUtils {

    /* JADX INFO: renamed from: a */
    public static final int[] f183423a = {1, 10, 100, 1000, 10000, DefaultOggSeeker.MATCH_BYTE_RANGE, 1000000};

    /* JADX INFO: renamed from: a */
    public static void m161144a(float f3, float f4, int i3, AxisAutoValues axisAutoValues) {
        double d3 = f4 - f3;
        if (i3 == 0 || d3 <= 0.0d) {
            axisAutoValues.f183411a = new float[0];
            axisAutoValues.f183412b = 0;
            return;
        }
        double dM161147d = m161147d(d3 / ((double) i3));
        double dPow = Math.pow(10.0d, (int) Math.log10(dM161147d));
        if (((int) (dM161147d / dPow)) > 5) {
            dM161147d = Math.floor(dPow * 10.0d);
        }
        double dCeil = Math.ceil(((double) f3) / dM161147d) * dM161147d;
        int i4 = 0;
        for (double d4 = dCeil; d4 <= m161146c(Math.floor(((double) f4) / dM161147d) * dM161147d); d4 += dM161147d) {
            i4++;
        }
        axisAutoValues.f183412b = i4;
        if (axisAutoValues.f183411a.length < i4) {
            axisAutoValues.f183411a = new float[i4];
        }
        for (int i5 = 0; i5 < i4; i5++) {
            axisAutoValues.f183411a[i5] = (float) dCeil;
            dCeil += dM161147d;
        }
        if (dM161147d < 1.0d) {
            axisAutoValues.f183413c = (int) Math.ceil(-Math.log10(dM161147d));
        } else {
            axisAutoValues.f183413c = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m161145b(char[] cArr, float f3, int i3, int i4, char c3) {
        boolean z2;
        int[] iArr = f183423a;
        if (i4 >= iArr.length) {
            cArr[i3 - 1] = '.';
            return 1;
        }
        if (f3 == 0.0f) {
            cArr[i3 - 1] = '0';
            return 1;
        }
        int i5 = 0;
        if (f3 < 0.0f) {
            f3 = -f3;
            z2 = true;
        } else {
            z2 = false;
        }
        if (i4 > iArr.length) {
            i4 = iArr.length - 1;
        }
        long jRound = Math.round(f3 * iArr[i4]);
        int i6 = i3 - 1;
        while (true) {
            if (jRound == 0 && i5 >= i4 + 1) {
                break;
            }
            int i7 = (int) (jRound % 10);
            jRound /= 10;
            int i8 = i6 - 1;
            cArr[i6] = (char) (i7 + 48);
            int i9 = i5 + 1;
            if (i9 == i4) {
                i6 -= 2;
                cArr[i8] = c3;
                i5 += 2;
            } else {
                i5 = i9;
                i6 = i8;
            }
        }
        if (cArr[i6 + 1] == c3) {
            cArr[i6] = '0';
            i5++;
            i6--;
        }
        if (!z2) {
            return i5;
        }
        cArr[i6] = '-';
        return i5 + 1;
    }

    /* JADX INFO: renamed from: c */
    public static double m161146c(double d3) {
        if (Double.isNaN(d3) || d3 == Double.POSITIVE_INFINITY) {
            return d3;
        }
        double d4 = d3 + 0.0d;
        return Double.longBitsToDouble(Double.doubleToRawLongBits(d4) + ((long) (d4 >= 0.0d ? 1 : -1)));
    }

    /* JADX INFO: renamed from: d */
    public static float m161147d(double d3) {
        float fPow = (float) Math.pow(10.0d, 1 - ((int) Math.ceil((float) Math.log10(d3 < 0.0d ? -d3 : d3))));
        return Math.round(d3 * ((double) fPow)) / fPow;
    }
}
