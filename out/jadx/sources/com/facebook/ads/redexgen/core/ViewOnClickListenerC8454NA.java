package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NA */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8454NA implements View.OnClickListener {
    public final /* synthetic */ C8457ND A00;

    public ViewOnClickListenerC8454NA(C8457ND c8457nd) {
        this.A00 = c8457nd;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (this.A00.A05) {
                this.A00.A04.A4h();
            } else {
                this.A00.A04.A4i();
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
