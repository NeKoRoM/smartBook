package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.PB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8579PB implements View.OnClickListener {
    public final /* synthetic */ C8902UP A00;

    public ViewOnClickListenerC8579PB(C8902UP c8902up) {
        this.A00 = c8902up;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (this.A00.A02 == null) {
                return;
            }
            this.A00.A02.AGm();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
