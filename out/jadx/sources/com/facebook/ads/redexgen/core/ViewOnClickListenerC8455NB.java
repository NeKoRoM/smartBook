package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8455NB implements View.OnClickListener {
    public final /* synthetic */ C8457ND A00;

    public ViewOnClickListenerC8455NB(C8457ND c8457nd) {
        this.A00 = c8457nd;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A04.A9m();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
