package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8532OQ implements View.OnClickListener {
    public final /* synthetic */ C8534OS A00;

    public ViewOnClickListenerC8532OQ(C8534OS c8534os) {
        this.A00 = c8534os;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A04();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
