package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.To */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8865To implements InterfaceC8634Q4 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C8863Tm A01;

    public C8865To(C8863Tm c8863Tm, int i3) {
        this.A01 = c8863Tm;
        this.A00 = i3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8634Q4
    public final void ABK() {
        this.A01.A0R(false, this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8634Q4
    public final void ABi(int i3) {
        C8863Tm.A02(this.A01, i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8634Q4
    public final void ABz(float f3) {
        if (!this.A01.A08) {
            this.A01.A0G(f3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8634Q4
    public final void ADa(boolean z2) {
        this.A01.A0Q(z2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8634Q4
    public final void AE0(String str) {
        this.A01.A0D.A0E().A3L(str);
        this.A01.A0H.A4P(this.A01.A0J.A7M());
        this.A01.A0H(3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8634Q4
    public final void AHI() {
        this.A01.A09 = false;
        this.A01.A0I.setProgressImmediate(0.0f);
        this.A01.A0I.setToolbarActionMode(2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8634Q4
    public final void AHJ(float f3) {
        this.A01.A0I.setProgress(100.0f * f3);
    }
}
