package com.facebook.ads.redexgen.core;

import android.animation.Animator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.RL */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8713RL implements Animator.AnimatorListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C8438Mu A02;

    public C8713RL(C8438Mu c8438Mu, int i3, int i4) {
        this.A02 = c8438Mu;
        this.A01 = i3;
        this.A00 = i4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.A02.A07(this.A00, this.A01, false);
        if (this.A02.A00 != null) {
            this.A02.A00.removeAllListeners();
            this.A02.A00 = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EnumC8706RE enumC8706RE;
        C8438Mu c8438Mu = this.A02;
        if (this.A01 == this.A02.A04) {
            enumC8706RE = EnumC8706RE.A02;
        } else {
            enumC8706RE = EnumC8706RE.A04;
        }
        c8438Mu.A01 = enumC8706RE;
        if (this.A02.A00 != null) {
            this.A02.A00.removeAllListeners();
            this.A02.A00 = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
