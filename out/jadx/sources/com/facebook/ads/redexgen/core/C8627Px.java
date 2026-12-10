package com.facebook.ads.redexgen.core;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Px */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8627Px implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C7676A6 A00;

    public C8627Px(C7676A6 c7676a6) {
        this.A00 = c7676a6;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num = (Integer) valueAnimator.getAnimatedValue();
        this.A00.A0Z.getLayoutParams().height = num.intValue();
        this.A00.A0Z.requestLayout();
    }
}
