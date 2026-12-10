package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo
public final class ViewingConditions {

    /* JADX INFO: renamed from: k */
    public static final ViewingConditions f83095k = m76280a(50.0d);

    /* JADX INFO: renamed from: a */
    private final double f83096a;

    /* JADX INFO: renamed from: b */
    private final double f83097b;

    /* JADX INFO: renamed from: c */
    private final double f83098c;

    /* JADX INFO: renamed from: d */
    private final double f83099d;

    /* JADX INFO: renamed from: e */
    private final double f83100e;

    /* JADX INFO: renamed from: f */
    private final double f83101f;

    /* JADX INFO: renamed from: g */
    private final double[] f83102g;

    /* JADX INFO: renamed from: h */
    private final double f83103h;

    /* JADX INFO: renamed from: i */
    private final double f83104i;

    /* JADX INFO: renamed from: j */
    private final double f83105j;

    private ViewingConditions(double d3, double d4, double d5, double d6, double d7, double d8, double[] dArr, double d9, double d10, double d11) {
        this.f83101f = d3;
        this.f83096a = d4;
        this.f83097b = d5;
        this.f83098c = d6;
        this.f83099d = d7;
        this.f83100e = d8;
        this.f83102g = dArr;
        this.f83103h = d9;
        this.f83104i = d10;
        this.f83105j = d11;
    }

    /* JADX INFO: renamed from: a */
    public static ViewingConditions m76280a(double d3) {
        return m76281l(ColorUtils.m75948n(), (ColorUtils.m75950p(50.0d) * 63.66197723675813d) / 100.0d, d3, 2.0d, false);
    }

    /* JADX INFO: renamed from: l */
    public static ViewingConditions m76281l(double[] dArr, double d3, double d4, double d5, boolean z2) {
        double dMax = Math.max(0.1d, d4);
        double[][] dArr2 = Cam16.f82977k;
        double d6 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d7 = dArr3[0] * d6;
        double d8 = dArr[1];
        double d9 = d7 + (dArr3[1] * d8);
        double d10 = dArr[2];
        double d11 = d9 + (dArr3[2] * d10);
        double[] dArr4 = dArr2[1];
        double d12 = (dArr4[0] * d6) + (dArr4[1] * d8) + (dArr4[2] * d10);
        double[] dArr5 = dArr2[2];
        double d13 = (d6 * dArr5[0]) + (d8 * dArr5[1]) + (d10 * dArr5[2]);
        double d14 = (d5 / 10.0d) + 0.8d;
        double dM76252c = d14 >= 0.9d ? MathUtils.m76252c(0.59d, 0.69d, (d14 - 0.9d) * 10.0d) : MathUtils.m76252c(0.525d, 0.59d, (d14 - 0.8d) * 10.0d);
        double dM76250a = MathUtils.m76250a(0.0d, 1.0d, z2 ? 1.0d : (1.0d - (Math.exp(((-d3) - 42.0d) / 92.0d) * 0.2777777777777778d)) * d14);
        double[] dArr6 = {(((100.0d / d11) * dM76250a) + 1.0d) - dM76250a, (((100.0d / d12) * dM76250a) + 1.0d) - dM76250a, (((100.0d / d13) * dM76250a) + 1.0d) - dM76250a};
        double d15 = 5.0d * d3;
        double d16 = 1.0d / (d15 + 1.0d);
        double d17 = d16 * d16 * d16 * d16;
        double d18 = 1.0d - d17;
        double dCbrt = (d17 * d3) + (0.1d * d18 * d18 * Math.cbrt(d15));
        double dM75950p = ColorUtils.m75950p(dMax) / dArr[1];
        double dSqrt = Math.sqrt(dM75950p) + 1.48d;
        double dPow = 0.725d / Math.pow(dM75950p, 0.2d);
        double[] dArr7 = {Math.pow(((dArr6[0] * dCbrt) * d11) / 100.0d, 0.42d), Math.pow(((dArr6[1] * dCbrt) * d12) / 100.0d, 0.42d), Math.pow(((dArr6[2] * dCbrt) * d13) / 100.0d, 0.42d)};
        double d19 = dArr7[0];
        double d20 = (d19 * 400.0d) / (d19 + 27.13d);
        double d21 = dArr7[1];
        double d22 = (d21 * 400.0d) / (d21 + 27.13d);
        double d23 = dArr7[2];
        double[] dArr8 = {d20, d22, (400.0d * d23) / (d23 + 27.13d)};
        return new ViewingConditions(dM75950p, ((dArr8[0] * 2.0d) + dArr8[1] + (dArr8[2] * 0.05d)) * dPow, dPow, dPow, dM76252c, d14, dArr6, dCbrt, Math.pow(dCbrt, 0.25d), dSqrt);
    }

    /* JADX INFO: renamed from: b */
    public double m76282b() {
        return this.f83096a;
    }

    /* JADX INFO: renamed from: c */
    double m76283c() {
        return this.f83099d;
    }

    /* JADX INFO: renamed from: d */
    double m76284d() {
        return this.f83103h;
    }

    /* JADX INFO: renamed from: e */
    public double m76285e() {
        return this.f83104i;
    }

    /* JADX INFO: renamed from: f */
    public double m76286f() {
        return this.f83101f;
    }

    /* JADX INFO: renamed from: g */
    public double m76287g() {
        return this.f83097b;
    }

    /* JADX INFO: renamed from: h */
    double m76288h() {
        return this.f83100e;
    }

    /* JADX INFO: renamed from: i */
    double m76289i() {
        return this.f83098c;
    }

    /* JADX INFO: renamed from: j */
    public double[] m76290j() {
        return this.f83102g;
    }

    /* JADX INFO: renamed from: k */
    double m76291k() {
        return this.f83105j;
    }
}
