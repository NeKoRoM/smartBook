package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ac */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7708Ac extends AbstractC8797Sh {
    public final /* synthetic */ C7707Ab A00;

    public C7708Ac(C7707Ab c7707Ab) {
        this.A00 = c7707Ab;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C8798Si c8798Si) {
        new Handler(Looper.getMainLooper()).post(new RunnableC8622Ps(this));
    }
}
