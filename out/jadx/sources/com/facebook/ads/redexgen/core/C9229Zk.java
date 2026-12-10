package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zk */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9229Zk extends AbstractRunnableC8294KY {
    public final /* synthetic */ C9236Zr A00;

    public C9229Zk(C9236Zr c9236Zr) {
        this.A00 = c9236Zr;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        for (C755789 c755789 : C755688.A02()) {
            C755688.A0A(this.A00, c755789.A02(), c755789.A00(), c755789.A01(), false);
        }
        C755688.A02().clear();
    }
}
