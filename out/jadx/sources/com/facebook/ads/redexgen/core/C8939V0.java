package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.V0 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8939V0 implements InterfaceC8499Nt {
    public final /* synthetic */ C8489Nj A00;

    public C8939V0(C8489Nj c8489Nj) {
        this.A00 = c8489Nj;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8499Nt
    public final void ABL(boolean z2) {
        if (this.A00.A08 && this.A00.A00 != null) {
            this.A00.A00.setEnabled(z2);
            this.A00.A00.setAlpha(z2 ? 1.0f : 0.3f);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8499Nt
    public final void AC0(boolean z2) {
        if (this.A00.A08 && this.A00.A02 != null) {
            this.A00.A02.setEnabled(z2);
            this.A00.A02.setAlpha(z2 ? 1.0f : 0.3f);
        }
    }
}
