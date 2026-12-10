package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cR */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9393cR implements InterfaceC744264 {
    public final /* synthetic */ C8009Fq A00;
    public final /* synthetic */ boolean A01;

    public C9393cR(C8009Fq c8009Fq, boolean z2) {
        this.A00 = c8009Fq;
        this.A01 = z2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744264
    public final void ABB() {
        if (!C8187Im.A1j(this.A00.A04) || !this.A01) {
            this.A00.A0C.set(true);
            this.A00.A01.ADR(this.A00);
        } else {
            this.A00.A06 = AbstractC8606Pc.A01(this.A00.A04, (C8003Fk) this.A00.A03, 0, new C9394cS(this));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC744264
    public final void ABC() {
        this.A00.A01.ADU(this.A00, AdError.CACHE_ERROR);
    }
}
