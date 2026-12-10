package com.facebook.ads.redexgen.core;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Th */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8858Th extends AbstractRunnableC8294KY {
    public final /* synthetic */ InterfaceC8636Q6 A00;
    public final /* synthetic */ C8637Q7 A01;

    public C8858Th(C8637Q7 c8637q7, InterfaceC8636Q6 interfaceC8636Q6) {
        this.A01 = c8637q7;
        this.A00 = interfaceC8636Q6;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setAnimationListener(new C8859Ti(this));
        this.A01.startAnimation(alphaAnimation);
    }
}
