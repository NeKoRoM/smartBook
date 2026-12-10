package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Q1 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8631Q1 implements View.OnClickListener {
    public final /* synthetic */ C7676A6 A00;

    public ViewOnClickListenerC8631Q1(C7676A6 c7676a6) {
        this.A00 = c7676a6;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A0K) {
                this.A00.A0L = true;
                this.A00.A0e(((C8055Ga) this.A00.A0T).A0G().toString());
                if (((AbstractC8883U6) this.A00).A05.A0U() >= 0) {
                    this.A00.A08.postDelayed(this.A00.A0j, ((AbstractC8883U6) this.A00).A05.A0U());
                }
            }
            this.A00.A0h(this.A00.A0K ? false : true);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
