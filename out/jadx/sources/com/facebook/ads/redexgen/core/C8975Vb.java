package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vb */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8975Vb implements InterfaceC74085W {
    public final /* synthetic */ C8972VY A00;

    public C8975Vb(C8972VY c8972vy) {
        this.A00 = c8972vy;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74085W
    public final boolean A9J() {
        if (this.A00.A0E.canGoBack()) {
            this.A00.A0E.goBack();
            return true;
        }
        return false;
    }
}
