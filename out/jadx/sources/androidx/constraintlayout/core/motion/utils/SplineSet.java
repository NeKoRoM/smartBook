package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.MotionWidget;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class SplineSet {

    /* JADX INFO: renamed from: a */
    protected CurveFit f32492a;

    /* JADX INFO: renamed from: b */
    protected int[] f32493b = new int[10];

    /* JADX INFO: renamed from: c */
    protected float[] f32494c = new float[10];

    /* JADX INFO: renamed from: d */
    private int f32495d;

    /* JADX INFO: renamed from: e */
    private String f32496e;

    /* JADX INFO: loaded from: classes3.dex */
    private static class CoreSpline extends SplineSet {

        /* JADX INFO: renamed from: f */
        String f32497f;

        /* JADX INFO: renamed from: g */
        long f32498g;

        CoreSpline(String str, long j3) {
            this.f32497f = str;
            this.f32498g = j3;
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: f */
        public void mo24700f(TypedValues typedValues, float f3) {
            typedValues.mo24531b(typedValues.mo24534e(this.f32497f), m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class CustomSet extends SplineSet {

        /* JADX INFO: renamed from: f */
        KeyFrameArray.CustomArray f32499f;

        /* JADX INFO: renamed from: g */
        float[] f32500g;

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: e */
        public void mo24699e(int i3, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: h */
        public void mo24702h(int i3) {
            int iM24671b = this.f32499f.m24671b();
            int iM24500b = this.f32499f.m24672c(0).m24500b();
            double[] dArr = new double[iM24671b];
            this.f32500g = new float[iM24500b];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iM24671b, iM24500b);
            for (int i4 = 0; i4 < iM24671b; i4++) {
                int iM24670a = this.f32499f.m24670a(i4);
                CustomAttribute customAttributeM24672c = this.f32499f.m24672c(i4);
                dArr[i4] = ((double) iM24670a) * 0.01d;
                customAttributeM24672c.m24499a(this.f32500g);
                int i5 = 0;
                while (true) {
                    float[] fArr = this.f32500g;
                    if (i5 < fArr.length) {
                        dArr2[i4][i5] = fArr[i5];
                        i5++;
                    }
                }
            }
            this.f32492a = CurveFit.m24645a(i3, dArr, dArr2);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class CustomSpline extends SplineSet {

        /* JADX INFO: renamed from: f */
        String f32501f;

        /* JADX INFO: renamed from: g */
        KeyFrameArray.CustomVar f32502g;

        /* JADX INFO: renamed from: h */
        float[] f32503h;

        public CustomSpline(String str, KeyFrameArray.CustomVar customVar) {
            this.f32501f = str.split(StringUtils.COMMA)[1];
            this.f32502g = customVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: e */
        public void mo24699e(int i3, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: f */
        public void mo24700f(TypedValues typedValues, float f3) {
            m24704j((MotionWidget) typedValues, f3);
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: h */
        public void mo24702h(int i3) {
            int iM24677e = this.f32502g.m24677e();
            int iM24514m = this.f32502g.m24678f(0).m24514m();
            double[] dArr = new double[iM24677e];
            this.f32503h = new float[iM24514m];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iM24677e, iM24514m);
            for (int i4 = 0; i4 < iM24677e; i4++) {
                int iM24675c = this.f32502g.m24675c(i4);
                CustomVariable customVariableM24678f = this.f32502g.m24678f(i4);
                dArr[i4] = ((double) iM24675c) * 0.01d;
                customVariableM24678f.m24512k(this.f32503h);
                int i5 = 0;
                while (true) {
                    float[] fArr = this.f32503h;
                    if (i5 < fArr.length) {
                        dArr2[i4][i5] = fArr[i5];
                        i5++;
                    }
                }
            }
            this.f32492a = CurveFit.m24645a(i3, dArr, dArr2);
        }

        /* JADX INFO: renamed from: i */
        public void m24703i(int i3, CustomVariable customVariable) {
            this.f32502g.m24673a(i3, customVariable);
        }

        /* JADX INFO: renamed from: j */
        public void m24704j(MotionWidget motionWidget, float f3) {
            this.f32492a.mo24630e(f3, this.f32503h);
            this.f32502g.m24678f(0).m24518q(motionWidget, this.f32503h);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class Sort {
        /* JADX INFO: renamed from: a */
        static void m24705a(int[] iArr, float[] fArr, int i3, int i4) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i4;
            iArr2[1] = i3;
            int i5 = 2;
            while (i5 > 0) {
                int i6 = iArr2[i5 - 1];
                int i7 = i5 - 2;
                int i8 = iArr2[i7];
                if (i6 < i8) {
                    int iM24706b = m24706b(iArr, fArr, i6, i8);
                    iArr2[i7] = iM24706b - 1;
                    iArr2[i5 - 1] = i6;
                    int i9 = i5 + 1;
                    iArr2[i5] = i8;
                    i5 += 2;
                    iArr2[i9] = iM24706b + 1;
                } else {
                    i5 = i7;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private static int m24706b(int[] iArr, float[] fArr, int i3, int i4) {
            int i5 = iArr[i4];
            int i6 = i3;
            while (i3 < i4) {
                if (iArr[i3] <= i5) {
                    m24707c(iArr, fArr, i6, i3);
                    i6++;
                }
                i3++;
            }
            m24707c(iArr, fArr, i6, i4);
            return i6;
        }

        /* JADX INFO: renamed from: c */
        private static void m24707c(int[] iArr, float[] fArr, int i3, int i4) {
            int i5 = iArr[i3];
            iArr[i3] = iArr[i4];
            iArr[i4] = i5;
            float f3 = fArr[i3];
            fArr[i3] = fArr[i4];
            fArr[i4] = f3;
        }
    }

    /* JADX INFO: renamed from: c */
    public static SplineSet m24695c(String str, KeyFrameArray.CustomVar customVar) {
        return new CustomSpline(str, customVar);
    }

    /* JADX INFO: renamed from: d */
    public static SplineSet m24696d(String str, long j3) {
        return new CoreSpline(str, j3);
    }

    /* JADX INFO: renamed from: a */
    public float m24697a(float f3) {
        return (float) this.f32492a.mo24628c(f3, 0);
    }

    /* JADX INFO: renamed from: b */
    public float m24698b(float f3) {
        return (float) this.f32492a.mo24631f(f3, 0);
    }

    /* JADX INFO: renamed from: e */
    public void mo24699e(int i3, float f3) {
        int[] iArr = this.f32493b;
        if (iArr.length < this.f32495d + 1) {
            this.f32493b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f32494c;
            this.f32494c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f32493b;
        int i4 = this.f32495d;
        iArr2[i4] = i3;
        this.f32494c[i4] = f3;
        this.f32495d = i4 + 1;
    }

    /* JADX INFO: renamed from: f */
    public void mo24700f(TypedValues typedValues, float f3) {
        typedValues.mo24531b(AbstractC1900a.m24745a(this.f32496e), m24697a(f3));
    }

    /* JADX INFO: renamed from: g */
    public void m24701g(String str) {
        this.f32496e = str;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX INFO: renamed from: h */
    public void mo24702h(int i3) {
        int i4 = this.f32495d;
        if (i4 == 0) {
            return;
        }
        Sort.m24705a(this.f32493b, this.f32494c, 0, i4 - 1);
        int i5 = 1;
        for (int i6 = 1; i6 < this.f32495d; i6++) {
            int[] iArr = this.f32493b;
            if (iArr[i6 - 1] != iArr[i6]) {
                i5++;
            }
        }
        double[] dArr = new double[i5];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i5, 1);
        int i7 = 0;
        for (int i8 = 0; i8 < this.f32495d; i8++) {
            if (i8 > 0) {
                int[] iArr2 = this.f32493b;
                if (iArr2[i8] != iArr2[i8 - 1]) {
                    dArr[i7] = ((double) this.f32493b[i8]) * 0.01d;
                    dArr2[i7][0] = this.f32494c[i8];
                    i7++;
                }
            } else {
                dArr[i7] = ((double) this.f32493b[i8]) * 0.01d;
                dArr2[i7][0] = this.f32494c[i8];
                i7++;
            }
        }
        this.f32492a = CurveFit.m24645a(i3, dArr, dArr2);
    }

    public String toString() {
        String str = this.f32496e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i3 = 0; i3 < this.f32495d; i3++) {
            str = str + C14170v8.i.f104246d + this.f32493b[i3] + " , " + decimalFormat.format(this.f32494c[i3]) + "] ";
        }
        return str;
    }
}
