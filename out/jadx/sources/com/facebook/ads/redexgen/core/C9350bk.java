package com.facebook.ads.redexgen.core;

import android.os.Message;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bk */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9350bk extends AbstractRunnableC8281KL {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ AbstractC9348bi A01;

    public C9350bk(AbstractC9348bi abstractC9348bi, Message message) {
        this.A01 = abstractC9348bi;
        this.A00 = message;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8281KL
    public final void A01() {
        this.A01.A05.A8u(this.A00);
    }
}
