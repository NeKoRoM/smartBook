package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.T9 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8824T9 extends AbstractRunnableC8294KY {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C8822T7 A02;

    public C8824T9(C8822T7 c8822t7, int i3, int i4) {
        this.A02 = c8822t7;
        this.A00 = i3;
        this.A01 = i4;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A02.A0B.A02(new C8698R6(this.A00, this.A01));
    }
}
