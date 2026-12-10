package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9381cF implements InterfaceC8513O7 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC9380cE A01;
    public final /* synthetic */ C9007W7 A02;

    public C9381cF(AbstractC9380cE abstractC9380cE, int i3, C9007W7 c9007w7) {
        this.A01 = abstractC9380cE;
        this.A00 = i3;
        this.A02 = c9007w7;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8513O7
    public final void AC8(boolean z2) {
        if (this.A00 == 0) {
            this.A02.A1b(this.A01.A04);
        }
        this.A02.A1e(z2, true);
    }
}
