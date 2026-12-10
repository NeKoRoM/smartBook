package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cO */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9390cO implements InterfaceC71821p {
    public final /* synthetic */ C8009Fq A00;

    public C9390cO(C8009Fq c8009Fq) {
        this.A00 = c8009Fq;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71821p
    public final void AD2(AdError adError) {
        this.A00.A01.ADU(this.A00, adError);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71821p
    public final void AD3() {
        this.A00.A0C.set(true);
        this.A00.A01.ADR(this.A00);
    }
}
