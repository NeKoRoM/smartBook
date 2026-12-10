package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aH */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9262aH extends AbstractRunnableC8281KL {
    public final /* synthetic */ C9261aG A00;

    public C9262aH(C9261aG c9261aG) {
        this.A00 = c9261aG;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8281KL
    public final void A01() {
        if (this.A00.A01.A00.A00() != null) {
            this.A00.A01.A00.A00().onAdsLoaded();
        }
    }
}
