package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9K */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C76299K extends AbstractC8741Rn {
    public final /* synthetic */ C8646QG A00;

    public C76299K(C8646QG c8646qg) {
        this.A00 = c8646qg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C8789SZ c8789sz) {
        if (!this.A00.A03 || !this.A00.A02) {
            return;
        }
        this.A00.A03 = false;
        if (!this.A00.A0D(EnumC8706RE.A03) && !this.A00.A04) {
            if (!this.A00.A0D(EnumC8706RE.A02)) {
                return;
            }
            this.A00.A03();
            this.A00.A06(true, true);
            return;
        }
        this.A00.A04 = false;
        this.A00.A05.postDelayed(new C8654QO(this), this.A00.A00);
    }
}
