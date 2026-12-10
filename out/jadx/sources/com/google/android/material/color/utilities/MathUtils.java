package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class MathUtils {
    /* JADX INFO: renamed from: a */
    public static double m76250a(double d3, double d4, double d5) {
        if (d5 < d3) {
            return d3;
        }
        return d5 > d4 ? d4 : d5;
    }

    /* JADX INFO: renamed from: b */
    public static int m76251b(int i3, int i4, int i5) {
        if (i5 < i3) {
            return i3;
        }
        return i5 > i4 ? i4 : i5;
    }

    /* JADX INFO: renamed from: c */
    public static double m76252c(double d3, double d4, double d5) {
        return ((1.0d - d5) * d3) + (d5 * d4);
    }

    /* JADX INFO: renamed from: d */
    public static double[] m76253d(double[] dArr, double[][] dArr2) {
        double d3 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d4 = dArr3[0] * d3;
        double d5 = dArr[1];
        double d6 = d4 + (dArr3[1] * d5);
        double d7 = dArr[2];
        double d8 = d6 + (dArr3[2] * d7);
        double[] dArr4 = dArr2[1];
        double d9 = (dArr4[0] * d3) + (dArr4[1] * d5) + (dArr4[2] * d7);
        double[] dArr5 = dArr2[2];
        return new double[]{d8, d9, (d3 * dArr5[0]) + (d5 * dArr5[1]) + (d7 * dArr5[2])};
    }

    /* JADX INFO: renamed from: e */
    public static double m76254e(double d3) {
        double d4 = d3 % 360.0d;
        return d4 < 0.0d ? d4 + 360.0d : d4;
    }

    /* JADX INFO: renamed from: f */
    public static int m76255f(int i3) {
        int i4 = i3 % 360;
        return i4 < 0 ? i4 + 360 : i4;
    }

    /* JADX INFO: renamed from: g */
    public static int m76256g(double d3) {
        if (d3 < 0.0d) {
            return -1;
        }
        return d3 == 0.0d ? 0 : 1;
    }
}
