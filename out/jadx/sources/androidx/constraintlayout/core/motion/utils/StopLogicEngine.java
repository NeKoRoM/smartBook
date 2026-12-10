package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes11.dex */
public class StopLogicEngine implements StopEngine {

    /* JADX INFO: renamed from: a */
    private float f32516a;

    /* JADX INFO: renamed from: b */
    private float f32517b;

    /* JADX INFO: renamed from: c */
    private float f32518c;

    /* JADX INFO: renamed from: d */
    private float f32519d;

    /* JADX INFO: renamed from: e */
    private float f32520e;

    /* JADX INFO: renamed from: f */
    private float f32521f;

    /* JADX INFO: renamed from: g */
    private float f32522g;

    /* JADX INFO: renamed from: h */
    private float f32523h;

    /* JADX INFO: renamed from: i */
    private float f32524i;

    /* JADX INFO: renamed from: j */
    private int f32525j;

    /* JADX INFO: renamed from: k */
    private String f32526k;

    /* JADX INFO: renamed from: m */
    private float f32528m;

    /* JADX INFO: renamed from: n */
    private float f32529n;

    /* JADX INFO: renamed from: o */
    private float f32530o;

    /* JADX INFO: renamed from: l */
    private boolean f32527l = false;

    /* JADX INFO: renamed from: p */
    private boolean f32531p = false;

    /* JADX INFO: loaded from: classes3.dex */
    public static class Decelerate implements StopEngine {

        /* JADX INFO: renamed from: a */
        private float f32532a;

        /* JADX INFO: renamed from: b */
        private float f32533b;

        /* JADX INFO: renamed from: c */
        private float f32534c;

        /* JADX INFO: renamed from: d */
        private float f32535d;

        /* JADX INFO: renamed from: e */
        private float f32536e;

        /* JADX INFO: renamed from: f */
        private float f32537f;

        /* JADX INFO: renamed from: g */
        private boolean f32538g = false;

        @Override // androidx.constraintlayout.core.motion.utils.StopEngine
        /* JADX INFO: renamed from: a */
        public float mo24709a() {
            return this.f32535d;
        }

        @Override // androidx.constraintlayout.core.motion.utils.StopEngine
        /* JADX INFO: renamed from: b */
        public boolean mo24710b() {
            return this.f32538g;
        }

        /* JADX INFO: renamed from: c */
        public void m24717c(float f3, float f4, float f5) {
            this.f32538g = false;
            this.f32532a = f4;
            this.f32533b = f5;
            this.f32537f = f3;
            float f6 = (f4 - f3) / (f5 / 2.0f);
            this.f32536e = f6;
            this.f32534c = (-f5) / f6;
        }

        /* JADX INFO: renamed from: d */
        public float m24718d(float f3) {
            if (f3 > this.f32536e) {
                return 0.0f;
            }
            float f4 = this.f32533b + (this.f32534c * f3);
            this.f32535d = f4;
            return f4;
        }

        @Override // androidx.constraintlayout.core.motion.utils.StopEngine
        public float getInterpolation(float f3) {
            if (f3 > this.f32536e) {
                this.f32538g = true;
                return this.f32532a;
            }
            m24718d(f3);
            return this.f32537f + ((this.f32533b + ((this.f32534c * f3) / 2.0f)) * f3);
        }
    }

    /* JADX INFO: renamed from: c */
    private float m24713c(float f3) {
        this.f32531p = false;
        float f4 = this.f32519d;
        if (f3 <= f4) {
            float f5 = this.f32516a;
            return (f5 * f3) + ((((this.f32517b - f5) * f3) * f3) / (f4 * 2.0f));
        }
        int i3 = this.f32525j;
        if (i3 == 1) {
            return this.f32522g;
        }
        float f6 = f3 - f4;
        float f7 = this.f32520e;
        if (f6 < f7) {
            float f8 = this.f32522g;
            float f9 = this.f32517b;
            return f8 + (f9 * f6) + ((((this.f32518c - f9) * f6) * f6) / (f7 * 2.0f));
        }
        if (i3 == 2) {
            return this.f32523h;
        }
        float f10 = f6 - f7;
        float f11 = this.f32521f;
        if (f10 > f11) {
            this.f32531p = true;
            return this.f32524i;
        }
        float f12 = this.f32523h;
        float f13 = this.f32518c;
        return (f12 + (f13 * f10)) - (((f13 * f10) * f10) / (f11 * 2.0f));
    }

