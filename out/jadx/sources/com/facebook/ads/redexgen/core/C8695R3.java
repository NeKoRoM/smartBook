package com.facebook.ads.redexgen.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.R3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8695R3 extends AnimatorListenerAdapter {
    public final /* synthetic */ C75658H A00;

    public C8695R3(C75658H c75658h) {
        this.A00 = c75658h;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.A00.A00.A04.postDelayed(new C8541OZ(this), 2000L);
    }
}
