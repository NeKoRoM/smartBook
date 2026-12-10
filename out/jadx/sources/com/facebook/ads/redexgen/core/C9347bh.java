package com.facebook.ads.redexgen.core;

import android.content.Context;
import com.facebook.ads.AdSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bh */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9347bh implements InterfaceC75868d {
    @Override // com.facebook.ads.redexgen.core.InterfaceC75868d
    public final String A6c() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75868d
    public final String A6q() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75868d
    public final C75457x A78(C75317j c75317j) {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75868d
    public final String A7o() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75868d
    public final String A8V() {
        if (AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT) {
            return AdSettings.getTestAdType().getAdTypeString();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75868d
    public final boolean A9Y() {
        return AdSettings.isMixedAudience();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75868d
    public final boolean A9d() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75868d
    public final Boolean A9i() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC75868d
    public final boolean isTestMode(Context context) {
        return AdSettings.isTestMode(context);
    }
}
