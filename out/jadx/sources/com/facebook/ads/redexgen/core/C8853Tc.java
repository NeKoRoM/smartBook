package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8853Tc implements InterfaceC8641QB {
    public final /* synthetic */ C76459a A00;

    public C8853Tc(C76459a c76459a) {
        this.A00 = c76459a;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8641QB
    public final void A8w() {
        if (this.A00.A02 instanceof C7765BX) {
            ((C7765BX) this.A00.A02).A16();
            C8216JF.A02(EnumC8215JE.A0c, null, ((AbstractC8867Tq) this.A00).A01.A1U(), ((AbstractC8867Tq) this.A00).A03.A09());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8641QB
    public final void AGm() {
        if (this.A00.A02 instanceof C7765BX) {
            ((C7765BX) this.A00.A02).A18(this.A00.A0K);
            C8216JF.A02(EnumC8215JE.A0c, null, ((AbstractC8867Tq) this.A00).A01.A1U(), ((AbstractC8867Tq) this.A00).A03.A09());
        }
        this.A00.A0a();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8641QB
    public final void AH0() {
        this.A00.A0V();
        if (this.A00.A02 instanceof C7765BX) {
            ((C7765BX) this.A00.A02).getAdDetailsView().setVisibility(8);
        }
    }
}
