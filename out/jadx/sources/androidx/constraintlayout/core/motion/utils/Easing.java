package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public class Easing {

    /* JADX INFO: renamed from: b */
    static Easing f32420b = new Easing();

    /* JADX INFO: renamed from: c */
    public static String[] f32421c = {"standard", "accelerate", "decelerate", "linear"};

    /* JADX INFO: renamed from: a */
    String f32422a = "identity";

    /* JADX INFO: loaded from: classes2.dex */
    static class CubicEasing extends Easing {

        /* JADX INFO: renamed from: h */
        private static double f32423h = 0.01d;

        /* JADX INFO: renamed from: i */
        private static double f32424i = 1.0E-4d;

        /* JADX INFO: renamed from: d */
        double f32425d;

        /* JADX INFO: renamed from: e */
        double f32426e;

        /* JADX INFO: renamed from: f */
        double f32427f;

        /* JADX INFO: renamed from: g */
        double f32428g;

        CubicEasing(String str) {
            this.f32422a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f32425d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i3 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i3);
            this.f32426e = Double.parseDouble(str.substring(i3, iIndexOf3).trim());
            int i4 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i4);
            this.f32427f = Double.parseDouble(str.substring(i4, iIndexOf4).trim());
            int i5 = iIndexOf4 + 1;
            this.f32428g = Double.parseDouble(str.substring(i5, str.indexOf(41, i5)).trim());
        }

        /* JADX INFO: renamed from: d */
        private double m24650d(double d3) {
            double d4 = 1.0d - d3;
            double d5 = 3.0d * d4;
            return (this.f32425d * d4 * d5 * d3) + (this.f32427f * d5 * d3 * d3) + (d3 * d3 * d3);
        }

        /* JADX INFO: renamed from: e */
        private double m24651e(double d3) {
            double d4 = 1.0d - d3;
            double d5 = 3.0d * d4;
            return (this.f32426e * d4 * d5 * d3) + (this.f32428g * d5 * d3 * d3) + (d3 * d3 * d3);
        }

        @Override // androidx.constraintlayout.core.motion.utils.Easing
        /* JADX INFO: renamed from: a */
        public double mo24648a(double d3) {
            if (d3 <= 0.0d) {
                return 0.0d;
            }
            if (d3 >= 1.0d) {
                return 1.0d;
            }
            double d4 = 0.5d;
            double d5 = 0.5d;
            while (d4 > f32423h) {
                d4 *= 0.5d;
                d5 = m24650d(d5) < d3 ? d5 + d4 : d5 - d4;
            }
            double d6 = d5 - d4;
            double dM24650d = m24650d(d6);
            double d7 = d5 + d4;
            double dM24650d2 = m24650d(d7);
            double dM24651e = m24651e(d6);
            return (((m24651e(d7) - dM24651e) * (d3 - dM24650d)) / (dM24650d2 - dM24650d)) + dM24651e;
        }

        @Override // androidx.constraintlayout.core.motion.utils.Easing
        /* JADX INFO: renamed from: b */
        public double mo24649b(double d3) {
            double d4 = 0.5d;
            double d5 = 0.5d;
            while (d4 > f32424i) {
                d4 *= 0.5d;
                d5 = m24650d(d5) < d3 ? d5 + d4 : d5 - d4;
            }
            double d6 = d5 - d4;
            double d7 = d5 + d4;
            return (m24651e(d7) - m24651e(d6)) / (m24650d(d7) - m24650d(d6));
        }
    }

    /* JADX INFO: renamed from: c */
    public static Easing m24647c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new CubicEasing(str);
        }
        if (str.startsWith("spline")) {
            return new StepCurve(str);
        }
        if (str.startsWith("Schlick")) {
            return new Schlick(str);
        }
        switch (str) {
            case "accelerate":
                return new CubicEasing("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new CubicEasing("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
                return new CubicEasing("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
                return new CubicEasing("cubic(1, 1, 0, 0)");
            case "overshoot":
                return new CubicEasing("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
                return new CubicEasing("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f32421c));
                return f32420b;
        }
    }

    /* JADX INFO: renamed from: a */
    public double mo24648a(double d3) {
        return d3;
    }

    /* JADX INFO: renamed from: b */
    public double mo24649b(double d3) {
        return 1.0d;
    }

    public String toString() {
        return this.f32422a;
    }
}
