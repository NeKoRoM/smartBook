package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8965VQ implements InterfaceC8336LG {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC8964VP A01;

    public C8965VQ(AbstractC8964VP abstractC8964VP, int i3) {
        this.A01 = abstractC8964VP;
        this.A00 = i3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8336LG
    public final void ABb() {
        this.A01.A03 = false;
        this.A01.A0T();
        this.A01.A0E.setToolbarActionMode(this.A01.getCloseButtonStyle());
        if (this.A01.A07 && this.A01.A06 != null) {
            this.A01.A06.A05();
            this.A01.A09.A4P(new C8944V5().A6F());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8336LG
    public final void ADF(float f3) {
        this.A01.A0E.setProgress(100.0f * (1.0f - (f3 / this.A00)));
    }
}
