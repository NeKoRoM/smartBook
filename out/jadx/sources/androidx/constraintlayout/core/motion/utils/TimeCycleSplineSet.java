package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import com.json.C14170v8;
import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes13.dex */
public abstract class TimeCycleSplineSet {

    /* JADX INFO: renamed from: k */
    protected static float f32539k = 6.2831855f;

    /* JADX INFO: renamed from: a */
    protected CurveFit f32540a;

    /* JADX INFO: renamed from: e */
    protected int f32544e;

    /* JADX INFO: renamed from: f */
    protected String f32545f;

    /* JADX INFO: renamed from: i */
    protected long f32548i;

    /* JADX INFO: renamed from: b */
    protected int f32541b = 0;

    /* JADX INFO: renamed from: c */
    protected int[] f32542c = new int[10];

    /* JADX INFO: renamed from: d */
    protected float[][] f32543d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* JADX INFO: renamed from: g */
    protected float[] f32546g = new float[3];

    /* JADX INFO: renamed from: h */
    protected boolean f32547h = false;

    /* JADX INFO: renamed from: j */
    protected float f32549j = Float.NaN;

    /* JADX INFO: loaded from: classes8.dex */
    public static class CustomSet extends TimeCycleSplineSet {

        /* JADX INFO: renamed from: l */
        KeyFrameArray.CustomArray f32550l;

        /* JADX INFO: renamed from: m */
        KeyFrameArray.FloatArray f32551m;

        /* JADX INFO: renamed from: n */
        float[] f32552n;

        /* JADX INFO: renamed from: o */
        float[] f32553o;

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        /* JADX INFO: renamed from: b */
        public void mo24720b(int i3, float f3, float f4, int i4, float f5) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        /* JADX INFO: renamed from: e */
        public void mo24723e(int i3) {
            int iM24671b = this.f32550l.m24671b();
            int iM24500b = this.f32550l.m24672c(0).m24500b();
            double[] dArr = new double[iM24671b];
            int i4 = iM24500b + 2;
            this.f32552n = new float[i4];
            this.f32553o = new float[iM24500b];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iM24671b, i4);
            for (int i5 = 0; i5 < iM24671b; i5++) {
                int iM24670a = this.f32550l.m24670a(i5);
                CustomAttribute customAttributeM24672c = this.f32550l.m24672c(i5);
                float[] fArrM24681c = this.f32551m.m24681c(i5);
                dArr[i5] = ((double) iM24670a) * 0.01d;
                customAttributeM24672c.m24499a(this.f32552n);
                int i6 = 0;
                while (true) {
                    float[] fArr = this.f32552n;
                    if (i6 < fArr.length) {
                        dArr2[i5][i6] = fArr[i6];
                        i6++;
                    }
                }
                double[] dArr3 = dArr2[i5];
                dArr3[iM24500b] = fArrM24681c[0];
                dArr3[iM24500b + 1] = fArrM24681c[1];
            }
            this.f32540a = CurveFit.m24645a(i3, dArr, dArr2);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class CustomVarSet extends TimeCycleSplineSet {

        /* JADX INFO: renamed from: l */
        KeyFrameArray.CustomVar f32554l;

        /* JADX INFO: renamed from: m */
        KeyFrameArray.FloatArray f32555m;

        /* JADX INFO: renamed from: n */
        float[] f32556n;

        /* JADX INFO: renamed from: o */
        float[] f32557o;

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        /* JADX INFO: renamed from: b */
        public void mo24720b(int i3, float f3, float f4, int i4, float f5) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        /* JADX INFO: renamed from: e */
        public void mo24723e(int i3) {
            int iM24677e = this.f32554l.m24677e();
            int iM24514m = this.f32554l.m24678f(0).m24514m();
            double[] dArr = new double[iM24677e];
            int i4 = iM24514m + 2;
            this.f32556n = new float[i4];
            this.f32557o = new float[iM24514m];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iM24677e, i4);
            for (int i5 = 0; i5 < iM24677e; i5++) {
                int iM24675c = this.f32554l.m24675c(i5);
                CustomVariable customVariableM24678f = this.f32554l.m24678f(i5);
                float[] fArrM24681c = this.f32555m.m24681c(i5);
                dArr[i5] = ((double) iM24675c) * 0.01d;
                customVariableM24678f.m24512k(this.f32556n);
                int i6 = 0;
                while (true) {
                    float[] fArr = this.f32556n;
                    if (i6 < fArr.length) {
                        dArr2[i5][i6] = fArr[i6];
                        i6++;
                    }
                }
                double[] dArr3 = dArr2[i5];
                dArr3[iM24514m] = fArrM24681c[0];
                dArr3[iM24514m + 1] = fArrM24681c[1];
            }
            this.f32540a = CurveFit.m24645a(i3, dArr, dArr2);
        }

