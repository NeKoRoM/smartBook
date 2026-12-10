package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.UT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8906UT extends AbstractRunnableC8294KY {
    public final /* synthetic */ C8903UQ A00;

    public C8906UT(C8903UQ c8903uq) {
        this.A00 = c8903uq;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (!this.A00.A0Z) {
            AbstractC8385M3.A0F(1000, this.A00.A0M);
        }
        this.A00.postDelayed(this, 2000L);
    }
}
