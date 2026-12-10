package com.facebook.ads.redexgen.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.P2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8570P2 extends AnimatorListenerAdapter {
    public final /* synthetic */ C8903UQ A00;
    public final /* synthetic */ boolean A01;

    public C8570P2(C8903UQ c8903uq, boolean z2) {
        this.A00 = c8903uq;
        this.A01 = z2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.A00.A0M.setTranslationY(0.0f);
        this.A00.A0U();
        if (!this.A01 && this.A00.A0J != null) {
            this.A00.A0J.destroy();
        }
        if (this.A00.A0g == null) {
            return;
        }
        this.A00.A0g.setVisibility(this.A01 ? 8 : 0);
    }
}
