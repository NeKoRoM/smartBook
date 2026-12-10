package com.facebook.ads.redexgen.core;

import android.database.Observable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4d */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C73534d extends Observable<AbstractC73544e> {
    public final void A00() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC73544e) this.mObservers.get(size)).A00();
        }
    }
}
