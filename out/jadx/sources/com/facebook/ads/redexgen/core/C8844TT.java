package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8844TT extends AbstractC8737Rj {
    public final /* synthetic */ InterfaceC8208J7 A00;
    public final /* synthetic */ C8377Lv A01;
    public final /* synthetic */ C8650QK A02;
    public final /* synthetic */ C8842TR A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public C8844TT(C8842TR c8842tr, String str, C8650QK c8650qk, InterfaceC8208J7 interfaceC8208J7, Map map, C8377Lv c8377Lv) {
        this.A03 = c8842tr;
        this.A04 = str;
        this.A02 = c8650qk;
        this.A00 = interfaceC8208J7;
        this.A05 = map;
        this.A01 = c8377Lv;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8737Rj
    public final void A03() {
        if (!this.A03.A02.A0Z() && !TextUtils.isEmpty(this.A04) && !this.A03.A05.get(this.A02.A02())) {
            this.A00.AA6(this.A04, new C8514O8(this.A05).A03(this.A03.A03).A02(this.A01).A05());
            C71601T.A07(this.A03.A00, this.A03.A06);
            this.A03.A05.put(this.A02.A02(), true);
        }
    }
}
