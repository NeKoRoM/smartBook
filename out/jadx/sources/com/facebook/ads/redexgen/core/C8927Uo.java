package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uo */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8927Uo extends AbstractRunnableC8294KY {
    public final /* synthetic */ C8512O6 A00;

    public C8927Uo(C8512O6 c8512o6) {
        this.A00 = c8512o6;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A00.A03();
        if (this.A00.A08) {
            this.A00.A0D.postDelayed(this.A00.A0F, 250L);
        }
    }
}
