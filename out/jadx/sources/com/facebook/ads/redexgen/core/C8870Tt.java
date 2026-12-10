package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tt */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8870Tt implements InterfaceC8336LG {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractRunnableC8294KY A01;
    public final /* synthetic */ AbstractC8867Tq A02;

    public C8870Tt(AbstractC8867Tq abstractC8867Tq, int i3, AbstractRunnableC8294KY abstractRunnableC8294KY) {
        this.A02 = abstractC8867Tq;
        this.A00 = i3;
        this.A01 = abstractRunnableC8294KY;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8336LG
    public final void ABb() throws Throwable {
        this.A01.run();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8336LG
    public final void ADF(float f3) {
        this.A02.A07.setProgress(100.0f * (1.0f - (f3 / this.A00)));
    }
}
