package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;

/* JADX INFO: loaded from: classes12.dex */
public final class SpringAnimation extends DynamicAnimation<SpringAnimation> {

    /* JADX INFO: renamed from: A */
    private SpringForce f37304A;

    /* JADX INFO: renamed from: B */
    private float f37305B;

    /* JADX INFO: renamed from: C */
    private boolean f37306C;

    /* JADX INFO: renamed from: o */
    private void m30381o() {
        SpringForce springForce = this.f37304A;
        if (springForce == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dM30387a = springForce.m30387a();
        if (dM30387a > this.f37288g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dM30387a < this.f37289h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    /* JADX INFO: renamed from: i */
    public void mo30342i() {
        m30381o();
        this.f37304A.m30391f(m30338d());
        super.mo30342i();
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    /* JADX INFO: renamed from: k */
    boolean mo30343k(long j3) {
        if (this.f37306C) {
            float f3 = this.f37305B;
            if (f3 != Float.MAX_VALUE) {
                this.f37304A.m30389d(f3);
                this.f37305B = Float.MAX_VALUE;
            }
            this.f37283b = this.f37304A.m30387a();
            this.f37282a = 0.0f;
            this.f37306C = false;
            return true;
        }
        if (this.f37305B != Float.MAX_VALUE) {
            this.f37304A.m30387a();
            long j4 = j3 / 2;
            DynamicAnimation.MassState massStateM30392g = this.f37304A.m30392g(this.f37283b, this.f37282a, j4);
            this.f37304A.m30389d(this.f37305B);
            this.f37305B = Float.MAX_VALUE;
            DynamicAnimation.MassState massStateM30392g2 = this.f37304A.m30392g(massStateM30392g.f37295a, massStateM30392g.f37296b, j4);
            this.f37283b = massStateM30392g2.f37295a;
            this.f37282a = massStateM30392g2.f37296b;
        } else {
            DynamicAnimation.MassState massStateM30392g3 = this.f37304A.m30392g(this.f37283b, this.f37282a, j3);
            this.f37283b = massStateM30392g3.f37295a;
            this.f37282a = massStateM30392g3.f37296b;
        }
        float fMax = Math.max(this.f37283b, this.f37289h);
        this.f37283b = fMax;
        float fMin = Math.min(fMax, this.f37288g);
        this.f37283b = fMin;
        if (!m30384n(fMin, this.f37282a)) {
            return false;
        }
        this.f37283b = this.f37304A.m30387a();
        this.f37282a = 0.0f;
        return true;
    }

    /* JADX INFO: renamed from: l */
    public void m30382l(float f3) {
        if (m30339e()) {
            this.f37305B = f3;
            return;
        }
        if (this.f37304A == null) {
            this.f37304A = new SpringForce(f3);
        }
        this.f37304A.m30389d(f3);
        mo30342i();
    }

    /* JADX INFO: renamed from: m */
    public boolean m30383m() {
        return this.f37304A.f37308b > 0.0d;
    }

    /* JADX INFO: renamed from: n */
    boolean m30384n(float f3, float f4) {
        return this.f37304A.m30388c(f3, f4);
    }

    /* JADX INFO: renamed from: p */
    public void m30385p() {
        if (!m30383m()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f37287f) {
            this.f37306C = true;
        }
    }
}
