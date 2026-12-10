package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public class ColorUtils {

    /* JADX INFO: renamed from: a */
    static final double[][] f82989a = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};

    /* JADX INFO: renamed from: b */
    static final double[][] f82990b = {new double[]{3.2413774792388685d, -1.5376652402851851d, -0.49885366846268053d}, new double[]{-0.9691452513005321d, 1.8758853451067872d, 0.04156585616912061d}, new double[]{0.05562093689691305d, -0.20395524564742123d, 1.0571799111220335d}};

    /* JADX INFO: renamed from: c */
    static final double[] f82991c = {95.047d, 100.0d, 108.883d};

    /* JADX INFO: renamed from: a */
    public static int m75935a(double[] dArr) {
        return m75937c(m75939e(dArr[0]), m75939e(dArr[1]), m75939e(dArr[2]));
    }

    /* JADX INFO: renamed from: b */
    public static int m75936b(double d3) {
        int iM75939e = m75939e(m75950p(d3));
        return m75937c(iM75939e, iM75939e, iM75939e);
    }

    /* JADX INFO: renamed from: c */
    public static int m75937c(int i3, int i4, int i5) {
        return ((i3 & 255) << 16) | (-16777216) | ((i4 & 255) << 8) | (i5 & 255);
    }

    /* JADX INFO: renamed from: d */
    public static int m75938d(int i3) {
        return i3 & 255;
    }

    /* JADX INFO: renamed from: e */
    public static int m75939e(double d3) {
        double d4 = d3 / 100.0d;
        return MathUtils.m76251b(0, 255, (int) Math.round((d4 <= 0.0031308d ? d4 * 12.92d : (Math.pow(d4, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d));
    }

    /* JADX INFO: renamed from: f */
    public static int m75940f(int i3) {
        return (i3 >> 8) & 255;
    }

    /* JADX INFO: renamed from: g */
    static double m75941g(double d3) {
        return d3 > 0.008856451679035631d ? Math.pow(d3, 0.3333333333333333d) : ((d3 * 903.2962962962963d) + 16.0d) / 116.0d;
    }

    /* JADX INFO: renamed from: h */
    public static double[] m75942h(int i3) {
        double dM75944j = m75944j(m75947m(i3));
        double dM75944j2 = m75944j(m75940f(i3));
        double dM75944j3 = m75944j(m75938d(i3));
        double[][] dArr = f82989a;
        double[] dArr2 = dArr[0];
        double d3 = (dArr2[0] * dM75944j) + (dArr2[1] * dM75944j2) + (dArr2[2] * dM75944j3);
        double[] dArr3 = dArr[1];
        double d4 = (dArr3[0] * dM75944j) + (dArr3[1] * dM75944j2) + (dArr3[2] * dM75944j3);
        double[] dArr4 = dArr[2];
        double d5 = (dArr4[0] * dM75944j) + (dArr4[1] * dM75944j2) + (dArr4[2] * dM75944j3);
        double[] dArr5 = f82991c;
        double d6 = d3 / dArr5[0];
        double d7 = d4 / dArr5[1];
        double d8 = d5 / dArr5[2];
        double dM75941g = m75941g(d6);
        double dM75941g2 = m75941g(d7);
        return new double[]{(116.0d * dM75941g2) - 16.0d, (dM75941g - dM75941g2) * 500.0d, (dM75941g2 - m75941g(d8)) * 200.0d};
    }

    /* JADX INFO: renamed from: i */
    static double m75943i(double d3) {
        double d4 = d3 * d3 * d3;
        return d4 > 0.008856451679035631d ? d4 : ((d3 * 116.0d) - 16.0d) / 903.2962962962963d;
    }

    /* JADX INFO: renamed from: j */
    public static double m75944j(int i3) {
        double d3 = ((double) i3) / 255.0d;
        return (d3 <= 0.040449936d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d)) * 100.0d;
    }

    /* JADX INFO: renamed from: k */
    public static double m75945k(int i3) {
        return (m75941g(m75949o(i3)[1] / 100.0d) * 116.0d) - 16.0d;
    }

    /* JADX INFO: renamed from: l */
    public static double m75946l(double d3) {
        return (m75941g(d3 / 100.0d) * 116.0d) - 16.0d;
    }

    /* JADX INFO: renamed from: m */
    public static int m75947m(int i3) {
        return (i3 >> 16) & 255;
    }

    /* JADX INFO: renamed from: n */
    public static double[] m75948n() {
        return f82991c;
    }

    /* JADX INFO: renamed from: o */
    public static double[] m75949o(int i3) {
        return MathUtils.m76253d(new double[]{m75944j(m75947m(i3)), m75944j(m75940f(i3)), m75944j(m75938d(i3))}, f82989a);
    }

    /* JADX INFO: renamed from: p */
    public static double m75950p(double d3) {
        return m75943i((d3 + 16.0d) / 116.0d) * 100.0d;
    }
}
