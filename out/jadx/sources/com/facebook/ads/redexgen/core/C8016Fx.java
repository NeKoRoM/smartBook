package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fx */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8016Fx extends AbstractC9364by {
    public final /* synthetic */ C8009Fq A00;
    public final /* synthetic */ AbstractC9383cH A01;
    public final /* synthetic */ C8003Fk A02;
    public final /* synthetic */ boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8016Fx(C8009Fq c8009Fq, boolean z2, boolean z3, C8003Fk c8003Fk, AbstractC9383cH abstractC9383cH) {
        super(z2);
        this.A00 = c8009Fq;
        this.A03 = z3;
        this.A02 = c8003Fk;
        this.A01 = abstractC9383cH;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9364by
    public final void A00() {
        this.A00.A01.ADU(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9364by
    public final void A01(boolean z2) {
        if (!C8187Im.A1j(this.A00.A04) || !this.A03) {
            this.A00.A0C.set(true);
            this.A00.A01.ADR(this.A01);
        } else {
            this.A00.A06 = AbstractC8606Pc.A01(this.A00.A04, this.A02, 0, new C9392cQ(this));
        }
    }
}
