package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ur */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8930Ur extends AbstractRunnableC8294KY {
    public final WeakReference<C8738Rk> A00;

    public C8930Ur(C8738Rk c8738Rk) {
        this.A00 = new WeakReference<>(c8738Rk);
    }

    public C8930Ur(WeakReference<C8738Rk> weakReference) {
        this.A00 = weakReference;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        C8738Rk viewabilityChecker = this.A00.get();
        if (viewabilityChecker != null) {
            viewabilityChecker.A0U();
        }
    }
}
