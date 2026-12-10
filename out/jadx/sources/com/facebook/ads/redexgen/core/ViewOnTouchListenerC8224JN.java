package com.facebook.ads.redexgen.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.JN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC8224JN implements View.OnTouchListener {
    public final /* synthetic */ C9019WJ A00;
    public final /* synthetic */ boolean A01;

    public ViewOnTouchListenerC8224JN(C9019WJ c9019wj, boolean z2) {
        this.A00 = c9019wj;
        this.A01 = z2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.A01) {
            return false;
        }
        return true;
    }
}
