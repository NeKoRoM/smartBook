package com.facebook.ads.redexgen.core;

import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ti */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8859Ti extends AnimationAnimationListenerC8384M2 {
    public final /* synthetic */ C8858Th A00;

    public C8859Ti(C8858Th c8858Th) {
        this.A00 = c8858Th;
    }

    @Override // com.facebook.ads.redexgen.core.AnimationAnimationListenerC8384M2, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        AbstractC8385M3.A0H(this.A00.A01);
        this.A00.A00.ACL();
    }
}
