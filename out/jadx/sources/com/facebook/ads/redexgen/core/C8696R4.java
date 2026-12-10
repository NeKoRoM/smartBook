package com.facebook.ads.redexgen.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.R4 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8696R4 extends AnimatorListenerAdapter {
    public final /* synthetic */ C8540OY A00;

    public C8696R4(C8540OY c8540oy) {
        this.A00 = c8540oy;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.A00.A00.setVisibility(8);
    }
}
