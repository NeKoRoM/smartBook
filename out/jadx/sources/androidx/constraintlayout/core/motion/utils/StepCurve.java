package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class StepCurve extends Easing {

    /* JADX INFO: renamed from: d */
    MonotonicCurveFit f32515d;

    StepCurve(String str) {
        this.f32422a = str;
        double[] dArr = new double[str.length() / 2];
        int iIndexOf = str.indexOf(40) + 1;
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        int i3 = 0;
        while (iIndexOf2 != -1) {
            dArr[i3] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(44, iIndexOf);
            i3++;
        }
        dArr[i3] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
        this.f32515d = m24712d(Arrays.copyOf(dArr, i3 + 1));
    }

    /* JADX INFO: renamed from: d */
    private static MonotonicCurveFit m24712d(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d3 = 1.0d / ((double) length2);
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i3 = 0; i3 < dArr.length; i3++) {
            double d4 = dArr[i3];
            int i4 = i3 + length2;
            dArr2[i4][0] = d4;
            double d5 = ((double) i3) * d3;
            dArr3[i4] = d5;
            if (i3 > 0) {
                int i5 = (length2 * 2) + i3;
                dArr2[i5][0] = d4 + 1.0d;
                dArr3[i5] = d5 + 1.0d;
                int i6 = i3 - 1;
                dArr2[i6][0] = (d4 - 1.0d) - d3;
                dArr3[i6] = (d5 - 1.0d) - d3;
            }
        }
        MonotonicCurveFit monotonicCurveFit = new MonotonicCurveFit(dArr3, dArr2);
        PrintStream printStream = System.out;
        printStream.println(" 0 " + monotonicCurveFit.mo24628c(0.0d, 0));
        printStream.println(" 1 " + monotonicCurveFit.mo24628c(1.0d, 0));
        return monotonicCurveFit;
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    /* JADX INFO: renamed from: a */
    public double mo24648a(double d3) {
        return this.f32515d.mo24628c(d3, 0);
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    /* JADX INFO: renamed from: b */
    public double mo24649b(double d3) {
        return this.f32515d.mo24631f(d3, 0);
    }
}
