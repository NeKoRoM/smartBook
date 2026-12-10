package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uh */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8920Uh extends AbstractRunnableC8294KY {
    public final /* synthetic */ AbstractC8527OL A00;

    public C8920Uh(AbstractC8527OL abstractC8527OL) {
        this.A00 = abstractC8527OL;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (this.A00.isPressed()) {
            this.A00.postDelayed(this, this.A00.A07);
        } else {
            this.A00.setPressed(true);
            this.A00.postOnAnimationDelayed(this.A00.A09, 250L);
        }
    }
}
