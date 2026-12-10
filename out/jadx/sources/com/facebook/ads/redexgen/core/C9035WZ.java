package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WZ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9035WZ extends AbstractRunnableC8294KY {
    public final /* synthetic */ C9034WY A00;

    public C9035WZ(C9034WY c9034wy) {
        this.A00 = c9034wy;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A00.A0C = false;
        if (this.A00.A0B.getQueue().isEmpty()) {
            this.A00.A0B.execute(this.A00.A0A);
        }
    }
}
