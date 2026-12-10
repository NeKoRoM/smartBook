package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sz */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8815Sz extends AbstractRunnableC8294KY {
    public final /* synthetic */ C76379S A00;

    public C8815Sz(C76379S c76379s) {
        this.A00 = c76379s;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A00.A0C.getEventBus().A04(this.A00.A0E, this.A00.A06, this.A00.A08, this.A00.A05, this.A00.A04, this.A00.A03, this.A00.A07, this.A00.A0A, this.A00.A0B, this.A00.A0D, this.A00.A09);
        if (this.A00.A01 != null) {
            this.A00.A01.A06();
        }
    }
}
