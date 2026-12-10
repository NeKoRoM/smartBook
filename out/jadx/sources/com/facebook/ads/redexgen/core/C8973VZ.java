package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VZ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8973VZ implements InterfaceC8498Ns {
    public final /* synthetic */ C8972VY A00;

    public C8973VZ(C8972VY c8972vy) {
        this.A00 = c8972vy;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ACw(String str) {
        this.A00.A0C.setProgress(100);
        this.A00.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ACy(String str) {
        this.A00.A05 = true;
        this.A00.A0B.setUrl(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ADG(int i3) {
        if (this.A00.A05) {
            this.A00.A0C.setProgress(i3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ADJ(String str) {
        this.A00.A0B.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8498Ns
    public final void ADL() {
        this.A00.A0A.ABR(14);
    }
}
