package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bn */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9353bn extends AbstractRunnableC8294KY {
    public final /* synthetic */ C8009Fq A00;
    public final /* synthetic */ C71871u A01;
    public final /* synthetic */ C7997Fe A02;

    public C9353bn(C7997Fe c7997Fe, C71871u c71871u, C8009Fq c8009Fq) {
        this.A02 = c7997Fe;
        this.A01 = c71871u;
        this.A00 = c8009Fq;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A02.A0S(this.A01);
        this.A02.A0P(this.A00);
        this.A02.A00 = null;
        AdErrorType adErrorType = AdErrorType.RV_AD_TIMEOUT;
        this.A02.A0B.A0E().A5F(adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
        this.A02.A07.A0G(new C8242Jg(adErrorType, ""));
    }
}
