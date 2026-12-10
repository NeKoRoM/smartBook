package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fr */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8010Fr extends AbstractC9364by {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C8009Fq A01;
    public final /* synthetic */ C9377cB A02;
    public final /* synthetic */ C8003Fk A03;
    public final /* synthetic */ C9237Zs A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8010Fr(C8009Fq c8009Fq, boolean z2, C9237Zs c9237Zs, C8003Fk c8003Fk, C9377cB c9377cB, int i3) {
        super(z2);
        this.A01 = c8009Fq;
        this.A04 = c9237Zs;
        this.A03 = c8003Fk;
        this.A02 = c9377cB;
        this.A00 = i3;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9364by
    public final void A00() {
        this.A01.A01.ADU(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9364by
    public final void A01(boolean z2) {
        C8009Fq.A0D = null;
        if (z2) {
            this.A04.A00().AGG(this.A03.A1U(), this.A02.A1O());
        }
        if (this.A00 == 0) {
            this.A01.A0C.set(true);
            this.A01.A01.ADR(this.A01);
        }
        this.A01.A0B(this.A04, this.A02, this.A00 + 1);
    }
}
