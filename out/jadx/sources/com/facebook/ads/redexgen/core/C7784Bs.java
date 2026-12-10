package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bs */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7784Bs extends AbstractC8797Sh {
    public final /* synthetic */ C8958VJ A00;

    public C7784Bs(C8958VJ c8958vj) {
        this.A00 = c8958vj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C8798Si c8798Si) {
        new Handler(Looper.getMainLooper()).post(new RunnableC8425Mh(this));
    }
}
