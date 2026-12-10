package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9411cj extends AbstractRunnableC8294KY {
    public final /* synthetic */ C71270w A00;

    public C9411cj(C71270w c71270w) {
        this.A00 = c71270w;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A00.A07();
        this.A00.A02.A06();
        this.A00.A05.countDown();
    }
}
