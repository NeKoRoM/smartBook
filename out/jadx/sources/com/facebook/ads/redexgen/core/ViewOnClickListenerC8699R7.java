package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.R7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8699R7 implements View.OnClickListener {
    public final /* synthetic */ C8503Nx A00;

    public ViewOnClickListenerC8699R7(C8503Nx c8503Nx) {
        this.A00 = c8503Nx;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A04.A04(EnumC8215JE.A0j, null);
            this.A00.A03.A0E().A3X();
            if (this.A00.A00 != null) {
                if (this.A00.A07()) {
                    this.A00.A00.setVolume(1.0f);
                } else {
                    this.A00.A00.setVolume(0.0f);
                }
                this.A00.A09();
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
