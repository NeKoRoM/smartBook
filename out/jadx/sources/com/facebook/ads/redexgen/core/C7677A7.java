package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.A7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7677A7 extends AbstractC8797Sh {
    public final /* synthetic */ C7676A6 A00;

    public C7677A7(C7676A6 c7676a6) {
        this.A00 = c7676a6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C8798Si c8798Si) {
        new Handler(Looper.getMainLooper()).post(new RunnableC8630Q0(this));
    }
}
