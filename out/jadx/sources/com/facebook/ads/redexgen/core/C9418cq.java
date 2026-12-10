package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cq */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9418cq implements InterfaceC71020W {
    public final InterfaceC70990T A00;

    public C9418cq(InterfaceC70990T interfaceC70990T) {
        this.A00 = interfaceC70990T;
    }

    public final InterfaceC70990T A00() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71020W
    public final C8097HI AAh() {
        return new C8097HI(this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71020W
    public final C9420cs AAi() {
        return new C9420cs(this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71020W
    public final C9420cs AAj(String str) {
        return new C9420cs(this, str);
    }
}
