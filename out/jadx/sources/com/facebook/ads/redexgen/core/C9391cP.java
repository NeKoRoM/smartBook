package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9391cP implements InterfaceC744264 {
    public final /* synthetic */ C8009Fq A00;

    public C9391cP(C8009Fq c8009Fq) {
        this.A00 = c8009Fq;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744264
    public final void ABB() {
        this.A00.A0C.set(true);
        this.A00.A01.ADR(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744264
    public final void ABC() {
        this.A00.A01.ADU(this.A00, AdError.CACHE_ERROR);
    }
}
