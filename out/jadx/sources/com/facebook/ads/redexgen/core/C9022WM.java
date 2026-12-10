package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.WM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9022WM implements InterfaceC8513O7 {
    public final /* synthetic */ C9019WJ A00;

    public C9022WM(C9019WJ c9019wj) {
        this.A00 = c9019wj;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8513O7
    public final void AC8(boolean z2) {
        this.A00.A0D.set(z2);
        if (this.A00.A0E.get() && this.A00.A02 != null) {
            this.A00.A02.AD0(z2);
        }
    }
}
