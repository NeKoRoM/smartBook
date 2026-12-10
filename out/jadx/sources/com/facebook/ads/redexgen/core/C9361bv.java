package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bv */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9361bv extends AbstractRunnableC8294KY {
    public final /* synthetic */ AbstractC9360bu A00;
    public final /* synthetic */ C8242Jg A01;

    public C9361bv(AbstractC9360bu abstractC9360bu, C8242Jg c8242Jg) {
        this.A00 = abstractC9360bu;
        this.A01 = c8242Jg;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A00.A0B.A0E().A5F(this.A01.A03().getErrorCode(), this.A01.A04());
        if (this.A00.A07 != null) {
            this.A00.A07.A0G(this.A01);
        }
    }
}
