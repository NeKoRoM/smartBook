package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8H */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C75658H extends AbstractC8689Qx {
    public final /* synthetic */ C8540OY A00;

    public C75658H(C8540OY c8540oy) {
        this.A00 = c8540oy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C8690Qy c8690Qy) {
        if (this.A00.A01 == null || c8690Qy.A00().getAction() != 0) {
            return;
        }
        this.A00.A04.removeCallbacksAndMessages(null);
        this.A00.A07(new C8695R3(this));
    }
}
