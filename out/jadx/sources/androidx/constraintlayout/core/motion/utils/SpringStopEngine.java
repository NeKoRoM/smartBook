package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes5.dex */
public class SpringStopEngine implements StopEngine {

    /* JADX INFO: renamed from: c */
    private double f32506c;

    /* JADX INFO: renamed from: d */
    private double f32507d;

    /* JADX INFO: renamed from: e */
    private double f32508e;

    /* JADX INFO: renamed from: f */
    private float f32509f;

    /* JADX INFO: renamed from: g */
    private float f32510g;

    /* JADX INFO: renamed from: h */
    private float f32511h;

    /* JADX INFO: renamed from: i */
    private float f32512i;

    /* JADX INFO: renamed from: j */
    private float f32513j;

    /* JADX INFO: renamed from: a */
    double f32504a = 0.5d;

    /* JADX INFO: renamed from: b */
    private boolean f32505b = false;

    /* JADX INFO: renamed from: k */
    private int f32514k = 0;

    /* JADX INFO: renamed from: c */
    private void m24708c(double d3) {
        if (d3 <= 0.0d) {
            return;
        }
        double d4 = this.f32506c;
        double d5 = this.f32504a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d4 / ((double) this.f32512i)) * d3) * 4.0d)) + 1.0d);
        double d6 = d3 / ((double) iSqrt);
        int i3 = 0;
        while (i3 < iSqrt) {
            float f3 = this.f32510g;
            double d7 = this.f32507d;
            float f4 = this.f32511h;
            double d8 = d4;
            double d9 = ((-d4) * (((double) f3) - d7)) - (((double) f4) * d5);
            float f5 = this.f32512i;
            double d10 = d5;
            double d11 = ((double) f4) + (((d9 / ((double) f5)) * d6) / 2.0d);
            double d12 = ((((-((((double) f3) + ((d6 * d11) / 2.0d)) - d7)) * d8) - (d11 * d10)) / ((double) f5)) * d6;
            double d13 = ((double) f4) + (d12 / 2.0d);
            float f6 = f4 + ((float) d12);
            this.f32511h = f6;
            float f7 = f3 + ((float) (d13 * d6));
            this.f32510g = f7;
            int i4 = this.f32514k;
            if (i4 > 0) {
                if (f7 < 0.0f && (i4 & 1) == 1) {
                    this.f32510g = -f7;
                    this.f32511h = -f6;
                }
                float f8 = this.f32510g;
                if (f8 > 1.0f && (i4 & 2) == 2) {
                    this.f32510g = 2.0f - f8;
                    this.f32511h = -this.f32511h;
                }
            }
            i3++;
            d4 = d8;
            d5 = d10;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    /* JADX INFO: renamed from: a */
    public float mo24709a() {
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    /* JADX INFO: renamed from: b */
    public boolean mo24710b() {
        double d3 = ((double) this.f32510g) - this.f32507d;
        double d4 = this.f32506c;
        double d5 = this.f32511h;
        return Math.sqrt((((d5 * d5) * ((double) this.f32512i)) + ((d4 * d3) * d3)) / d4) <= ((double) this.f32513j);
    }

    /* JADX INFO: renamed from: d */
    public void m24711d(float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i3) {
        this.f32507d = f4;
        this.f32504a = f8;
        this.f32505b = false;
        this.f32510g = f3;
        this.f32508e = f5;
        this.f32506c = f7;
        this.f32512i = f6;
        this.f32513j = f9;
        this.f32514k = i3;
        this.f32509f = 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getInterpolation(float f3) {
        m24708c(f3 - this.f32509f);
        this.f32509f = f3;
        if (mo24710b()) {
            this.f32510g = (float) this.f32507d;
        }
        return this.f32510g;
    }
}
