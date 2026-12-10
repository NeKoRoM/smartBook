package com.facebook.ads.redexgen.core;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fa */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7993Fa extends C9311b6 {
    @Override // com.facebook.ads.redexgen.core.C72823S
    public final int A03(View view) {
        return view.getImportantForAccessibility();
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public final int A05(View view) {
        return view.getMinimumHeight();
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public final int A06(View view) {
        return view.getMinimumWidth();
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public final void A0A(View view) {
        view.postInvalidateOnAnimation();
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public void A0C(View view, int i3) {
        if (i3 == 4) {
            i3 = 2;
        }
        view.setImportantForAccessibility(i3);
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public final void A0D(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public final void A0G(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public final void A0H(View view, Runnable runnable, long j3) {
        view.postOnAnimationDelayed(runnable, j3);
    }

    @Override // com.facebook.ads.redexgen.core.C72823S
    public final boolean A0I(View view) {
        return view.hasTransientState();
    }
}
