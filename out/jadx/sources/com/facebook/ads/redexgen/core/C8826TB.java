package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8826TB extends AbstractRunnableC8294KY {
    public final /* synthetic */ C8822T7 A00;

    public C8826TB(C8822T7 c8822t7) {
        this.A00 = c8822t7;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (!this.A00.A03) {
            C76058w c76058w = this.A00.A0B;
            final int currentPositionInMillis = this.A00.getCurrentPositionInMillis();
            c76058w.A02(new AbstractC8800Sk(currentPositionInMillis) { // from class: com.facebook.ads.redexgen.X.9O
            });
            this.A00.A07.postDelayed(this, this.A00.A00);
        }
    }
}
