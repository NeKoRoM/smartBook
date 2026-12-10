package com.facebook.ads.redexgen.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qj */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC8675Qj implements View.OnTouchListener {
    public final /* synthetic */ C8822T7 A00;

    public ViewOnTouchListenerC8675Qj(C8822T7 c8822t7) {
        this.A00 = c8822t7;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.A00.A0B.A02(new C8690Qy(view, motionEvent));
        return false;
    }
}
