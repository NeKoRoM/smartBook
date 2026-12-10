package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9277aW extends AbstractRunnableC8281KL {
    public final /* synthetic */ C9276aV A00;

    public C9277aW(C9276aV c9276aV) {
        this.A00 = c9276aV;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8281KL
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onLoggingImpression(this.A00.A01.A07());
        }
    }
}
