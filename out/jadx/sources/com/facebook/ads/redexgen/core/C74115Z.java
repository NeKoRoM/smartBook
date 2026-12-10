package com.facebook.ads.redexgen.core;

import android.content.Context;
import com.facebook.ads.internal.api.BidderTokenProviderApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5Z */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74115Z implements BidderTokenProviderApi {
    public final C74696W A00 = new C74696W();

    public final C74696W A00() {
        return this.A00;
    }

    @Override // com.facebook.ads.internal.api.BidderTokenProviderApi
    public final String getBidderToken(Context context) {
        return this.A00.A06(C74135b.A09(context));
    }
}
