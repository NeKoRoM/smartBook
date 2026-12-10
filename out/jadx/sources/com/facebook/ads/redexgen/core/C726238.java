package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.38 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C726238 extends C73063r {
    public C7777Bl A00;
    public List<C8650QK> A01;

    public C726238(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A00 = new C7777Bl(this, 1, null, null, null);
    }

    public final void A1y(C8738Rk c8738Rk) {
        if (this.A00 != null) {
            this.A00.A0c(c8738Rk);
        }
    }

    public C7777Bl getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList arrayList) {
        this.A01 = arrayList;
        this.A00.A0d(this.A01);
    }
}
