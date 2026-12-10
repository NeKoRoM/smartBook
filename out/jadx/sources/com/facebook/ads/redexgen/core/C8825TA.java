package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TA */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8825TA extends AbstractRunnableC8294KY {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C8822T7 A02;
    public final /* synthetic */ EnumC8735Rh A03;

    public C8825TA(C8822T7 c8822t7, EnumC8735Rh enumC8735Rh, int i3, int i4) {
        this.A02 = c8822t7;
        this.A03 = enumC8735Rh;
        this.A00 = i3;
        this.A01 = i4;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (this.A03 == EnumC8735Rh.A07) {
            this.A02.A0L(EnumC8215JE.A0w);
            this.A02.A0A.A0E().A3U();
            this.A02.A0B.A02(C8822T7.A0I);
            return;
        }
        if (this.A03 == EnumC8735Rh.A03) {
            this.A02.A0L(EnumC8215JE.A0r);
            this.A02.A03 = true;
            this.A02.A0B.A02(C8822T7.A0G);
            this.A02.A0K(this.A00);
            return;
        }
        if (this.A03 == EnumC8735Rh.A06) {
            this.A02.A0L(EnumC8215JE.A0q);
            this.A02.A0A.A0E().A3M();
            this.A02.A03 = true;
            this.A02.A07.removeCallbacksAndMessages(null);
            this.A02.A0B.A02(new C76369R(this.A01, this.A01));
            this.A02.A0K(this.A01);
            return;
        }
        if (this.A03 == EnumC8735Rh.A0A) {
            if (C8187Im.A1p(this.A02.A0A)) {
                this.A02.A0A.A0A().AE9();
            }
            this.A02.A0L(EnumC8215JE.A0u);
            this.A02.A0A.A0E().A3b();
            this.A02.A0B.A02(C8822T7.A0H);
            this.A02.A07.removeCallbacksAndMessages(null);
            this.A02.A0H();
            return;
        }
        if (this.A03 == EnumC8735Rh.A05) {
            this.A02.A0L(EnumC8215JE.A0t);
            this.A02.A0A.A0E().A3Q();
            C76058w c76058w = this.A02.A0B;
            final int i3 = this.A00;
            c76058w.A02(new AbstractC8800Sk(i3) { // from class: com.facebook.ads.redexgen.X.9P
            });
            this.A02.A07.removeCallbacksAndMessages(null);
            this.A02.A0K(this.A00);
            return;
        }
        if (this.A03 == EnumC8735Rh.A04) {
            this.A02.A0L(EnumC8215JE.A0s);
            this.A02.A0A.A0E().A3N();
            this.A02.A0B.A02(C8822T7.A0K);
            this.A02.A07.removeCallbacksAndMessages(null);
            return;
        }
        if (this.A03 == EnumC8735Rh.A09) {
            this.A02.A0L(EnumC8215JE.A0q);
            this.A02.A0A.A0E().A3W();
            this.A02.A03 = true;
            this.A02.A07.removeCallbacksAndMessages(null);
            this.A02.A0B.A02(new C76369R(this.A00, this.A01));
            this.A02.A0K(this.A00);
        }
    }
}
