package androidx.dynamicanimation.animation;

/* JADX INFO: loaded from: classes13.dex */
public final class SpringForce implements Force {

    /* JADX INFO: renamed from: d */
    private double f37310d;

    /* JADX INFO: renamed from: e */
    private double f37311e;

    /* JADX INFO: renamed from: f */
    private double f37312f;

    /* JADX INFO: renamed from: g */
    private double f37313g;

    /* JADX INFO: renamed from: h */
    private double f37314h;

    /* JADX INFO: renamed from: i */
    private double f37315i;

    /* JADX INFO: renamed from: a */
    double f37307a = Math.sqrt(1500.0d);

    /* JADX INFO: renamed from: b */
    double f37308b = 0.5d;

    /* JADX INFO: renamed from: c */
    private boolean f37309c = false;

    /* JADX INFO: renamed from: j */
    private final DynamicAnimation.MassState f37316j = new DynamicAnimation.MassState();

    public SpringForce(float f3) {
        this.f37315i = Double.MAX_VALUE;
        this.f37315i = f3;
    }

    /* JADX INFO: renamed from: b */
    private void m30386b() {
        if (this.f37309c) {
            return;
        }
        if (this.f37315i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d3 = this.f37308b;
        if (d3 > 1.0d) {
            double d4 = this.f37307a;
            this.f37312f = ((-d3) * d4) + (d4 * Math.sqrt((d3 * d3) - 1.0d));
            double d5 = this.f37308b;
            double d6 = this.f37307a;
            this.f37313g = ((-d5) * d6) - (d6 * Math.sqrt((d5 * d5) - 1.0d));
        } else if (d3 >= 0.0d && d3 < 1.0d) {
            this.f37314h = this.f37307a * Math.sqrt(1.0d - (d3 * d3));
        }
        this.f37309c = true;
    }

    /* JADX INFO: renamed from: a */
    public float m30387a() {
        return (float) this.f37315i;
    }

    /* JADX INFO: renamed from: c */
    public boolean m30388c(float f3, float f4) {
        return ((double) Math.abs(f4)) < this.f37311e && ((double) Math.abs(f3 - m30387a())) < this.f37310d;
    }

    /* JADX INFO: renamed from: d */
    public SpringForce m30389d(float f3) {
        this.f37315i = f3;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public SpringForce m30390e(float f3) {
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f37307a = Math.sqrt(f3);
        this.f37309c = false;
        return this;
    }

    /* JADX INFO: renamed from: f */
    void m30391f(double d3) {
        double dAbs = Math.abs(d3);
        this.f37310d = dAbs;
        this.f37311e = dAbs * 62.5d;
    }

    /* JADX INFO: renamed from: g */
    DynamicAnimation.MassState m30392g(double d3, double d4, long j3) {
        double dCos;
        double dPow;
        m30386b();
        double d5 = j3 / 1000.0d;
        double d6 = d3 - this.f37315i;
        double d7 = this.f37308b;
        if (d7 > 1.0d) {
            double d8 = this.f37313g;
            double d9 = this.f37312f;
            double d10 = d6 - (((d8 * d6) - d4) / (d8 - d9));
            double d11 = ((d6 * d8) - d4) / (d8 - d9);
            dPow = (Math.pow(2.718281828459045d, d8 * d5) * d10) + (Math.pow(2.718281828459045d, this.f37312f * d5) * d11);
            double d12 = this.f37313g;
            double dPow2 = d10 * d12 * Math.pow(2.718281828459045d, d12 * d5);
            double d13 = this.f37312f;
            dCos = dPow2 + (d11 * d13 * Math.pow(2.718281828459045d, d13 * d5));
        } else if (d7 == 1.0d) {
            double d14 = this.f37307a;
            double d15 = d4 + (d14 * d6);
            double d16 = d6 + (d15 * d5);
            dPow = Math.pow(2.718281828459045d, (-d14) * d5) * d16;
            double dPow3 = d16 * Math.pow(2.718281828459045d, (-this.f37307a) * d5);
            double d17 = this.f37307a;
            dCos = (d15 * Math.pow(2.718281828459045d, (-d17) * d5)) + (dPow3 * (-d17));
        } else {
            double d18 = 1.0d / this.f37314h;
            double d19 = this.f37307a;
            double d20 = d18 * ((d7 * d19 * d6) + d4);
            double dPow4 = Math.pow(2.718281828459045d, (-d7) * d19 * d5) * ((Math.cos(this.f37314h * d5) * d6) + (Math.sin(this.f37314h * d5) * d20));
            double d21 = this.f37307a;
            double d22 = this.f37308b;
            double d23 = (-d21) * dPow4 * d22;
            double dPow5 = Math.pow(2.718281828459045d, (-d22) * d21 * d5);
            double d24 = this.f37314h;
            double dSin = (-d24) * d6 * Math.sin(d24 * d5);
            double d25 = this.f37314h;
            dCos = d23 + (dPow5 * (dSin + (d20 * d25 * Math.cos(d25 * d5))));
            dPow = dPow4;
        }
        DynamicAnimation.MassState massState = this.f37316j;
        massState.f37295a = (float) (dPow + this.f37315i);
        massState.f37296b = (float) dCos;
        return massState;
    }
}
