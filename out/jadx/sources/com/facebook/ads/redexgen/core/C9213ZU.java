package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.bridge.gms.AdvertisingId;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ZU */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9213ZU implements InterfaceC75357n {
    public final /* synthetic */ AdvertisingId A00;
    public final /* synthetic */ C9212ZT A01;

    public C9213ZU(C9212ZT c9212zt, AdvertisingId advertisingId) {
        this.A01 = c9212zt;
        this.A00 = advertisingId;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75357n
    public final boolean A9W() {
        return this.A00.isLimitAdTracking();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75357n
    public final String getId() {
        return this.A00.getId();
    }
}
