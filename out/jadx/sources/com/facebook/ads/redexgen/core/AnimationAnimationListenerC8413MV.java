package com.facebook.ads.redexgen.core;

import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.MV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class AnimationAnimationListenerC8413MV implements Animation.AnimationListener {
    public final /* synthetic */ ViewOnClickListenerC7810CI A00;

    public AnimationAnimationListenerC8413MV(ViewOnClickListenerC7810CI viewOnClickListenerC7810CI) {
        this.A00 = viewOnClickListenerC7810CI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.A00.A06();
        if (this.A00.A04 > 0) {
            this.A00.A05.postDelayed(this.A00.A07, this.A00.A04);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
