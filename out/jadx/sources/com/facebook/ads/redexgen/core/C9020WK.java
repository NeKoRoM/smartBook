package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WK */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9020WK implements InterfaceC8226JP {
    public WeakReference<C9007W7> A00;

    public C9020WK(C9007W7 c9007w7) {
        this.A00 = new WeakReference<>(c9007w7);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8226JP
    public final void AD0(boolean z2) {
        if (this.A00.get() != null) {
            this.A00.get().A1e(z2, false);
        }
    }
}
