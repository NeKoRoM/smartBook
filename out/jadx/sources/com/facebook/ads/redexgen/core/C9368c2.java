package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9368c2 implements InterfaceC71821p {
    public final /* synthetic */ C71741h A00;

    public C9368c2(C71741h c71741h) {
        this.A00 = c71741h;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71821p
    public final void AD2(AdError adError) {
        this.A00.A04.AB4(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71821p
    public final void AD3() {
        this.A00.A04.AB5();
    }
}
