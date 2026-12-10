package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nf */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8485Nf implements View.OnClickListener {
    public final /* synthetic */ C8489Nj A00;

    public ViewOnClickListenerC8485Nf(C8489Nj c8489Nj) {
        this.A00 = c8489Nj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A0A.canGoBack()) {
                return;
            }
            this.A00.A0A.goBack();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
