package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uf */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8918Uf implements InterfaceC8513O7 {
    public final WeakReference<C7767BZ> A00;

    public C8918Uf(C7767BZ c7767bz) {
        this.A00 = new WeakReference<>(c7767bz);
    }

    public /* synthetic */ C8918Uf(C7767BZ c7767bz, C7776Bk c7776Bk) {
        this(c7767bz);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8513O7
    public final void AC8(boolean z2) {
        C7767BZ cardLayout = this.A00.get();
        if (cardLayout != null) {
            cardLayout.A04 = z2;
            cardLayout.A04();
        }
    }
}
