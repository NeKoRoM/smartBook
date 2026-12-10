package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TX */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8848TX implements InterfaceC8584PG {
    public final /* synthetic */ C8846TV A00;

    public C8848TX(C8846TV c8846tv) {
        this.A00 = c8846tv;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8584PG
    public final void ADw(int i3) {
        this.A00.A0C(i3, true);
        if (this.A00.A0H()) {
            this.A00.A07();
        } else {
            this.A00.A09(i3);
        }
    }
}
