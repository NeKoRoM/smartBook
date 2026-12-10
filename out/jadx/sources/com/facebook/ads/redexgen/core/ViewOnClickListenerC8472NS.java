package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NS */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8472NS implements View.OnClickListener {
    public final /* synthetic */ C72252W A00;
    public final /* synthetic */ C8462NI A01;
    public final /* synthetic */ C8941V2 A02;

    public ViewOnClickListenerC8472NS(C8941V2 c8941v2, C8462NI c8462ni, C72252W c72252w) {
        this.A02 = c8941v2;
        this.A01 = c8462ni;
        this.A00 = c72252w;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A01.A01();
            this.A02.A0B.ACt(this.A00);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
