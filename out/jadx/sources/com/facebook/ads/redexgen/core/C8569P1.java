package com.facebook.ads.redexgen.core;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.P1 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8569P1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C8903UQ A00;

    public C8569P1(C8903UQ c8903uq) {
        this.A00 = c8903uq;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num = (Integer) valueAnimator.getAnimatedValue();
        this.A00.A0A.getLayoutParams().height = num.intValue();
        this.A00.A0A.requestLayout();
    }
}
