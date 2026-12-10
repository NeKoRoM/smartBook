package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ua */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8913Ua implements InterfaceC8336LG {
    public final /* synthetic */ C7765BX A00;

    public C8913Ua(C7765BX c7765bx) {
        this.A00 = c7765bx;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8336LG
    public final void ABb() {
        this.A00.A08 = false;
        if (this.A00.A04 != null) {
            this.A00.A04.setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8336LG
    public final void ADF(float f3) {
        if (this.A00.A04 != null) {
            this.A00.A04.setProgressImmediate(100.0f * (1.0f - (f3 / this.A00.getAdInfo().A0H().A00())));
        }
    }
}
