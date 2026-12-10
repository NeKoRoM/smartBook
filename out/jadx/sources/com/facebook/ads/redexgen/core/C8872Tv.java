package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tv */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8872Tv extends AbstractRunnableC8294KY {
    public final /* synthetic */ C7676A6 A00;

    public C8872Tv(C7676A6 c7676a6) {
        this.A00 = c7676a6;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        AbstractC8385M3.A0F(1000, this.A00.A0H);
        this.A00.postDelayed(this, 2000L);
    }
}
