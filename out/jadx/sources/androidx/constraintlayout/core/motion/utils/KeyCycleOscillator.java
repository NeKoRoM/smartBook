package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.MotionWidget;
import com.json.C14170v8;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class KeyCycleOscillator {

    /* JADX INFO: renamed from: a */
    private CurveFit f32430a;

    /* JADX INFO: renamed from: b */
    private CycleOscillator f32431b;

    /* JADX INFO: renamed from: c */
    private String f32432c;

    /* JADX INFO: renamed from: d */
    private int f32433d = 0;

    /* JADX INFO: renamed from: e */
    private String f32434e = null;

    /* JADX INFO: renamed from: f */
    public int f32435f = 0;

    /* JADX INFO: renamed from: g */
    ArrayList f32436g = new ArrayList();

    /* JADX INFO: loaded from: classes5.dex */
    private static class CoreSpline extends KeyCycleOscillator {

        /* JADX INFO: renamed from: h */
        String f32438h;

        /* JADX INFO: renamed from: i */
        int f32439i;

        CoreSpline(String str) {
            this.f32438h = str;
            this.f32439i = AbstractC1901b.m24746a(str);
        }

        @Override // androidx.constraintlayout.core.motion.utils.KeyCycleOscillator
        /* JADX INFO: renamed from: g */
        public void mo24660g(MotionWidget motionWidget, float f3) {
            motionWidget.mo24531b(this.f32439i, m24655a(f3));
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static class CycleOscillator {

        /* JADX INFO: renamed from: a */
        private final int f32440a;

        /* JADX INFO: renamed from: b */
        Oscillator f32441b;

        /* JADX INFO: renamed from: c */
        private final int f32442c;

        /* JADX INFO: renamed from: d */
        private final int f32443d;

        /* JADX INFO: renamed from: e */
        private final int f32444e;

        /* JADX INFO: renamed from: f */
        float[] f32445f;

        /* JADX INFO: renamed from: g */
        double[] f32446g;

        /* JADX INFO: renamed from: h */
        float[] f32447h;

        /* JADX INFO: renamed from: i */
        float[] f32448i;

        /* JADX INFO: renamed from: j */
        float[] f32449j;

        /* JADX INFO: renamed from: k */
        float[] f32450k;

        /* JADX INFO: renamed from: l */
        int f32451l;

        /* JADX INFO: renamed from: m */
        CurveFit f32452m;

        /* JADX INFO: renamed from: n */
        double[] f32453n;

        /* JADX INFO: renamed from: o */
        double[] f32454o;

        /* JADX INFO: renamed from: p */
        float f32455p;

        CycleOscillator(int i3, String str, int i4, int i5) {
            Oscillator oscillator = new Oscillator();
            this.f32441b = oscillator;
            this.f32442c = 0;
            this.f32443d = 1;
            this.f32444e = 2;
            this.f32451l = i3;
            this.f32440a = i4;
            oscillator.m24692g(i3, str);
            this.f32445f = new float[i5];
            this.f32446g = new double[i5];
            this.f32447h = new float[i5];
            this.f32448i = new float[i5];
            this.f32449j = new float[i5];
            this.f32450k = new float[i5];
        }

        /* JADX INFO: renamed from: a */
        public double m24665a(float f3) {
            CurveFit curveFit = this.f32452m;
            if (curveFit != null) {
                double d3 = f3;
                curveFit.mo24632g(d3, this.f32454o);
                this.f32452m.mo24629d(d3, this.f32453n);
            } else {
                double[] dArr = this.f32454o;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d4 = f3;
            double dM24690e = this.f32441b.m24690e(d4, this.f32453n[1]);
            double dM24689d = this.f32441b.m24689d(d4, this.f32453n[1], this.f32454o[1]);
            double[] dArr2 = this.f32454o;
            return dArr2[0] + (dM24690e * dArr2[2]) + (dM24689d * this.f32453n[2]);
        }

        /* JADX INFO: renamed from: b */
        public double m24666b(float f3) {
            CurveFit curveFit = this.f32452m;
            if (curveFit != null) {
                curveFit.mo24629d(f3, this.f32453n);
            } else {
                double[] dArr = this.f32453n;
                dArr[0] = this.f32448i[0];
                dArr[1] = this.f32449j[0];
                dArr[2] = this.f32445f[0];
            }
            double[] dArr2 = this.f32453n;
            return dArr2[0] + (this.f32441b.m24690e(f3, dArr2[1]) * this.f32453n[2]);
        }

        /* JADX INFO: renamed from: c */
        public void m24667c(int i3, int i4, float f3, float f4, float f5, float f6) {
            this.f32446g[i3] = ((double) i4) / 100.0d;
            this.f32447h[i3] = f3;
            this.f32448i[i3] = f4;
            this.f32449j[i3] = f5;
            this.f32445f[i3] = f6;
        }

        /* JADX INFO: renamed from: d */
        public void m24668d(float f3) {
            this.f32455p = f3;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f32446g.length, 3);
            float[] fArr = this.f32445f;
            this.f32453n = new double[fArr.length + 2];
            this.f32454o = new double[fArr.length + 2];
            if (this.f32446g[0] > 0.0d) {
                this.f32441b.m24686a(0.0d, this.f32447h[0]);
            }
            double[] dArr2 = this.f32446g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f32441b.m24686a(1.0d, this.f32447h[length]);
            }
            for (int i3 = 0; i3 < dArr.length; i3++) {
                double[] dArr3 = dArr[i3];
                dArr3[0] = this.f32448i[i3];
                dArr3[1] = this.f32449j[i3];
                dArr3[2] = this.f32445f[i3];
                this.f32441b.m24686a(this.f32446g[i3], this.f32447h[i3]);
            }
            this.f32441b.m24691f();
            double[] dArr4 = this.f32446g;
            if (dArr4.length > 1) {
                this.f32452m = CurveFit.m24645a(0, dArr4, dArr);
            } else {
                this.f32452m = null;
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class PathRotateSet extends KeyCycleOscillator {

        /* JADX INFO: renamed from: h */
        String f32456h;

        /* JADX INFO: renamed from: i */
        int f32457i;

        public PathRotateSet(String str) {
            this.f32456h = str;
            this.f32457i = AbstractC1901b.m24746a(str);
        }

        @Override // androidx.constraintlayout.core.motion.utils.KeyCycleOscillator
        /* JADX INFO: renamed from: g */
        public void mo24660g(MotionWidget motionWidget, float f3) {
            motionWidget.mo24531b(this.f32457i, m24655a(f3));
        }

        /* JADX INFO: renamed from: k */
        public void m24669k(MotionWidget motionWidget, float f3, double d3, double d4) {
            motionWidget.m24587L(m24655a(f3) + ((float) Math.toDegrees(Math.atan2(d4, d3))));
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class WavePoint {

        /* JADX INFO: renamed from: a */
        int f32458a;

        /* JADX INFO: renamed from: b */
        float f32459b;

        /* JADX INFO: renamed from: c */
        float f32460c;

        /* JADX INFO: renamed from: d */
        float f32461d;

        /* JADX INFO: renamed from: e */
        float f32462e;

        WavePoint(int i3, float f3, float f4, float f5, float f6) {
            this.f32458a = i3;
            this.f32459b = f6;
            this.f32460c = f4;
            this.f32461d = f3;
            this.f32462e = f5;
        }
    }

    /* JADX INFO: renamed from: c */
    public static KeyCycleOscillator m24654c(String str) {
        return str.equals("pathRotate") ? new PathRotateSet(str) : new CoreSpline(str);
    }

    /* JADX INFO: renamed from: a */
    public float m24655a(float f3) {
        return (float) this.f32431b.m24666b(f3);
    }

    /* JADX INFO: renamed from: b */
    public float m24656b(float f3) {
        return (float) this.f32431b.m24665a(f3);
    }

    /* JADX INFO: renamed from: d */
    protected void mo24657d(Object obj) {
    }

    /* JADX INFO: renamed from: e */
    public void m24658e(int i3, int i4, String str, int i5, float f3, float f4, float f5, float f6) {
        this.f32436g.add(new WavePoint(i3, f3, f4, f5, f6));
        if (i5 != -1) {
            this.f32435f = i5;
        }
        this.f32433d = i4;
        this.f32434e = str;
    }

    /* JADX INFO: renamed from: f */
    public void m24659f(int i3, int i4, String str, int i5, float f3, float f4, float f5, float f6, Object obj) {
        this.f32436g.add(new WavePoint(i3, f3, f4, f5, f6));
        if (i5 != -1) {
            this.f32435f = i5;
        }
        this.f32433d = i4;
        mo24657d(obj);
        this.f32434e = str;
    }

    /* JADX INFO: renamed from: g */
    public void mo24660g(MotionWidget motionWidget, float f3) {
    }

    /* JADX INFO: renamed from: h */
    public void m24661h(String str) {
        this.f32432c = str;
    }

    /* JADX INFO: renamed from: i */
    public void m24662i(float f3) {
        int size = this.f32436g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f32436g, new Comparator<WavePoint>() { // from class: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(WavePoint wavePoint, WavePoint wavePoint2) {
                return Integer.compare(wavePoint.f32458a, wavePoint2.f32458a);
            }
        });
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f32431b = new CycleOscillator(this.f32433d, this.f32434e, this.f32435f, size);
        int i3 = 0;
        for (WavePoint wavePoint : this.f32436g) {
            float f4 = wavePoint.f32461d;
            dArr[i3] = ((double) f4) * 0.01d;
            double[] dArr3 = dArr2[i3];
            float f5 = wavePoint.f32459b;
            dArr3[0] = f5;
            float f6 = wavePoint.f32460c;
            dArr3[1] = f6;
            float f7 = wavePoint.f32462e;
            dArr3[2] = f7;
            this.f32431b.m24667c(i3, wavePoint.f32458a, f4, f6, f7, f5);
            i3++;
            dArr2 = dArr2;
        }
        this.f32431b.m24668d(f3);
        this.f32430a = CurveFit.m24645a(0, dArr, dArr2);
    }

    /* JADX INFO: renamed from: j */
    public boolean m24663j() {
        return this.f32435f == 1;
    }

    public String toString() {
        String str = this.f32432c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (WavePoint wavePoint : this.f32436g) {
            str = str + C14170v8.i.f104246d + wavePoint.f32458a + " , " + decimalFormat.format(wavePoint.f32459b) + "] ";
        }
        return str;
    }
}
