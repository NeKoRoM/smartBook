package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nb */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8481Nb implements View.OnClickListener {
    public final /* synthetic */ C8940V1 A00;

    public ViewOnClickListenerC8481Nb(C8940V1 c8940v1) {
        this.A00 = c8940v1;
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
