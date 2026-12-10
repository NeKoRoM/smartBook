package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Md */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class AnimationAnimationListenerC8421Md implements Animation.AnimationListener {
    public final /* synthetic */ C74025Q A00;
    public final /* synthetic */ AbstractC8964VP A01;
    public final /* synthetic */ AbstractC8964VP A02;

    public AnimationAnimationListenerC8421Md(AbstractC8964VP abstractC8964VP, AbstractC8964VP abstractC8964VP2, C74025Q c74025q) {
        this.A01 = abstractC8964VP;
        this.A02 = abstractC8964VP2;
        this.A00 = c74025q;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.A01.A04 = false;
        AbstractC8385M3.A0H(this.A02);
        new Handler().postDelayed(new C8967VS(this), 200L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
