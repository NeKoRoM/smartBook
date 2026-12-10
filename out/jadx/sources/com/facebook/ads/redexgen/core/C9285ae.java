package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ae */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9285ae extends AbstractC73694t {
    public boolean A00 = false;
    public final /* synthetic */ AbstractC9284ad A01;

    public C9285ae(AbstractC9284ad abstractC9284ad) {
        this.A01 = abstractC9284ad;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73694t
    public final void A0L(C7980FL c7980fl, int i3) {
        super.A0L(c7980fl, i3);
        if (i3 == 0 && this.A00) {
            this.A00 = false;
            this.A01.A0F();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73694t
    public final void A0M(C7980FL c7980fl, int i3, int i4) {
        if (i3 != 0 || i4 != 0) {
            this.A00 = true;
        }
    }
}
