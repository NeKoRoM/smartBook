package com.facebook.ads.redexgen.core;

import android.graphics.Color;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2p */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC72442p {
    public static byte[] A00;
    public static String[] A01 = {"OxqqmxACKcMb9rgd4flgeoqO4FLkDXK8", "hO921EE08Z5YovLaOXzv", "4KPhJxryuqZouci8ltOnoaa6GepMOFR6", "Qaf3Cf9SMgDDqCFg3avrhgzCiMtnLJnE", "vZFktEahG3bWOXRkYAMaCi8nGdaO1v3Q", "tZHqmUfqpLYo8cwpqndw", "zlaA7TXYCJ", "adeIrckSIlUrZ7yW4ZooAIUWBthMSkAF"};
    public static final ThreadLocal<double[]> A02;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{Ascii.SUB, Ascii.ETB, Ascii.f52493VT, 19, Ascii.SUB, 91, Ascii.SYN, Ascii.f52490SO, 8, Ascii.f52489SI, 91, Ascii.f52481EM, Ascii.f52488RS, 91, Ascii.f52481EM, Ascii.f52488RS, Ascii.f52489SI, Ascii.f52482FF, Ascii.f52488RS, Ascii.f52488RS, Ascii.NAK, 91, 75, 91, Ascii.SUB, Ascii.NAK, Ascii.f52492US, 91, 73, 78, 78, 85, 54, 44, 45, 1, 32, 35, 121, 52, 44, 42, 45, 121, 49, 56, 47, 60, 121, 56, 121, 53, 60, 55, 62, 45, 49, 121, 54, Utf8.REPLACEMENT_BYTE, 121, 106, 119};
    }

    static {
        A04();
        A02 = new ThreadLocal<>();
    }

    public static double A00(int i3) {
        double[] dArrA07 = A07();
        A06(i3, dArrA07);
        return dArrA07[1] / 100.0d;
    }

    public static int A01(int i3, int i4) {
        if (i4 < 0 || i4 > 255) {
            throw new IllegalArgumentException(A03(0, 32, 67));
        }
        String[] strArr = A01;
        if (strArr[5].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A01[0] = "DAqAm14HDJv7tSHiVIRuluRO44d0lStM";
        return (16777215 & i3) | (i4 << 24);
    }

    public static int A02(int i3, int i4, float f3) {
        float f4 = 1.0f - f3;
        float fAlpha = Color.alpha(i3) * f4;
        float inverseRatio = Color.alpha(i4);
        float g3 = fAlpha + (inverseRatio * f3);
        float fRed = Color.red(i3) * f4;
        float inverseRatio2 = Color.red(i4);
        float r2 = fRed + (inverseRatio2 * f3);
        float a3 = Color.green(i3);
        float inverseRatio3 = Color.green(i4);
        float a4 = (a3 * f4) + (inverseRatio3 * f3);
        float fBlue = Color.blue(i3) * f4;
        float inverseRatio4 = Color.blue(i4);
        float b3 = fBlue + (inverseRatio4 * f3);
        return Color.argb((int) g3, (int) r2, (int) a4, (int) b3);
    }

    public static void A05(int i3, int i4, int i5, double[] dArr) {
        double sb;
        double sr;
        double sb2;
        if (dArr.length == 3) {
            double sb3 = ((double) i3) / 255.0d;
            if (sb3 < 0.04045d) {
                sb = sb3 / 12.92d;
            } else {
                sb = Math.pow((sb3 + 0.055d) / 1.055d, 2.4d);
            }
            double sr2 = ((double) i4) / 255.0d;
            if (sr2 < 0.04045d) {
                sr = sr2 / 12.92d;
            } else {
                double sr3 = sr2 + 0.055d;
                if (A01[2].charAt(0) != 'Y') {
                    String[] strArr = A01;
                    strArr[3] = "aAOO9yx7jRsDtZ33Oh1YUTlwgCOJU7qQ";
                    strArr[4] = "tiIjGPCneBcQleUKUeg5FNX5aBHKyIuK";
                    sr = Math.pow(sr3 / 1.055d, 2.4d);
                }
                throw new RuntimeException();
            }
            double sb4 = ((double) i5) / 255.0d;
            if (sb4 >= 0.04045d) {
                String[] strArr2 = A01;
                if (strArr2[5].length() == strArr2[1].length()) {
                    String[] strArr3 = A01;
                    strArr3[5] = "axgx58ekBr3JsKBSYEIr";
                    strArr3[1] = "AyWuGeE7FNinezs3svxh";
                    double sg = 0.055d + sb4;
                    sb2 = Math.pow(sg / 1.055d, 2.4d);
                }
                throw new RuntimeException();
            }
            sb2 = sb4 / 12.92d;
            double sg2 = 0.4124d * sb;
            dArr[0] = (sg2 + (0.3576d * sr) + (0.1805d * sb2)) * 100.0d;
            double sg3 = 0.2126d * sb;
            dArr[1] = (sg3 + (0.7152d * sr) + (0.0722d * sb2)) * 100.0d;
            double sg4 = 0.0193d * sb;
            dArr[2] = (sg4 + (0.1192d * sr) + (0.9505d * sb2)) * 100.0d;
            return;
        }
        throw new IllegalArgumentException(A03(32, 31, 97));
    }

    public static void A06(int i3, double[] dArr) {
        A05(Color.red(i3), Color.green(i3), Color.blue(i3), dArr);
    }

    public static double[] A07() {
        double[] dArr = A02.get();
        if (dArr == null) {
            double[] dArr2 = new double[3];
            A02.set(dArr2);
            return dArr2;
        }
        return dArr;
    }
}
