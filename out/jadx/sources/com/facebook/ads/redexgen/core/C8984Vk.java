package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vk */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8984Vk implements InterfaceC8365Lj {
    public int A00;
    public final InterfaceC8365Lj A01;

    public C8984Vk(InterfaceC8365Lj interfaceC8365Lj, int i3) {
        this.A01 = interfaceC8365Lj;
        this.A00 = i3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8365Lj
    public final void AEb(String str) {
        if (this.A00 > 0) {
            this.A01.AEb(str);
            this.A00--;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8365Lj
    public final void flush() {
        this.A01.flush();
    }
}
