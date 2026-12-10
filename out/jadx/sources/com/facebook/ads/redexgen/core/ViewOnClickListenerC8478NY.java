package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8478NY implements View.OnClickListener {
    public final /* synthetic */ C8462NI A00;
    public final /* synthetic */ C8940V1 A01;

    public ViewOnClickListenerC8478NY(C8940V1 c8940v1, C8462NI c8462ni) {
        this.A01 = c8940v1;
        this.A00 = c8462ni;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0B.ACj(EnumC72232U.A04);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
