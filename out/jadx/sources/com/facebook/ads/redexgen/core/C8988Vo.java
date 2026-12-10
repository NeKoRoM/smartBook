package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vo */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8988Vo extends AbstractRunnableC8294KY {
    public final /* synthetic */ C8337LH A00;

    public C8988Vo(C8337LH c8337lh) {
        this.A00 = c8337lh;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (this.A00.A05()) {
            this.A00.A02();
            this.A00.A05.postDelayed(this, this.A00.A02);
        }
    }
}
