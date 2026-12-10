package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9153YW implements InterfaceC7818CQ {
    public final int A00;
    public final int A01;
    public final C8145I4 A02;

    public C9153YW(C9154YX c9154yx) {
        this.A02 = c9154yx.A00;
        this.A02.A0Y(12);
        this.A00 = this.A02.A0H();
        this.A01 = this.A02.A0H();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7818CQ
    public final int A8C() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7818CQ
    public final boolean A9S() {
        return this.A00 != 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7818CQ
    public final int AEq() {
        return this.A00 == 0 ? this.A02.A0H() : this.A00;
    }
}
