package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CurveFit {

    /* JADX INFO: loaded from: classes12.dex */
    static class Constant extends CurveFit {

        /* JADX INFO: renamed from: a */
        double f32418a;

        /* JADX INFO: renamed from: b */
        double[] f32419b;

        Constant(double d3, double[] dArr) {
            this.f32418a = d3;
            this.f32419b = dArr;
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        /* JADX INFO: renamed from: c */
        public double mo24628c(double d3, int i3) {
            return this.f32419b[i3];
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        /* JADX INFO: renamed from: d */
        public void mo24629d(double d3, double[] dArr) {
            double[] dArr2 = this.f32419b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        /* JADX INFO: renamed from: e */
        public void mo24630e(double d3, float[] fArr) {
            int i3 = 0;
            while (true) {
                double[] dArr = this.f32419b;
                if (i3 >= dArr.length) {
                    return;
                }
                fArr[i3] = (float) dArr[i3];
                i3++;
            }
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        /* JADX INFO: renamed from: f */
        public double mo24631f(double d3, int i3) {
            return 0.0d;
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        /* JADX INFO: renamed from: g */
        public void mo24632g(double d3, double[] dArr) {
            for (int i3 = 0; i3 < this.f32419b.length; i3++) {
                dArr[i3] = 0.0d;
            }
        }

        @Override // androidx.constraintlayout.core.motion.utils.CurveFit
        /* JADX INFO: renamed from: h */
        public double[] mo24633h() {
            return new double[]{this.f32418a};
        }
    }

    /* JADX INFO: renamed from: a */
    public static CurveFit m24645a(int i3, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i3 = 2;
        }
        if (i3 != 0) {
            return i3 != 2 ? new LinearCurveFit(dArr, dArr2) : new Constant(dArr[0], dArr2[0]);
        }
        return new MonotonicCurveFit(dArr, dArr2);
    }

    /* JADX INFO: renamed from: b */
    public static CurveFit m24646b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new ArcCurveFit(iArr, dArr, dArr2);
    }

    /* JADX INFO: renamed from: c */
    public abstract double mo24628c(double d3, int i3);

    /* JADX INFO: renamed from: d */
    public abstract void mo24629d(double d3, double[] dArr);

    /* JADX INFO: renamed from: e */
    public abstract void mo24630e(double d3, float[] fArr);

    /* JADX INFO: renamed from: f */
    public abstract double mo24631f(double d3, int i3);

    /* JADX INFO: renamed from: g */
    public abstract void mo24632g(double d3, double[] dArr);

    /* JADX INFO: renamed from: h */
    public abstract double[] mo24633h();
}
