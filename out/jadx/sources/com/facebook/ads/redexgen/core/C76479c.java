package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9c */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C76479c extends AbstractC8797Sh {
    public final /* synthetic */ C76459a A00;

    public C76479c(C76459a c76459a) {
        this.A00 = c76459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C8798Si c8798Si) {
        new Handler(Looper.getMainLooper()).post(new RunnableC8640QA(this));
    }
}
