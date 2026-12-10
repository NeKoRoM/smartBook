package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.by */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9364by implements InterfaceC74706X {
    public final boolean A00;

    public abstract void A00();

    public abstract void A01(boolean z2);

    public AbstractC9364by(boolean z2) {
        this.A00 = z2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABT() {
        if (this.A00) {
            A00();
        } else {
            A01(false);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABc() {
        A01(true);
    }
}
