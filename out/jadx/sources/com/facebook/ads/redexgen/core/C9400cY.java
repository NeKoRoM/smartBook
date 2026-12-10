package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9400cY implements InterfaceC8429Ml {
    public final /* synthetic */ C8039GK A00;
    public final /* synthetic */ C7941Ei A01;

    public C9400cY(C8039GK c8039gk, C7941Ei c7941Ei) {
        this.A00 = c8039gk;
        this.A01 = c7941Ei;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8429Ml
    public final void ACA() {
        this.A01.A0E().A46(this.A00.A03 != null);
        if (this.A00.A03 != null) {
            this.A00.A03.A03();
        }
    }
}
