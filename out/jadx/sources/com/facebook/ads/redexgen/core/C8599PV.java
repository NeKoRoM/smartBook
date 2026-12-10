package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.PV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8599PV extends AbstractC76068x<C76339O> {
    public final /* synthetic */ C8580PC A00;

    public C8599PV(C8580PC c8580pc) {
        this.A00 = c8580pc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C76339O c76339o) {
        if (this.A00.A00 == null) {
            return;
        }
        this.A00.setText(this.A00.A02(this.A00.A00.getDuration() - this.A00.A00.getCurrentPositionInMillis()));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    public final Class<C76339O> A01() {
        return C76339O.class;
    }
}
