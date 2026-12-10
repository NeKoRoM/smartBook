package com.facebook.ads.redexgen.core;

import android.R;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VS */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8967VS extends AbstractRunnableC8294KY {
    public final /* synthetic */ AnimationAnimationListenerC8421Md A00;

    public C8967VS(AnimationAnimationListenerC8421Md animationAnimationListenerC8421Md) {
        this.A00 = animationAnimationListenerC8421Md;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A00.A00.finish(3);
        this.A00.A00.A05().overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }
}
