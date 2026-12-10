package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8427Mj implements View.OnClickListener {
    public final /* synthetic */ C8430Mm A00;

    public ViewOnClickListenerC8427Mj(C8430Mm c8430Mm) {
        this.A00 = c8430Mm;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A0D();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
