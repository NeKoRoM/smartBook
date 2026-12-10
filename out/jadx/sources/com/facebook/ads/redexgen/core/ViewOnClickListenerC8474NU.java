package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NU */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8474NU implements View.OnClickListener {
    public final /* synthetic */ C8476NW A00;

    public ViewOnClickListenerC8474NU(C8476NW c8476nw) {
        this.A00 = c8476nw;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A02.A8n();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
