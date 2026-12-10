package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.JG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnAttachStateChangeListenerC8217JG implements View.OnAttachStateChangeListener {
    public final /* synthetic */ EnumC8215JE A00;
    public final /* synthetic */ C8216JF A01;

    public ViewOnAttachStateChangeListenerC8217JG(C8216JF c8216jf, EnumC8215JE enumC8215JE) {
        this.A01 = c8216jf;
        this.A00 = enumC8215JE;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.A01.A04(this.A00, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
