package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vn */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8987Vn implements InterfaceC8365Lj {
    public int A00;
    public final InterfaceC8365Lj A01;
    public final InterfaceC8365Lj A02;

    public C8987Vn(InterfaceC8365Lj interfaceC8365Lj, int i3, InterfaceC8365Lj interfaceC8365Lj2) {
        this.A01 = interfaceC8365Lj;
        this.A00 = i3;
        this.A02 = interfaceC8365Lj2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8365Lj
    public final void AEb(String str) {
        if (this.A00 > 0) {
            this.A01.AEb(str);
            this.A01.flush();
            this.A00--;
            return;
        }
        this.A02.AEb(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8365Lj
    public final void flush() {
        this.A02.flush();
    }
}
