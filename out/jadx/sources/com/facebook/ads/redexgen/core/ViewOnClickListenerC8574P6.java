package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.P6 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8574P6 implements View.OnClickListener {
    public final /* synthetic */ C8903UQ A00;

    public ViewOnClickListenerC8574P6(C8903UQ c8903uq) {
        this.A00 = c8903uq;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A0O) {
                this.A00.A0P = true;
                this.A00.A0d(((C8055Ga) this.A00.A0c).A0G().toString());
                if (this.A00.A0G.A0U() >= 0) {
                    this.A00.A09.postDelayed(this.A00.A0i, this.A00.A0G.A0U());
                }
            }
            this.A00.A0g(this.A00.A0O ? false : true);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
