package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8968VT implements InterfaceC8407MP {
    public final /* synthetic */ C74025Q A00;
    public final /* synthetic */ AbstractC8964VP A01;

    public C8968VT(AbstractC8964VP abstractC8964VP, C74025Q c74025q) {
        this.A01 = abstractC8964VP;
        this.A00 = c74025q;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8407MP
    public final void ABX() {
        this.A01.A0D.A04(EnumC8215JE.A07, null);
        if (this.A01.A0b()) {
            return;
        }
        if (this.A01.A0Y()) {
            this.A01.A0X(this.A00);
        } else {
            this.A00.finish(1);
        }
    }
}
