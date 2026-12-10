package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9279aY extends AbstractRunnableC8281KL {
    public final /* synthetic */ C9276aV A00;

    public C9279aY(C9276aV c9276aV) {
        this.A00 = c9276aV;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8281KL
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onAdLoaded(this.A00.A01.A07());
        }
    }
}
