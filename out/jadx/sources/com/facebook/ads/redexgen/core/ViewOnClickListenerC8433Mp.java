package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mp */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8433Mp implements View.OnClickListener {
    public final /* synthetic */ C8949VA A00;

    public ViewOnClickListenerC8433Mp(C8949VA c8949va) {
        this.A00 = c8949va;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A0N.A04(EnumC8215JE.A07, null);
            this.A00.A0Q.A4P(this.A00.A0R.A7I());
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
