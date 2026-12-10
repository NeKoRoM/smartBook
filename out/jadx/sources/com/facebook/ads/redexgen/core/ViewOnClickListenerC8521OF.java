package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8521OF implements View.OnClickListener {
    public final /* synthetic */ C8923Uk A00;

    public ViewOnClickListenerC8521OF(C8923Uk c8923Uk) {
        this.A00 = c8923Uk;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A02();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
