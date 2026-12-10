package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aS */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9273aS extends AbstractRunnableC8294KY {
    public final /* synthetic */ C9272aR A00;
    public final /* synthetic */ C7755BN A01;

    public C9273aS(C9272aR c9272aR, C7755BN c7755bn) {
        this.A00 = c9272aR;
        this.A01 = c7755bn;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A01.setAdViewabilityChecker(this.A00.A02.A1A());
        this.A00.A02.A1e(true, true);
    }
}
