package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.UN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8900UN implements InterfaceC8513O7 {
    public final WeakReference<AbstractC7757BP> A00;

    public C8900UN(AbstractC7757BP abstractC7757BP) {
        this.A00 = new WeakReference<>(abstractC7757BP);
    }

    public /* synthetic */ C8900UN(AbstractC7757BP abstractC7757BP, C7762BU c7762bu) {
        this(abstractC7757BP);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8513O7
    public final void AC8(boolean z2) {
        AbstractC7757BP cardLayout = this.A00.get();
        if (cardLayout != null) {
            cardLayout.A06 = z2;
            cardLayout.A05();
        }
    }
}