        /* JADX INFO: renamed from: f */
        public void m24724f(int i3, CustomVariable customVariable, float f3, int i4, float f4) {
            this.f32554l.m24673a(i3, customVariable);
            this.f32555m.m24679a(i3, new float[]{f3, f4});
            this.f32541b = Math.max(this.f32541b, i4);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    protected static class Sort {
        /* JADX INFO: renamed from: a */
        static void m24725a(int[] iArr, float[][] fArr, int i3, int i4) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i4;
            iArr2[1] = i3;
            int i5 = 2;
            while (i5 > 0) {
                int i6 = iArr2[i5 - 1];
                int i7 = i5 - 2;
                int i8 = iArr2[i7];
                if (i6 < i8) {
                    int iM24726b = m24726b(iArr, fArr, i6, i8);
                    iArr2[i7] = iM24726b - 1;
                    iArr2[i5 - 1] = i6;
                    int i9 = i5 + 1;
                    iArr2[i5] = i8;
                    i5 += 2;
                    iArr2[i9] = iM24726b + 1;
                } else {
                    i5 = i7;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private static int m24726b(int[] iArr, float[][] fArr, int i3, int i4) {
            int i5 = iArr[i4];
            int i6 = i3;
            while (i3 < i4) {
                if (iArr[i3] <= i5) {
                    m24727c(iArr, fArr, i6, i3);
                    i6++;
                }
                i3++;
            }
            m24727c(iArr, fArr, i6, i4);
            return i6;
        }

        /* JADX INFO: renamed from: c */
        private static void m24727c(int[] iArr, float[][] fArr, int i3, int i4) {
            int i5 = iArr[i3];
            iArr[i3] = iArr[i4];
            iArr[i4] = i5;
            float[] fArr2 = fArr[i3];
            fArr[i3] = fArr[i4];
            fArr[i4] = fArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    protected float m24719a(float f3) {
        float fAbs;
        switch (this.f32541b) {
            case 1:
                return Math.signum(f3 * f32539k);
            case 2:
                fAbs = Math.abs(f3);
                break;
            case 3:
                return (((f3 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f3 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f3 * f32539k);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f3 * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f3 * f32539k);
        }
        return 1.0f - fAbs;
    }

    /* JADX INFO: renamed from: b */
    public void mo24720b(int i3, float f3, float f4, int i4, float f5) {
        int[] iArr = this.f32542c;
        int i5 = this.f32544e;
        iArr[i5] = i3;
        float[] fArr = this.f32543d[i5];
        fArr[0] = f3;
        fArr[1] = f4;
        fArr[2] = f5;
        this.f32541b = Math.max(this.f32541b, i4);
        this.f32544e++;
    }

    /* JADX INFO: renamed from: c */
    protected void m24721c(long j3) {
        this.f32548i = j3;
    }

    /* JADX INFO: renamed from: d */
    public void m24722d(String str) {
        this.f32545f = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX INFO: renamed from: e */
    public void mo24723e(int i3) {
        int i4 = this.f32544e;
        if (i4 == 0) {
            System.err.println("Error no points added to " + this.f32545f);
            return;
        }
        Sort.m24725a(this.f32542c, this.f32543d, 0, i4 - 1);
        int i5 = 1;
        int i6 = 0;
        while (true) {
            int[] iArr = this.f32542c;
            if (i5 >= iArr.length) {
                break;
            }
            if (iArr[i5] != iArr[i5 - 1]) {
                i6++;
            }
            i5++;
        }
        if (i6 == 0) {
            i6 = 1;
        }
        double[] dArr = new double[i6];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i6, 3);
        int i7 = 0;
        for (int i8 = 0; i8 < this.f32544e; i8++) {
            if (i8 > 0) {
                int[] iArr2 = this.f32542c;
                if (iArr2[i8] != iArr2[i8 - 1]) {
                    dArr[i7] = ((double) this.f32542c[i8]) * 0.01d;
                    double[] dArr3 = dArr2[i7];
                    float[] fArr = this.f32543d[i8];
                    dArr3[0] = fArr[0];
                    dArr3[1] = fArr[1];
                    dArr3[2] = fArr[2];
                    i7++;
                }
            } else {
                dArr[i7] = ((double) this.f32542c[i8]) * 0.01d;
                double[] dArr4 = dArr2[i7];
                float[] fArr2 = this.f32543d[i8];
                dArr4[0] = fArr2[0];
                dArr4[1] = fArr2[1];
                dArr4[2] = fArr2[2];
                i7++;
            }
        }
        this.f32540a = CurveFit.m24645a(i3, dArr, dArr2);
    }

    public String toString() {
        String str = this.f32545f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i3 = 0; i3 < this.f32544e; i3++) {
            str = str + C14170v8.i.f104246d + this.f32542c[i3] + " , " + decimalFormat.format(this.f32543d[i3]) + "] ";
        }
        return str;
    }
}
