package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.W5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9005W5 extends AbstractRunnableC8281KL {
    public final /* synthetic */ C7815CN A00;
    public final /* synthetic */ C8242Jg A01;

    public C9005W5(C7815CN c7815cn, C8242Jg c8242Jg) {
        this.A00 = c7815cn;
        this.A01 = c8242Jg;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8281KL
    public final void A01() {
        this.A00.A01.onError(this.A00.A00, AbstractC8328L8.A00(this.A01));
    }
}
