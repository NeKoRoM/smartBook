package com.facebook.ads.redexgen.core;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8840TP extends AbstractC8737Rj {
    public final /* synthetic */ C76449Z A00;

    public C8840TP(C76449Z c76449z) {
        this.A00 = c76449z;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8737Rj
    public final void A03() {
        if (!this.A00.A0E.A07()) {
            this.A00.setImpressionRecordingFlag(this.A00.A0E);
            if (!TextUtils.isEmpty(this.A00.A0A)) {
                ((AbstractC8964VP) ((AbstractC8964VP) this.A00)).A0C.AA6(this.A00.A0A, new C8514O8().A03(this.A00.A09).A02(this.A00.A0E).A04(((AbstractC8964VP) ((AbstractC8964VP) this.A00)).A0A.A0b()).A05());
                C71601T.A07(((AbstractC8964VP) ((AbstractC8964VP) this.A00)).A0A.A1Q(), this.A00.A0D);
                this.A00.A0D.A0E().A36();
                AbstractC72152M.A02(this.A00.A03.A0a(), AbstractC8360Le.A00(((AbstractC8964VP) ((AbstractC8964VP) this.A00)).A0A.A0c()));
            }
        }
    }
}
