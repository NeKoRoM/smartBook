package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8828TD extends AbstractRunnableC8294KY {
    public final /* synthetic */ C8827TC A00;

    public C8828TD(C8827TC c8827tc) {
        this.A00 = c8827tc;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A00.A02.A06();
        this.A00.A03.getEventBus().A04(this.A00.A05, this.A00.A04);
    }
}
