package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9395cT implements InterfaceC74706X {
    public final /* synthetic */ C8009Fq A00;

    public C9395cT(C8009Fq c8009Fq) {
        this.A00 = c8009Fq;
    }

    private void A00(boolean z2) {
        if (!z2) {
            this.A00.A01.ADU(this.A00, AdError.CACHE_ERROR);
        } else {
            this.A00.A0C.set(true);
            this.A00.A01.ADR(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABT() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABc() {
        A00(true);
    }
}
