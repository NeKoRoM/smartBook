package androidx.dynamicanimation.animation;

/* JADX INFO: loaded from: classes5.dex */
public final class FlingAnimation extends DynamicAnimation<FlingAnimation> {

    /* JADX INFO: renamed from: A */
    private final DragForce f37297A;

    static final class DragForce implements Force {

        /* JADX INFO: renamed from: a */
        private float f37298a;

        /* JADX INFO: renamed from: b */
        private float f37299b;

        /* JADX INFO: renamed from: c */
        private final DynamicAnimation.MassState f37300c;

        /* JADX INFO: renamed from: a */
        public boolean m30377a(float f3, float f4) {
            return Math.abs(f4) < this.f37299b;
        }

        /* JADX INFO: renamed from: b */
        DynamicAnimation.MassState m30378b(float f3, float f4, long j3) {
            float f5 = j3;
            this.f37300c.f37296b = (float) (((double) f4) * Math.exp((f5 / 1000.0f) * this.f37298a));
            DynamicAnimation.MassState massState = this.f37300c;
            float f6 = this.f37298a;
            massState.f37295a = (float) (((double) (f3 - (f4 / f6))) + (((double) (f4 / f6)) * Math.exp((f6 * f5) / 1000.0f)));
            DynamicAnimation.MassState massState2 = this.f37300c;
            if (m30377a(massState2.f37295a, massState2.f37296b)) {
                this.f37300c.f37296b = 0.0f;
            }
            return this.f37300c;
        }
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    /* JADX INFO: renamed from: k */
    boolean mo30343k(long j3) {
        DynamicAnimation.MassState massStateM30378b = this.f37297A.m30378b(this.f37283b, this.f37282a, j3);
        float f3 = massStateM30378b.f37295a;
        this.f37283b = f3;
        float f4 = massStateM30378b.f37296b;
        this.f37282a = f4;
        float f5 = this.f37289h;
        if (f3 < f5) {
            this.f37283b = f5;
            return true;
        }
        float f6 = this.f37288g;
        if (f3 <= f6) {
            return m30376l(f3, f4);
        }
        this.f37283b = f6;
        return true;
    }

    /* JADX INFO: renamed from: l */
    boolean m30376l(float f3, float f4) {
        return f3 >= this.f37288g || f3 <= this.f37289h || this.f37297A.m30377a(f3, f4);
    }
}
