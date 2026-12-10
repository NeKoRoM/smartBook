package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sp */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8805Sp extends AbstractC72182P {
    public final /* synthetic */ C8804So A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8805Sp(C8804So c8804So, double d3, double d4, double d5, boolean z2) {
        super(d3, d4, d5, z2);
        this.A00 = c8804So;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC72182P
    public final void A00(boolean z2, boolean z3, C72202R c72202r) {
        if (z3 && !this.A00.A0A) {
            this.A00.A0A = true;
            this.A00.A0Q(this.A00.A0J, this.A00.A0I(EnumC8678Qm.A0B));
        }
    }
}
