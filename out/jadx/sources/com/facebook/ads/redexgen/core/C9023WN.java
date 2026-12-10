package com.facebook.ads.redexgen.core;

import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9023WN implements InterfaceC8228JR {
    public final /* synthetic */ MediaViewVideoRendererApi A00;
    public final /* synthetic */ C9019WJ A01;

    public C9023WN(C9019WJ c9019wj, MediaViewVideoRendererApi mediaViewVideoRendererApi) {
        this.A01 = c9019wj;
        this.A00 = mediaViewVideoRendererApi;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8228JR
    public final void AGT() {
        this.A00.setVolume(0.0f);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8228JR
    public final void AGY(NativeAd nativeAd) {
        this.A01.A0I(C9007W7.A0L(nativeAd.getInternalNativeAd()), null);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8228JR
    public final void AHF() {
        this.A01.A0D();
    }
}
