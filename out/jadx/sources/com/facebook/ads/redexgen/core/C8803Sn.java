package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sn */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8803Sn implements InterfaceC8682Qq {
    public final View A00;
    public final C9237Zs A01;

    public C8803Sn(C9237Zs c9237Zs, View view) {
        this.A01 = c9237Zs;
        this.A00 = view;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8682Qq
    public final double A8i() {
        C8739Rl result = C8738Rk.A0E(this.A00, 0, this.A01);
        return result.A00();
    }
}
