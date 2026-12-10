package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ap */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9295ap implements InterfaceC73895D {
    public final /* synthetic */ C7980FL A00;

    public C9295ap(C7980FL c7980fl) {
        this.A00 = c7980fl;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73895D
    public final void AEc(AbstractC738256 abstractC738256, C73594j c73594j, C73594j c73594j2) {
        this.A00.A1j(abstractC738256, c73594j, c73594j2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73895D
    public final void AEe(AbstractC738256 abstractC738256, C73594j c73594j, C73594j c73594j2) {
        this.A00.A0r.A0Y(abstractC738256);
        this.A00.A1k(abstractC738256, c73594j, c73594j2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73895D
    public final void AEg(AbstractC738256 abstractC738256, C73594j c73594j, C73594j c73594j2) {
        abstractC738256.A0X(false);
        if (this.A00.A0C) {
            if (this.A00.A05.A0H(abstractC738256, abstractC738256, c73594j, c73594j2)) {
                this.A00.A1M();
            }
        } else {
            if (!this.A00.A05.A0G(abstractC738256, c73594j, c73594j2)) {
                return;
            }
            this.A00.A1M();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC73895D
    public final void AHG(AbstractC738256 abstractC738256) {
        this.A00.A06.A1D(abstractC738256.A0H, this.A00.A0r);
    }
}
