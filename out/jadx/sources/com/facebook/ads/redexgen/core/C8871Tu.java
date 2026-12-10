package com.facebook.ads.redexgen.core;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tu */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8871Tu extends AbstractC8737Rj {
    public final /* synthetic */ AbstractC8867Tq A00;

    public C8871Tu(AbstractC8867Tq abstractC8867Tq) {
        this.A00 = abstractC8867Tq;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8737Rj
    public final void A03() {
        if (!this.A00.A06.A07()) {
            this.A00.A06.A05();
            if (!TextUtils.isEmpty(this.A00.A01.A1U())) {
                this.A00.A04.AA6(this.A00.A01.A1U(), new C8514O8().A03(this.A00.A0A).A02(this.A00.A06).A04(this.A00.A01.A0b()).A05());
                C8303Kh.A00(this.A00.A03).A0E(this.A00.A09.A83(), this.A00.A01.A1U());
                C71601T.A07(this.A00.A01.A1Q(), this.A00.A03);
                this.A00.A03.A0E().A36();
                AbstractC72152M.A02(this.A00.A01.A0a(), AbstractC8360Le.A00(this.A00.A01.A0c()));
                this.A00.A08.A4P(this.A00.A09.A7Z());
            }
        }
    }
}
