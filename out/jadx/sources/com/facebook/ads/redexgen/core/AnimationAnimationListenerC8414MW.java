package com.facebook.ads.redexgen.core;

import android.view.animation.Animation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.MW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class AnimationAnimationListenerC8414MW implements Animation.AnimationListener {
    public final /* synthetic */ ViewOnClickListenerC7810CI A00;

    public AnimationAnimationListenerC8414MW(ViewOnClickListenerC7810CI viewOnClickListenerC7810CI) {
        this.A00 = viewOnClickListenerC7810CI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ((C8972VY) this.A00).A07.finish(16);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
