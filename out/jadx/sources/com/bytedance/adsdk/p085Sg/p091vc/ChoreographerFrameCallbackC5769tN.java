package com.bytedance.adsdk.p085Sg.p091vc;

import android.view.Choreographer;
import com.bytedance.adsdk.p085Sg.C5772wN;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.vc.tN */
/* JADX INFO: loaded from: classes5.dex */
public class ChoreographerFrameCallbackC5769tN extends YFl implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: nc */
    private DSW f63358nc;

    /* JADX INFO: renamed from: Sg */
    private float f63356Sg = 1.0f;

    /* JADX INFO: renamed from: tN */
    private boolean f63359tN = false;
    private long AlY = 0;

    /* JADX INFO: renamed from: wN */
    private float f63361wN = 0.0f;

    /* JADX INFO: renamed from: vc */
    private float f63360vc = 0.0f;
    private int DSW = 0;
    private float qsH = -2.1474836E9f;
    private float NjR = 2.1474836E9f;
    protected boolean YFl = false;

    /* JADX INFO: renamed from: eT */
    private boolean f63357eT = false;

    private boolean aIu() {
        return m56416nc() < 0.0f;
    }

    /* JADX INFO: renamed from: qO */
    private float m56410qO() {
        DSW dsw = this.f63358nc;
        if (dsw == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / dsw.YoT()) / Math.abs(this.f63356Sg);
    }

    private void wXo() {
        if (this.f63358nc == null) {
            return;
        }
        float f3 = this.f63360vc;
        if (f3 < this.qsH || f3 > this.NjR) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.qsH), Float.valueOf(this.NjR), Float.valueOf(this.f63360vc)));
        }
    }

    @MainThread
    protected void AlY(boolean z2) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z2) {
            this.YFl = false;
        }
    }

    public float DSW() {
        return this.f63360vc;
    }

    /* JADX INFO: renamed from: EH */
    public float m56411EH() {
        DSW dsw = this.f63358nc;
        if (dsw == null) {
            return 0.0f;
        }
        float f3 = this.qsH;
        return f3 == -2.1474836E9f ? dsw.m56152vc() : f3;
    }

    @MainThread
    /* JADX INFO: renamed from: GA */
    public void m56412GA() {
        Wwa();
        AlY();
    }

    public void NjR() {
        m56417tN(-m56416nc());
    }

    @Override // com.bytedance.adsdk.p085Sg.p091vc.YFl
    /* JADX INFO: renamed from: Sg */
    void mo56406Sg() {
        super.mo56406Sg();
        m56407Sg(aIu());
    }

    /* JADX INFO: renamed from: Sg */
    public void m56413Sg(float f3) {
        YFl(this.qsH, f3);
    }

    @MainThread
    protected void Wwa() {
        AlY(true);
    }

    public void YFl(float f3) {
        if (this.f63361wN == f3) {
            return;
        }
        float fM56421Sg = C5771wN.m56421Sg(f3, m56411EH(), rkt());
        this.f63361wN = fM56421Sg;
        if (this.f63357eT) {
            fM56421Sg = (float) Math.floor(fM56421Sg);
        }
        this.f63360vc = fM56421Sg;
        this.AlY = 0L;
        m56408tN();
    }

    public void YFl(float f3, float f4) {
        if (f3 > f4) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f3), Float.valueOf(f4)));
        }
        DSW dsw = this.f63358nc;
        float fM56152vc = dsw == null ? -3.4028235E38f : dsw.m56152vc();
        DSW dsw2 = this.f63358nc;
        float fDSW = dsw2 == null ? Float.MAX_VALUE : dsw2.DSW();
        float fM56421Sg = C5771wN.m56421Sg(f3, fM56152vc, fDSW);
        float fM56421Sg2 = C5771wN.m56421Sg(f4, fM56152vc, fDSW);
        if (fM56421Sg == this.qsH && fM56421Sg2 == this.NjR) {
            return;
        }
        this.qsH = fM56421Sg;
        this.NjR = fM56421Sg2;
        YFl((int) C5771wN.m56421Sg(this.f63360vc, fM56421Sg, fM56421Sg2));
    }

    public void YFl(int i3) {
        YFl(i3, (int) this.NjR);
    }

    public void YFl(DSW dsw) {
        boolean z2 = this.f63358nc == null;
        this.f63358nc = dsw;
        if (z2) {
            YFl(Math.max(this.qsH, dsw.m56152vc()), Math.min(this.NjR, dsw.DSW()));
        } else {
            YFl((int) dsw.m56152vc(), (int) dsw.DSW());
        }
        float f3 = this.f63360vc;
        this.f63360vc = 0.0f;
        this.f63361wN = 0.0f;
        YFl((int) f3);
        m56408tN();
    }

    @MainThread
    public void YoT() {
        Wwa();
        m56407Sg(aIu());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        mo56406Sg();
        Wwa();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j3) {
        m56415lG();
        if (this.f63358nc == null || !isRunning()) {
            return;
        }
        C5772wN.YFl("LottieValueAnimator#doFrame");
        long j4 = this.AlY;
        float fM56410qO = (j4 != 0 ? j3 - j4 : 0L) / m56410qO();
        float f3 = this.f63361wN;
        if (aIu()) {
            fM56410qO = -fM56410qO;
        }
        float f4 = f3 + fM56410qO;
        boolean zM56423tN = C5771wN.m56423tN(f4, m56411EH(), rkt());
        float f5 = this.f63361wN;
        float fM56421Sg = C5771wN.m56421Sg(f4, m56411EH(), rkt());
        this.f63361wN = fM56421Sg;
        if (this.f63357eT) {
            fM56421Sg = (float) Math.floor(fM56421Sg);
        }
        this.f63360vc = fM56421Sg;
        this.AlY = j3;
        if (!this.f63357eT || this.f63361wN != f5) {
            m56408tN();
        }
        if (!zM56423tN) {
            if (getRepeatCount() == -1 || this.DSW < getRepeatCount()) {
                YFl();
                this.DSW++;
                if (getRepeatMode() == 2) {
                    this.f63359tN = !this.f63359tN;
                    NjR();
                } else {
                    float fRkt = aIu() ? rkt() : m56411EH();
                    this.f63361wN = fRkt;
                    this.f63360vc = fRkt;
                }
                this.AlY = j3;
            } else {
                float fM56411EH = this.f63356Sg < 0.0f ? m56411EH() : rkt();
                this.f63361wN = fM56411EH;
                this.f63360vc = fM56411EH;
                Wwa();
                m56407Sg(aIu());
            }
        }
        wXo();
        C5772wN.m56424Sg("LottieValueAnimator#doFrame");
    }

    @MainThread
    /* JADX INFO: renamed from: eT */
    public void m56414eT() {
        this.YFl = true;
        YFl(aIu());
        YFl((int) (aIu() ? rkt() : m56411EH()));
        this.AlY = 0L;
        this.DSW = 0;
        m56415lG();
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = 1.0d)
    public float getAnimatedFraction() {
        float fM56411EH;
        float fRkt;
        float fM56411EH2;
        if (this.f63358nc == null) {
            return 0.0f;
        }
        if (aIu()) {
            fM56411EH = rkt() - this.f63360vc;
            fRkt = rkt();
            fM56411EH2 = m56411EH();
        } else {
            fM56411EH = this.f63360vc - m56411EH();
            fRkt = rkt();
            fM56411EH2 = m56411EH();
        }
        return fM56411EH / (fRkt - fM56411EH2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m56419vc());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        DSW dsw = this.f63358nc;
        if (dsw == null) {
            return 0L;
        }
        return (long) dsw.m56153wN();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: lG */
    protected void m56415lG() {
        if (isRunning()) {
            AlY(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    /* JADX INFO: renamed from: nc */
    public float m56416nc() {
        return this.f63356Sg;
    }

    @MainThread
    public void pDU() {
        this.YFl = true;
        m56415lG();
        this.AlY = 0L;
        if (aIu() && DSW() == m56411EH()) {
            YFl(rkt());
        } else if (!aIu() && DSW() == rkt()) {
            YFl(m56411EH());
        }
        m56409wN();
    }

    public void qsH() {
        this.f63358nc = null;
        this.qsH = -2.1474836E9f;
        this.NjR = 2.1474836E9f;
    }

    public float rkt() {
        DSW dsw = this.f63358nc;
        if (dsw == null) {
            return 0.0f;
        }
        float f3 = this.NjR;
        return f3 == 2.1474836E9f ? dsw.DSW() : f3;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i3) {
        super.setRepeatMode(i3);
        if (i3 == 2 || !this.f63359tN) {
            return;
        }
        this.f63359tN = false;
        NjR();
    }

    /* JADX INFO: renamed from: tN */
    public void m56417tN(float f3) {
        this.f63356Sg = f3;
    }

    /* JADX INFO: renamed from: tN */
    public void m56418tN(boolean z2) {
        this.f63357eT = z2;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    /* JADX INFO: renamed from: vc */
    public float m56419vc() {
        DSW dsw = this.f63358nc;
        if (dsw == null) {
            return 0.0f;
        }
        return (this.f63360vc - dsw.m56152vc()) / (this.f63358nc.DSW() - this.f63358nc.m56152vc());
    }
}
