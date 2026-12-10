package com.facebook.ads.redexgen.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Py */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8628Py extends AnimatorListenerAdapter {
    public final /* synthetic */ C7676A6 A00;
    public final /* synthetic */ boolean A01;

    public C8628Py(C7676A6 c7676a6, boolean z2) {
        this.A00 = c7676a6;
        this.A01 = z2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.A00.A0H.setTranslationY(0.0f);
        this.A00.A0T();
        if (!this.A01 && this.A00.A0G != null) {
            this.A00.A0G.destroy();
        }
    }
}
