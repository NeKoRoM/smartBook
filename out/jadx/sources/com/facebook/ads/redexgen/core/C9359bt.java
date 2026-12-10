package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bt */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9359bt extends AbstractRunnableC8294KY {
    public final /* synthetic */ C9401cZ A00;
    public final /* synthetic */ C71871u A01;
    public final /* synthetic */ C8001Fi A02;

    public C9359bt(C8001Fi c8001Fi, C71871u c71871u, C9401cZ c9401cZ) {
        this.A02 = c8001Fi;
        this.A01 = c71871u;
        this.A00 = c9401cZ;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A02.A0S(this.A01);
        this.A02.A0P(this.A00);
        this.A02.A00 = null;
        C8242Jg c8242JgA00 = C8242Jg.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0E().A5F(c8242JgA00.A03().getErrorCode(), c8242JgA00.A04());
        this.A02.A07.A0G(c8242JgA00);
    }
}