    /* JADX INFO: renamed from: f */
    private void m24714f(float f3, float f4, float f5, float f6, float f7) {
        this.f32531p = false;
        this.f32524i = f4;
        if (f3 == 0.0f) {
            f3 = 1.0E-4f;
        }
        float f8 = f3 / f5;
        float f9 = (f8 * f3) / 2.0f;
        if (f3 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f4 - ((((-f3) / f5) * f3) / 2.0f)) * f5);
            if (fSqrt < f6) {
                this.f32526k = "backward accelerate, decelerate";
                this.f32525j = 2;
                this.f32516a = f3;
                this.f32517b = fSqrt;
                this.f32518c = 0.0f;
                float f10 = (fSqrt - f3) / f5;
                this.f32519d = f10;
                this.f32520e = fSqrt / f5;
                this.f32522g = ((f3 + fSqrt) * f10) / 2.0f;
                this.f32523h = f4;
                this.f32524i = f4;
                return;
            }
            this.f32526k = "backward accelerate cruse decelerate";
            this.f32525j = 3;
            this.f32516a = f3;
            this.f32517b = f6;
            this.f32518c = f6;
            float f11 = (f6 - f3) / f5;
            this.f32519d = f11;
            float f12 = f6 / f5;
            this.f32521f = f12;
            float f13 = ((f3 + f6) * f11) / 2.0f;
            float f14 = (f12 * f6) / 2.0f;
            this.f32520e = ((f4 - f13) - f14) / f6;
            this.f32522g = f13;
            this.f32523h = f4 - f14;
            this.f32524i = f4;
            return;
        }
        if (f9 >= f4) {
            this.f32526k = "hard stop";
            this.f32525j = 1;
            this.f32516a = f3;
            this.f32517b = 0.0f;
            this.f32522g = f4;
            this.f32519d = (2.0f * f4) / f3;
            return;
        }
        float f15 = f4 - f9;
        float f16 = f15 / f3;
        if (f16 + f8 < f7) {
            this.f32526k = "cruse decelerate";
            this.f32525j = 2;
            this.f32516a = f3;
            this.f32517b = f3;
            this.f32518c = 0.0f;
            this.f32522g = f15;
            this.f32523h = f4;
            this.f32519d = f16;
            this.f32520e = f8;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f5 * f4) + ((f3 * f3) / 2.0f));
        float f17 = (fSqrt2 - f3) / f5;
        this.f32519d = f17;
        float f18 = fSqrt2 / f5;
        this.f32520e = f18;
        if (fSqrt2 < f6) {
            this.f32526k = "accelerate decelerate";
            this.f32525j = 2;
            this.f32516a = f3;
            this.f32517b = fSqrt2;
            this.f32518c = 0.0f;
            this.f32519d = f17;
            this.f32520e = f18;
            this.f32522g = ((f3 + fSqrt2) * f17) / 2.0f;
            this.f32523h = f4;
            return;
        }
        this.f32526k = "accelerate cruse decelerate";
        this.f32525j = 3;
        this.f32516a = f3;
        this.f32517b = f6;
        this.f32518c = f6;
        float f19 = (f6 - f3) / f5;
        this.f32519d = f19;
        float f20 = f6 / f5;
        this.f32521f = f20;
        float f21 = ((f3 + f6) * f19) / 2.0f;
        float f22 = (f20 * f6) / 2.0f;
        this.f32520e = ((f4 - f21) - f22) / f6;
        this.f32522g = f21;
        this.f32523h = f4 - f22;
        this.f32524i = f4;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    /* JADX INFO: renamed from: a */
    public float mo24709a() {
        return this.f32527l ? -m24716e(this.f32530o) : m24716e(this.f32530o);
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    /* JADX INFO: renamed from: b */
    public boolean mo24710b() {
        return mo24709a() < 1.0E-5f && Math.abs(this.f32524i - this.f32529n) < 1.0E-5f;
    }

    /* JADX INFO: renamed from: d */
    public void m24715d(float f3, float f4, float f5, float f6, float f7, float f8) {
        this.f32531p = false;
        this.f32528m = f3;
        boolean z2 = f3 > f4;
        this.f32527l = z2;
        if (z2) {
            m24714f(-f5, f3 - f4, f7, f8, f6);
        } else {
            m24714f(f5, f4 - f3, f7, f8, f6);
        }
    }

    /* JADX INFO: renamed from: e */
    public float m24716e(float f3) {
        float f4 = this.f32519d;
        if (f3 <= f4) {
            float f5 = this.f32516a;
            return f5 + (((this.f32517b - f5) * f3) / f4);
        }
        int i3 = this.f32525j;
        if (i3 == 1) {
            return 0.0f;
        }
        float f6 = f3 - f4;
        float f7 = this.f32520e;
        if (f6 < f7) {
            float f8 = this.f32517b;
            return f8 + (((this.f32518c - f8) * f6) / f7);
        }
        if (i3 == 2) {
            return 0.0f;
        }
        float f9 = f6 - f7;
        float f10 = this.f32521f;
        if (f9 >= f10) {
            return 0.0f;
        }
        float f11 = this.f32518c;
        return f11 - ((f9 * f11) / f10);
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getInterpolation(float f3) {
        float fM24713c = m24713c(f3);
        this.f32529n = fM24713c;
        this.f32530o = f3;
        return this.f32527l ? this.f32528m - fM24713c : this.f32528m + fM24713c;
    }
}
