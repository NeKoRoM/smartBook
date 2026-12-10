package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.El */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7944El extends AbstractC8797Sh {
    public final /* synthetic */ C74195h A00;

    public C7944El(C74195h c74195h) {
        this.A00 = c74195h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C8798Si c8798Si) {
        if (this.A00.A08 != null) {
            C9007W7.A0L(this.A00.A08.getInternalNativeAd()).A1e(false, true);
        }
        this.A00.A00.onError();
    }
}
