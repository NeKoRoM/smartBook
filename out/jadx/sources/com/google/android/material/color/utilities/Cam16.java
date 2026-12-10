package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo
public final class Cam16 {

    /* JADX INFO: renamed from: k */
    static final double[][] f82977k = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};

    /* JADX INFO: renamed from: l */
    static final double[][] f82978l = {new double[]{1.8620678d, -1.0112547d, 0.14918678d}, new double[]{0.38752654d, 0.62144744d, -0.00897398d}, new double[]{-0.0158415d, -0.03412294d, 1.0499644d}};

    /* JADX INFO: renamed from: a */
    private final double f82979a;

    /* JADX INFO: renamed from: b */
    private final double f82980b;

    /* JADX INFO: renamed from: c */
    private final double f82981c;

    /* JADX INFO: renamed from: d */
    private final double f82982d;

    /* JADX INFO: renamed from: e */
    private final double f82983e;

    /* JADX INFO: renamed from: f */
    private final double f82984f;

    /* JADX INFO: renamed from: g */
    private final double f82985g;

    /* JADX INFO: renamed from: h */
    private final double f82986h;

    /* JADX INFO: renamed from: i */
    private final double f82987i;

    /* JADX INFO: renamed from: j */
    private final double[] f82988j = {0.0d, 0.0d, 0.0d};

    private Cam16(double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11) {
        this.f82979a = d3;
        this.f82980b = d4;
        this.f82981c = d5;
        this.f82982d = d6;
        this.f82983e = d7;
        this.f82984f = d8;
        this.f82985g = d9;
        this.f82986h = d10;
        this.f82987i = d11;
    }

    /* JADX INFO: renamed from: a */
    public static Cam16 m75928a(int i3) {
        return m75929b(i3, ViewingConditions.f83095k);
    }

    /* JADX INFO: renamed from: b */
    static Cam16 m75929b(int i3, ViewingConditions viewingConditions) {
        double dM75944j = ColorUtils.m75944j((16711680 & i3) >> 16);
        double dM75944j2 = ColorUtils.m75944j((65280 & i3) >> 8);
        double dM75944j3 = ColorUtils.m75944j(i3 & 255);
        return m75930c((0.41233895d * dM75944j) + (0.35762064d * dM75944j2) + (0.18051042d * dM75944j3), (0.2126d * dM75944j) + (0.7152d * dM75944j2) + (0.0722d * dM75944j3), (dM75944j * 0.01932141d) + (dM75944j2 * 0.11916382d) + (dM75944j3 * 0.95034478d), viewingConditions);
    }

    /* JADX INFO: renamed from: c */
    static Cam16 m75930c(double d3, double d4, double d5, ViewingConditions viewingConditions) {
        double[][] dArr = f82977k;
        double[] dArr2 = dArr[0];
        double d6 = (dArr2[0] * d3) + (dArr2[1] * d4) + (dArr2[2] * d5);
        double[] dArr3 = dArr[1];
        double d7 = (dArr3[0] * d3) + (dArr3[1] * d4) + (dArr3[2] * d5);
        double[] dArr4 = dArr[2];
        double d8 = (dArr4[0] * d3) + (dArr4[1] * d4) + (dArr4[2] * d5);
        double d9 = viewingConditions.m76290j()[0] * d6;
        double d10 = viewingConditions.m76290j()[1] * d7;
        double d11 = viewingConditions.m76290j()[2] * d8;
        double dPow = Math.pow((viewingConditions.m76284d() * Math.abs(d9)) / 100.0d, 0.42d);
        double dPow2 = Math.pow((viewingConditions.m76284d() * Math.abs(d10)) / 100.0d, 0.42d);
        double dPow3 = Math.pow((viewingConditions.m76284d() * Math.abs(d11)) / 100.0d, 0.42d);
        double dSignum = ((Math.signum(d9) * 400.0d) * dPow) / (dPow + 27.13d);
        double dSignum2 = ((Math.signum(d10) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double dSignum3 = ((Math.signum(d11) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d12 = (((dSignum * 11.0d) + ((-12.0d) * dSignum2)) + dSignum3) / 11.0d;
        double d13 = ((dSignum + dSignum2) - (dSignum3 * 2.0d)) / 9.0d;
        double d14 = dSignum2 * 20.0d;
        double d15 = (((dSignum * 20.0d) + d14) + (21.0d * dSignum3)) / 20.0d;
        double d16 = (((dSignum * 40.0d) + d14) + dSignum3) / 20.0d;
        double degrees = Math.toDegrees(Math.atan2(d13, d12));
        if (degrees < 0.0d) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double d17 = degrees;
        double radians = Math.toRadians(d17);
        double dPow4 = Math.pow((d16 * viewingConditions.m76287g()) / viewingConditions.m76282b(), viewingConditions.m76283c() * viewingConditions.m76291k()) * 100.0d;
        double d18 = dPow4 / 100.0d;
        double dM76283c = (4.0d / viewingConditions.m76283c()) * Math.sqrt(d18) * (viewingConditions.m76282b() + 4.0d) * viewingConditions.m76285e();
        double dPow5 = Math.pow(1.64d - Math.pow(0.29d, viewingConditions.m76286f()), 0.73d) * Math.pow(((((((Math.cos(Math.toRadians(d17 < 20.14d ? d17 + 360.0d : d17) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * viewingConditions.m76288h()) * viewingConditions.m76289i()) * Math.hypot(d12, d13)) / (d15 + 0.305d), 0.9d);
        double dSqrt = Math.sqrt(d18) * dPow5;
        double dM76285e = dSqrt * viewingConditions.m76285e();
        double dLog1p = Math.log1p(dM76285e * 0.0228d) * 43.859649122807014d;
        return new Cam16(d17, dSqrt, dPow4, dM76283c, dM76285e, Math.sqrt((dPow5 * viewingConditions.m76283c()) / (viewingConditions.m76282b() + 4.0d)) * 50.0d, (1.7000000000000002d * dPow4) / ((0.007d * dPow4) + 1.0d), dLog1p * Math.cos(radians), dLog1p * Math.sin(radians));
    }

    /* JADX INFO: renamed from: d */
    public double m75931d() {
        return this.f82980b;
    }

    /* JADX INFO: renamed from: e */
    public double m75932e() {
        return this.f82979a;
    }

    /* JADX INFO: renamed from: f */
    public double m75933f() {
        return this.f82981c;
    }

    /* JADX INFO: renamed from: g */
    double[] m75934g(ViewingConditions viewingConditions, double[] dArr) {
        double dPow = Math.pow(((m75931d() == 0.0d || m75933f() == 0.0d) ? 0.0d : m75931d() / Math.sqrt(m75933f() / 100.0d)) / Math.pow(1.64d - Math.pow(0.29d, viewingConditions.m76286f()), 0.73d), 1.1111111111111112d);
        double radians = Math.toRadians(m75932e());
        double dCos = (Math.cos(2.0d + radians) + 3.8d) * 0.25d;
        double dM76282b = viewingConditions.m76282b() * Math.pow(m75933f() / 100.0d, (1.0d / viewingConditions.m76283c()) / viewingConditions.m76291k());
        double dM76288h = dCos * 3846.153846153846d * viewingConditions.m76288h() * viewingConditions.m76289i();
        double dM76287g = dM76282b / viewingConditions.m76287g();
        double dSin = Math.sin(radians);
        double dCos2 = Math.cos(radians);
        double d3 = (((0.305d + dM76287g) * 23.0d) * dPow) / (((dM76288h * 23.0d) + ((11.0d * dPow) * dCos2)) + ((dPow * 108.0d) * dSin));
        double d4 = dCos2 * d3;
        double d5 = d3 * dSin;
        double d6 = dM76287g * 460.0d;
        double d7 = (((451.0d * d4) + d6) + (288.0d * d5)) / 1403.0d;
        double d8 = ((d6 - (891.0d * d4)) - (261.0d * d5)) / 1403.0d;
        double d9 = ((d6 - (d4 * 220.0d)) - (d5 * 6300.0d)) / 1403.0d;
        double dSignum = Math.signum(d7) * (100.0d / viewingConditions.m76284d()) * Math.pow(Math.max(0.0d, (Math.abs(d7) * 27.13d) / (400.0d - Math.abs(d7))), 2.380952380952381d);
        double dSignum2 = Math.signum(d8) * (100.0d / viewingConditions.m76284d()) * Math.pow(Math.max(0.0d, (Math.abs(d8) * 27.13d) / (400.0d - Math.abs(d8))), 2.380952380952381d);
        double dSignum3 = Math.signum(d9) * (100.0d / viewingConditions.m76284d()) * Math.pow(Math.max(0.0d, (Math.abs(d9) * 27.13d) / (400.0d - Math.abs(d9))), 2.380952380952381d);
        double d10 = dSignum / viewingConditions.m76290j()[0];
        double d11 = dSignum2 / viewingConditions.m76290j()[1];
        double d12 = dSignum3 / viewingConditions.m76290j()[2];
        double[][] dArr2 = f82978l;
        double[] dArr3 = dArr2[0];
        double d13 = (dArr3[0] * d10) + (dArr3[1] * d11) + (dArr3[2] * d12);
        double[] dArr4 = dArr2[1];
        double d14 = (dArr4[0] * d10) + (dArr4[1] * d11) + (dArr4[2] * d12);
        double[] dArr5 = dArr2[2];
        double d15 = (d10 * dArr5[0]) + (d11 * dArr5[1]) + (d12 * dArr5[2]);
        if (dArr == null) {
            return new double[]{d13, d14, d15};
        }
        dArr[0] = d13;
        dArr[1] = d14;
        dArr[2] = d15;
        return dArr;
    }
}
