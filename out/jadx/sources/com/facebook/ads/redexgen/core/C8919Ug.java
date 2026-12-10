package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ug */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8919Ug extends AbstractRunnableC8294KY {
    public final /* synthetic */ AbstractC8527OL A00;

    public C8919Ug(AbstractC8527OL abstractC8527OL) {
        this.A00 = abstractC8527OL;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A00.setPressed(false);
        this.A00.postOnAnimationDelayed(this.A00.A08, this.A00.A07);
    }
}
