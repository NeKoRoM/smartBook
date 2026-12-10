package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aI */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9263aI extends AbstractRunnableC8281KL {
    public final /* synthetic */ C9260aF A00;
    public final /* synthetic */ C8242Jg A01;

    public C9263aI(C9260aF c9260aF, C8242Jg c8242Jg) {
        this.A00 = c9260aF;
        this.A01 = c8242Jg;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8281KL
    public final void A01() {
        if (this.A00.A00.A00() != null) {
            this.A00.A00.A00().onAdError(AbstractC8328L8.A00(this.A01));
        }
    }
}
