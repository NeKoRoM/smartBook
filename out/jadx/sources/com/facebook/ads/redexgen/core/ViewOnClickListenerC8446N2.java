package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.N2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8446N2 implements View.OnClickListener {
    public final /* synthetic */ C8946V7 A00;

    public ViewOnClickListenerC8446N2(C8946V7 c8946v7) {
        this.A00 = c8946v7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A07.ABy();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
