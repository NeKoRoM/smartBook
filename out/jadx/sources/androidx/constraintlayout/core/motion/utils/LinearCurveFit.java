package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes5.dex */
public class LinearCurveFit extends CurveFit {

    /* JADX INFO: renamed from: a */
    private double[] f32472a;

    /* JADX INFO: renamed from: b */
    private double[][] f32473b;

    /* JADX INFO: renamed from: c */
    private double f32474c;

    /* JADX INFO: renamed from: d */
    private boolean f32475d = true;

    /* JADX INFO: renamed from: e */
    double[] f32476e;

    public LinearCurveFit(double[] dArr, double[][] dArr2) {
        this.f32474c = Double.NaN;
        int length = dArr2[0].length;
        this.f32476e = new double[length];
        this.f32472a = dArr;
        this.f32473b = dArr2;
        if (length > 2) {
            double d3 = 0.0d;
            double d4 = 0.0d;
            int i3 = 0;
            while (i3 < dArr.length) {
                double d5 = dArr2[i3][0];
                if (i3 > 0) {
                    Math.hypot(d5 - d3, d5 - d4);
                }
                i3++;
                d3 = d5;
                d4 = d3;
            }
            this.f32474c = 0.0d;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: c */
    public double mo24628c(double d3, int i3) {
        double d4;
        double d5;
        double dMo24631f;
        double[] dArr = this.f32472a;
        int length = dArr.length;
        int i4 = 0;
        if (this.f32475d) {
            double d6 = dArr[0];
            if (d3 <= d6) {
                d4 = this.f32473b[0][i3];
                d5 = d3 - d6;
                dMo24631f = mo24631f(d6, i3);
            } else {
                int i5 = length - 1;
                double d7 = dArr[i5];
                if (d3 >= d7) {
                    d4 = this.f32473b[i5][i3];
                    d5 = d3 - d7;
                    dMo24631f = mo24631f(d7, i3);
                }
            }
            return d4 + (d5 * dMo24631f);
        }
        if (d3 <= dArr[0]) {
            return this.f32473b[0][i3];
        }
        int i6 = length - 1;
        if (d3 >= dArr[i6]) {
            return this.f32473b[i6][i3];
        }
        while (i4 < length - 1) {
            double[] dArr2 = this.f32472a;
            double d8 = dArr2[i4];
            if (d3 == d8) {
                return this.f32473b[i4][i3];
            }
            int i7 = i4 + 1;
            double d9 = dArr2[i7];
            if (d3 < d9) {
                double d10 = (d3 - d8) / (d9 - d8);
                double[][] dArr3 = this.f32473b;
                return (dArr3[i4][i3] * (1.0d - d10)) + (dArr3[i7][i3] * d10);
            }
            i4 = i7;
        }
        return 0.0d;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: d */
    public void mo24629d(double d3, double[] dArr) {
        double[] dArr2 = this.f32472a;
        int length = dArr2.length;
        int i3 = 0;
        int length2 = this.f32473b[0].length;
        if (this.f32475d) {
            double d4 = dArr2[0];
            if (d3 <= d4) {
                mo24632g(d4, this.f32476e);
                for (int i4 = 0; i4 < length2; i4++) {
                    dArr[i4] = this.f32473b[0][i4] + ((d3 - this.f32472a[0]) * this.f32476e[i4]);
                }
                return;
            }
            int i5 = length - 1;
            double d5 = dArr2[i5];
            if (d3 >= d5) {
                mo24632g(d5, this.f32476e);
                while (i3 < length2) {
                    dArr[i3] = this.f32473b[i5][i3] + ((d3 - this.f32472a[i5]) * this.f32476e[i3]);
                    i3++;
                }
                return;
            }
        } else {
            if (d3 <= dArr2[0]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    dArr[i6] = this.f32473b[0][i6];
                }
                return;
            }
            int i7 = length - 1;
            if (d3 >= dArr2[i7]) {
                while (i3 < length2) {
                    dArr[i3] = this.f32473b[i7][i3];
                    i3++;
                }
                return;
            }
        }
        int i8 = 0;
        while (i8 < length - 1) {
            if (d3 == this.f32472a[i8]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    dArr[i9] = this.f32473b[i8][i9];
                }
            }
            double[] dArr3 = this.f32472a;
            int i10 = i8 + 1;
            double d6 = dArr3[i10];
            if (d3 < d6) {
                double d7 = dArr3[i8];
                double d8 = (d3 - d7) / (d6 - d7);
                while (i3 < length2) {
                    double[][] dArr4 = this.f32473b;
                    dArr[i3] = (dArr4[i8][i3] * (1.0d - d8)) + (dArr4[i10][i3] * d8);
                    i3++;
                }
                return;
            }
            i8 = i10;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: e */
    public void mo24630e(double d3, float[] fArr) {
        double[] dArr = this.f32472a;
        int length = dArr.length;
        int i3 = 0;
        int length2 = this.f32473b[0].length;
        if (this.f32475d) {
            double d4 = dArr[0];
            if (d3 <= d4) {
                mo24632g(d4, this.f32476e);
                for (int i4 = 0; i4 < length2; i4++) {
                    fArr[i4] = (float) (this.f32473b[0][i4] + ((d3 - this.f32472a[0]) * this.f32476e[i4]));
                }
                return;
            }
            int i5 = length - 1;
            double d5 = dArr[i5];
            if (d3 >= d5) {
                mo24632g(d5, this.f32476e);
                while (i3 < length2) {
                    fArr[i3] = (float) (this.f32473b[i5][i3] + ((d3 - this.f32472a[i5]) * this.f32476e[i3]));
                    i3++;
                }
                return;
            }
        } else {
            if (d3 <= dArr[0]) {
                for (int i6 = 0; i6 < length2; i6++) {
                    fArr[i6] = (float) this.f32473b[0][i6];
                }
                return;
            }
            int i7 = length - 1;
            if (d3 >= dArr[i7]) {
                while (i3 < length2) {
                    fArr[i3] = (float) this.f32473b[i7][i3];
                    i3++;
                }
                return;
            }
        }
        int i8 = 0;
        while (i8 < length - 1) {
            if (d3 == this.f32472a[i8]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    fArr[i9] = (float) this.f32473b[i8][i9];
                }
            }
            double[] dArr2 = this.f32472a;
            int i10 = i8 + 1;
            double d6 = dArr2[i10];
            if (d3 < d6) {
                double d7 = dArr2[i8];
                double d8 = (d3 - d7) / (d6 - d7);
                while (i3 < length2) {
                    double[][] dArr3 = this.f32473b;
                    fArr[i3] = (float) ((dArr3[i8][i3] * (1.0d - d8)) + (dArr3[i10][i3] * d8));
                    i3++;
                }
                return;
            }
            i8 = i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
      0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: f */
    public double mo24631f(double d3, int i3) {
        double[] dArr = this.f32472a;
        int length = dArr.length;
        int i4 = 0;
        double d4 = dArr[0];
        if (d3 < d4) {
            d3 = d4;
        } else {
            d4 = dArr[length - 1];
            if (d3 >= d4) {
                d3 = d4;
            }
        }
        while (i4 < length - 1) {
            double[] dArr2 = this.f32472a;
            int i5 = i4 + 1;
            double d5 = dArr2[i5];
            if (d3 <= d5) {
                double d6 = d5 - dArr2[i4];
                double[][] dArr3 = this.f32473b;
                return (dArr3[i5][i3] - dArr3[i4][i3]) / d6;
            }
            i4 = i5;
        }
        return 0.0d;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
      0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: g */
    public void mo24632g(double d3, double[] dArr) {
        double[] dArr2 = this.f32472a;
        int length = dArr2.length;
        int length2 = this.f32473b[0].length;
        double d4 = dArr2[0];
        if (d3 <= d4) {
            d3 = d4;
        } else {
            d4 = dArr2[length - 1];
            if (d3 >= d4) {
                d3 = d4;
            }
        }
        int i3 = 0;
        while (i3 < length - 1) {
            double[] dArr3 = this.f32472a;
            int i4 = i3 + 1;
            double d5 = dArr3[i4];
            if (d3 <= d5) {
                double d6 = d5 - dArr3[i3];
                for (int i5 = 0; i5 < length2; i5++) {
                    double[][] dArr4 = this.f32473b;
                    dArr[i5] = (dArr4[i4][i5] - dArr4[i3][i5]) / d6;
                }
                return;
            }
            i3 = i4;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: h */
    public double[] mo24633h() {
        return this.f32472a;
    }
}
