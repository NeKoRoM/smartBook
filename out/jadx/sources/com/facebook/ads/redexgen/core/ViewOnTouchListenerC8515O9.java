package com.facebook.ads.redexgen.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.O9 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC8515O9 implements View.OnTouchListener {
    public final /* synthetic */ ViewOnClickListenerC8516OA A00;

    public ViewOnTouchListenerC8515O9(ViewOnClickListenerC8516OA viewOnClickListenerC8516OA) {
        this.A00 = viewOnClickListenerC8516OA;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.A00.A00(motionEvent.getX(), motionEvent.getY());
            return false;
        }
        return false;
    }
}
