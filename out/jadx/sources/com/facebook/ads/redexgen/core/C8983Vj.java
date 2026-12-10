package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8983Vj implements InterfaceC8365Lj {
    public final C8364Li A00;
    public final InterfaceC8365Lj A01;

    public C8983Vj(InterfaceC8365Lj interfaceC8365Lj, int i3, int i4) {
        this.A01 = interfaceC8365Lj;
        this.A00 = new C8364Li(i3, i4);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8365Lj
    public final void AEb(String str) {
        this.A00.A04(str);
        if (this.A00.A02() != null && AbstractC8367Ll.A08(this.A00)) {
            this.A01.AEb(this.A00.A02());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8365Lj
    public final void flush() {
        this.A00.A03();
        while (this.A00.A02() != null) {
            if (AbstractC8367Ll.A08(this.A00)) {
                this.A01.AEb(this.A00.A02());
            }
            this.A00.A03();
        }
    }
}
