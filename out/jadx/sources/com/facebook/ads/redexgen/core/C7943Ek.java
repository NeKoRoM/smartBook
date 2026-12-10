package com.facebook.ads.redexgen.core;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ek */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7943Ek extends C9266aL {
    public InterfaceC8672Qg A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A04(NativeAdLayout nativeAdLayout, C9237Zs c9237Zs, NativeAd nativeAd, C8233JW c8233jw) {
        C8536OU c8536ou = new C8536OU(c9237Zs);
        MediaView mediaView = new MediaView(c9237Zs);
        AdOptionsView adOptionsView = new AdOptionsView(c9237Zs, nativeAd, nativeAdLayout);
        c8233jw.A09(adOptionsView, 28);
        this.A00 = new C8829TE(c9237Zs, nativeAd, c8233jw, C9007W7.A0L(nativeAd.getInternalNativeAd()).A17(), c8536ou, mediaView, adOptionsView);
        AbstractC8385M3.A0M(nativeAdLayout, c8233jw.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, c8536ou, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.C74105Y, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
