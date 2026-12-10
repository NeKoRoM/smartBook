package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cd */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9405cd extends AbstractRunnableC8294KY {
    public final /* synthetic */ C9404cc A00;
    public final /* synthetic */ C7755BN A01;

    public C9405cd(C9404cc c9404cc, C7755BN c7755bn) {
        this.A00 = c9404cc;
        this.A01 = c7755bn;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A00.A00.A0A();
        if (this.A00.A00.A0C != null) {
            this.A01.setAdViewabilityChecker(this.A00.A00.A0C);
            this.A00.A00.A0C.A0U();
        }
    }
}
