package com.facebook.ads.redexgen.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.PP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC8593PP implements View.OnTouchListener {
    public final /* synthetic */ C7756BO A00;

    public ViewOnTouchListenerC8593PP(C7756BO c7756bo) {
        this.A00 = c7756bo;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.A00.A0E.dispatchTouchEvent(MotionEvent.obtain(motionEvent));
        return false;
    }
}
