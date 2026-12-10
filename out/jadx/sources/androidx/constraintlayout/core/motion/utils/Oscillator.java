package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class Oscillator {

    /* JADX INFO: renamed from: c */
    double[] f32484c;

    /* JADX INFO: renamed from: d */
    String f32485d;

    /* JADX INFO: renamed from: e */
    MonotonicCurveFit f32486e;

    /* JADX INFO: renamed from: f */
    int f32487f;

    /* JADX INFO: renamed from: a */
    float[] f32482a = new float[0];

    /* JADX INFO: renamed from: b */
    double[] f32483b = new double[0];

    /* JADX INFO: renamed from: g */
    double f32488g = 6.283185307179586d;

    /* JADX INFO: renamed from: h */
    private boolean f32489h = false;

    /* JADX INFO: renamed from: a */
    public void m24686a(double d3, float f3) {
        int length = this.f32482a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f32483b, d3);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f32483b = Arrays.copyOf(this.f32483b, length);
        this.f32482a = Arrays.copyOf(this.f32482a, length);
        this.f32484c = new double[length];
        double[] dArr = this.f32483b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f32483b[iBinarySearch] = d3;
        this.f32482a[iBinarySearch] = f3;
        this.f32489h = false;
    }

    /* JADX INFO: renamed from: b */
    double m24687b(double d3) {
        if (d3 <= 0.0d) {
            return 0.0d;
        }
        if (d3 >= 1.0d) {
            return 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f32483b, d3);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        float[] fArr = this.f32482a;
        float f3 = fArr[iBinarySearch];
        int i3 = iBinarySearch - 1;
        float f4 = fArr[i3];
        double d4 = f3 - f4;
        double[] dArr = this.f32483b;
        double d5 = dArr[iBinarySearch];
        double d6 = dArr[i3];
        double d7 = d4 / (d5 - d6);
        return (d3 * d7) + (((double) f4) - (d7 * d6));
    }

    /* JADX INFO: renamed from: c */
    double m24688c(double d3) {
        if (d3 <= 0.0d) {
            return 0.0d;
        }
        if (d3 >= 1.0d) {
            return 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f32483b, d3);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        float[] fArr = this.f32482a;
        float f3 = fArr[iBinarySearch];
        int i3 = iBinarySearch - 1;
        float f4 = fArr[i3];
        double d4 = f3 - f4;
        double[] dArr = this.f32483b;
        double d5 = dArr[iBinarySearch];
        double d6 = dArr[i3];
        double d7 = d4 / (d5 - d6);
        return this.f32484c[i3] + ((((double) f4) - (d7 * d6)) * (d3 - d6)) + ((d7 * ((d3 * d3) - (d6 * d6))) / 2.0d);
    }

    /* JADX INFO: renamed from: d */
    public double m24689d(double d3, double d4, double d5) {
        double dM24688c = d4 + m24688c(d3);
        double dM24687b = m24687b(d3) + d5;
        switch (this.f32487f) {
            case 1:
                return 0.0d;
            case 2:
                return dM24687b * 4.0d * Math.signum((((dM24688c * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return dM24687b * 2.0d;
            case 4:
                return (-dM24687b) * 2.0d;
            case 5:
                double d6 = this.f32488g;
                return (-d6) * dM24687b * Math.sin(d6 * dM24688c);
            case 6:
                return dM24687b * 4.0d * ((((dM24688c * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            case 7:
                return this.f32486e.mo24631f(dM24688c % 1.0d, 0);
            default:
                double d7 = this.f32488g;
                return dM24687b * d7 * Math.cos(d7 * dM24688c);
        }
    }

    /* JADX INFO: renamed from: e */
    public double m24690e(double d3, double d4) {
        double dAbs;
        double dM24688c = m24688c(d3) + d4;
        switch (this.f32487f) {
            case 1:
                return Math.signum(0.5d - (dM24688c % 1.0d));
            case 2:
                dAbs = Math.abs((((dM24688c * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((dM24688c * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((dM24688c * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f32488g * (d4 + dM24688c));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((dM24688c * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            case 7:
                return this.f32486e.mo24628c(dM24688c % 1.0d, 0);
            default:
                return Math.sin(this.f32488g * dM24688c);
        }
        return 1.0d - dAbs;
    }

    /* JADX INFO: renamed from: f */
    public void m24691f() {
        double d3 = 0.0d;
        int i3 = 0;
        while (true) {
            float[] fArr = this.f32482a;
            if (i3 >= fArr.length) {
                break;
            }
            d3 += (double) fArr[i3];
            i3++;
        }
        double d4 = 0.0d;
        int i4 = 1;
        while (true) {
            float[] fArr2 = this.f32482a;
            if (i4 >= fArr2.length) {
                break;
            }
            int i5 = i4 - 1;
            float f3 = (fArr2[i5] + fArr2[i4]) / 2.0f;
            double[] dArr = this.f32483b;
            d4 += (dArr[i4] - dArr[i5]) * ((double) f3);
            i4++;
        }
        int i6 = 0;
        while (true) {
            float[] fArr3 = this.f32482a;
            if (i6 >= fArr3.length) {
                break;
            }
            fArr3[i6] = fArr3[i6] * ((float) (d3 / d4));
            i6++;
        }
        this.f32484c[0] = 0.0d;
        int i7 = 1;
        while (true) {
            float[] fArr4 = this.f32482a;
            if (i7 >= fArr4.length) {
                this.f32489h = true;
                return;
            }
            int i8 = i7 - 1;
            float f4 = (fArr4[i8] + fArr4[i7]) / 2.0f;
            double[] dArr2 = this.f32483b;
            double d5 = dArr2[i7] - dArr2[i8];
            double[] dArr3 = this.f32484c;
            dArr3[i7] = dArr3[i8] + (d5 * ((double) f4));
            i7++;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m24692g(int i3, String str) {
        this.f32487f = i3;
        this.f32485d = str;
        if (str != null) {
            this.f32486e = MonotonicCurveFit.m24682i(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f32483b) + " period=" + Arrays.toString(this.f32482a);
    }
}
