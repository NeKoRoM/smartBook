package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.dynamicloading.DynamicLoader;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ze */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9223Ze extends AbstractRunnableC8294KY {
    public final /* synthetic */ C9236Zr A00;

    public C9223Ze(C9236Zr c9236Zr) {
        this.A00 = c9236Zr;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        DynamicLoader dynamicLoader = DynamicLoaderFactory.getDynamicLoader();
        if (dynamicLoader != null) {
            dynamicLoader.createBidderTokenProviderApi().getBidderToken(this.A00);
        }
    }
}
