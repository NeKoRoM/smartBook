package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c1 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9367c1 implements InterfaceC744264 {
    public final /* synthetic */ C71741h A00;

    public C9367c1(C71741h c71741h) {
        this.A00 = c71741h;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744264
    public final void ABB() {
        this.A00.A04.AB5();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744264
    public final void ABC() {
        this.A00.A04.AB4(AdError.CACHE_ERROR);
    }
}
