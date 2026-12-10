package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wa */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9036Wa extends AbstractRunnableC8294KY {
    public final /* synthetic */ C9034WY A00;

    public C9036Wa(C9034WY c9034wy) {
        this.A00 = c9034wy;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() throws Exception {
        C9034WY.A00(this.A00);
        if (this.A00.A01 > 0) {
            try {
                Thread.sleep(this.A00.A01);
            } catch (InterruptedException unused) {
            }
        }
        this.A00.A0B();
    }
}
