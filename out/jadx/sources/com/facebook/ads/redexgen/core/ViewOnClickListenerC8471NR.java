package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NR */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8471NR implements View.OnClickListener {
    public final /* synthetic */ C8941V2 A00;

    public ViewOnClickListenerC8471NR(C8941V2 c8941v2) {
        this.A00 = c8941v2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A0B.A8n();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
