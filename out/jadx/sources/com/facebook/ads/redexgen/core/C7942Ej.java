package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ej */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7942Ej extends C9282ab {
    public C7942Ej(C74025Q c74025q) {
        super(c74025q);
    }

    @Override // com.facebook.ads.redexgen.core.C9282ab, com.facebook.ads.redexgen.core.InterfaceC8409MR
    public final /* bridge */ /* synthetic */ void A3p(View view, int i3, RelativeLayout.LayoutParams layoutParams) {
        super.A3p(view, i3, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.C9282ab, com.facebook.ads.redexgen.core.InterfaceC8409MR
    public final /* bridge */ /* synthetic */ void A3q(View view, RelativeLayout.LayoutParams layoutParams) {
        super.A3q(view, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.C9282ab, com.facebook.ads.redexgen.core.InterfaceC8409MR
    public final void A4P(String str) {
        super.A4P(str);
        if (this.A00.get() == null) {
            return;
        }
        String strA03 = EnumC8687Qv.A08.A03();
        String rewardedVideoError = EnumC8687Qv.A09.A03();
        if (str.equals(strA03)) {
            this.A00.get().finish(11);
        } else if (str.equals(rewardedVideoError)) {
            this.A00.get().finish(12);
        }
    }

    @Override // com.facebook.ads.redexgen.core.C9282ab, com.facebook.ads.redexgen.core.InterfaceC8409MR
    public final /* bridge */ /* synthetic */ void A4Q(String str, C76048v c76048v) {
        super.A4Q(str, c76048v);
    }

    @Override // com.facebook.ads.redexgen.core.C9282ab, com.facebook.ads.redexgen.core.InterfaceC8409MR
    public final /* bridge */ /* synthetic */ void A9l(String str, C71661Z c71661z) {
        super.A9l(str, c71661z);
    }

    @Override // com.facebook.ads.redexgen.core.C9282ab, com.facebook.ads.redexgen.core.InterfaceC8409MR
    public final /* bridge */ /* synthetic */ void ABR(int i3) {
        super.ABR(i3);
    }
}
