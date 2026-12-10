package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XX */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9095XX implements InterfaceC7975FG {
    public final int A00;
    public final /* synthetic */ C7894Dg A01;

    public C9095XX(C7894Dg c7894Dg, int i3) {
        this.A01 = c7894Dg;
        this.A00 = i3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7975FG
    public final boolean A9b() {
        return this.A01.A0S(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7975FG
    public final void AAm() throws IOException {
        this.A01.A0Q();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7975FG
    public final int AEn(C76649u c76649u, C9179Yw c9179Yw, boolean z2) {
        return this.A01.A0P(this.A00, c76649u, c9179Yw, z2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7975FG
    public final int AGp(long j3) {
        return this.A01.A0O(this.A00, j3);
    }
}
