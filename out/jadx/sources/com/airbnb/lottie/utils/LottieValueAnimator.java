package com.airbnb.lottie.utils;

import android.view.Choreographer;
import com.airbnb.lottie.C3826L;
import com.airbnb.lottie.LottieComposition;

/* JADX INFO: loaded from: classes6.dex */
public class LottieValueAnimator extends BaseLottieAnimator implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: l */
    private LottieComposition f51812l;

    /* JADX INFO: renamed from: d */
    private float f51805d = 1.0f;

    /* JADX INFO: renamed from: f */
    private boolean f51806f = false;

    /* JADX INFO: renamed from: g */
    private long f51807g = 0;

    /* JADX INFO: renamed from: h */
    private float f51808h = 0.0f;

    /* JADX INFO: renamed from: i */
    private int f51809i = 0;

    /* JADX INFO: renamed from: j */
    private float f51810j = -2.1474836E9f;

    /* JADX INFO: renamed from: k */
    private float f51811k = 2.1474836E9f;

    /* JADX INFO: renamed from: m */
    protected boolean f51813m = false;

    /* JADX INFO: renamed from: E */
    private void m44311E() {
        if (this.f51812l == null) {
            return;
        }
        float f3 = this.f51808h;
        if (f3 < this.f51810j || f3 > this.f51811k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f51810j), Float.valueOf(this.f51811k), Float.valueOf(this.f51808h)));
        }
    }

    /* JADX INFO: renamed from: m */
    private float m44312m() {
        LottieComposition lottieComposition = this.f51812l;
        if (lottieComposition == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / lottieComposition.m43609i()) / Math.abs(this.f51805d);
    }

    /* JADX INFO: renamed from: q */
    private boolean m44313q() {
        return m44324p() < 0.0f;
    }

    /* JADX INFO: renamed from: A */
    public void m44314A(float f3) {
        m44315B(this.f51810j, f3);
    }

    /* JADX INFO: renamed from: B */
    public void m44315B(float f3, float f4) {
        if (f3 > f4) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f3), Float.valueOf(f4)));
        }
        LottieComposition lottieComposition = this.f51812l;
        float fM43616p = lottieComposition == null ? -3.4028235E38f : lottieComposition.m43616p();
        LottieComposition lottieComposition2 = this.f51812l;
        float fM43606f = lottieComposition2 == null ? Float.MAX_VALUE : lottieComposition2.m43606f();
        float fM44336b = MiscUtils.m44336b(f3, fM43616p, fM43606f);
        float fM44336b2 = MiscUtils.m44336b(f4, fM43616p, fM43606f);
        if (fM44336b == this.f51810j && fM44336b2 == this.f51811k) {
            return;
        }
        this.f51810j = fM44336b;
        this.f51811k = fM44336b2;
        m44333z((int) MiscUtils.m44336b(this.f51808h, fM44336b, fM44336b2));
    }

    /* JADX INFO: renamed from: C */
    public void m44316C(int i3) {
        m44315B(i3, (int) this.f51811k);
    }

    /* JADX INFO: renamed from: D */
    public void m44317D(float f3) {
        this.f51805d = f3;
    }

    @Override // com.airbnb.lottie.utils.BaseLottieAnimator
    /* JADX INFO: renamed from: a */
    void mo44298a() {
        super.mo44298a();
        m44299b(m44313q());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        mo44298a();
        m44328u();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j3) {
        m44327t();
        if (this.f51812l == null || !isRunning()) {
            return;
        }
        C3826L.m43569a("LottieValueAnimator#doFrame");
        long j4 = this.f51807g;
        float fM44312m = (j4 != 0 ? j3 - j4 : 0L) / m44312m();
        float f3 = this.f51808h;
        if (m44313q()) {
            fM44312m = -fM44312m;
        }
        float f4 = f3 + fM44312m;
        this.f51808h = f4;
        boolean zM44338d = MiscUtils.m44338d(f4, m44323o(), m44322n());
        this.f51808h = MiscUtils.m44336b(this.f51808h, m44323o(), m44322n());
        this.f51807g = j3;
        m44302e();
        if (!zM44338d) {
            if (getRepeatCount() == -1 || this.f51809i < getRepeatCount()) {
                m44300c();
                this.f51809i++;
                if (getRepeatMode() == 2) {
                    this.f51806f = !this.f51806f;
                    m44331x();
                } else {
                    this.f51808h = m44313q() ? m44322n() : m44323o();
                }
                this.f51807g = j3;
            } else {
                this.f51808h = this.f51805d < 0.0f ? m44323o() : m44322n();
                m44328u();
                m44299b(m44313q());
            }
        }
        m44311E();
        C3826L.m43570b("LottieValueAnimator#doFrame");
    }

    /* JADX INFO: renamed from: f */
    public void m44318f() {
        this.f51812l = null;
        this.f51810j = -2.1474836E9f;
        this.f51811k = 2.1474836E9f;
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fM44323o;
        float fM44322n;
        float fM44323o2;
        if (this.f51812l == null) {
            return 0.0f;
        }
        if (m44313q()) {
            fM44323o = m44322n() - this.f51808h;
            fM44322n = m44322n();
            fM44323o2 = m44323o();
        } else {
            fM44323o = this.f51808h - m44323o();
            fM44322n = m44322n();
            fM44323o2 = m44323o();
        }
        return fM44323o / (fM44322n - fM44323o2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m44320i());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        LottieComposition lottieComposition = this.f51812l;
        if (lottieComposition == null) {
            return 0L;
        }
        return (long) lottieComposition.m43604d();
    }

    /* JADX INFO: renamed from: h */
    public void m44319h() {
        m44328u();
        m44299b(m44313q());
    }

    /* JADX INFO: renamed from: i */
    public float m44320i() {
        LottieComposition lottieComposition = this.f51812l;
        if (lottieComposition == null) {
            return 0.0f;
        }
        return (this.f51808h - lottieComposition.m43616p()) / (this.f51812l.m43606f() - this.f51812l.m43616p());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f51813m;
    }

    /* JADX INFO: renamed from: l */
    public float m44321l() {
        return this.f51808h;
    }

    /* JADX INFO: renamed from: n */
    public float m44322n() {
        LottieComposition lottieComposition = this.f51812l;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f3 = this.f51811k;
        return f3 == 2.1474836E9f ? lottieComposition.m43606f() : f3;
    }

    /* JADX INFO: renamed from: o */
    public float m44323o() {
        LottieComposition lottieComposition = this.f51812l;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f3 = this.f51810j;
        return f3 == -2.1474836E9f ? lottieComposition.m43616p() : f3;
    }

    /* JADX INFO: renamed from: p */
    public float m44324p() {
        return this.f51805d;
    }

    /* JADX INFO: renamed from: r */
    public void m44325r() {
        m44328u();
    }

    /* JADX INFO: renamed from: s */
    public void m44326s() {
        this.f51813m = true;
        m44301d(m44313q());
        m44333z((int) (m44313q() ? m44322n() : m44323o()));
        this.f51807g = 0L;
        this.f51809i = 0;
        m44327t();
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i3) {
        super.setRepeatMode(i3);
        if (i3 == 2 || !this.f51806f) {
            return;
        }
        this.f51806f = false;
        m44331x();
    }

    /* JADX INFO: renamed from: t */
    protected void m44327t() {
        if (isRunning()) {
            m44329v(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    /* JADX INFO: renamed from: u */
    protected void m44328u() {
        m44329v(true);
    }

    /* JADX INFO: renamed from: v */
    protected void m44329v(boolean z2) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z2) {
            this.f51813m = false;
        }
    }

    /* JADX INFO: renamed from: w */
    public void m44330w() {
        this.f51813m = true;
        m44327t();
        this.f51807g = 0L;
        if (m44313q() && m44321l() == m44323o()) {
            this.f51808h = m44322n();
        } else {
            if (m44313q() || m44321l() != m44322n()) {
                return;
            }
            this.f51808h = m44323o();
        }
    }

    /* JADX INFO: renamed from: x */
    public void m44331x() {
        m44317D(-m44324p());
    }

    /* JADX INFO: renamed from: y */
    public void m44332y(LottieComposition lottieComposition) {
        boolean z2 = this.f51812l == null;
        this.f51812l = lottieComposition;
        if (z2) {
            m44315B(Math.max(this.f51810j, lottieComposition.m43616p()), Math.min(this.f51811k, lottieComposition.m43606f()));
        } else {
            m44315B((int) lottieComposition.m43616p(), (int) lottieComposition.m43606f());
        }
        float f3 = this.f51808h;
        this.f51808h = 0.0f;
        m44333z((int) f3);
        m44302e();
    }

    /* JADX INFO: renamed from: z */
    public void m44333z(float f3) {
        if (this.f51808h == f3) {
            return;
        }
        this.f51808h = MiscUtils.m44336b(f3, m44323o(), m44322n());
        this.f51807g = 0L;
        m44302e();
    }
}
