package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NL */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8465NL implements View.OnClickListener {
    public final /* synthetic */ C8942V3 A00;

    public ViewOnClickListenerC8465NL(C8942V3 c8942v3) {
        this.A00 = c8942v3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A0B.ACj(EnumC72232U.A06);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
