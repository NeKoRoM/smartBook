package com.facebook.ads.redexgen.core;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.QU */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC8660QU implements View.OnTouchListener {
    public final /* synthetic */ C8661QV A00;

    public ViewOnTouchListenerC8660QU(C8661QV c8661qv) {
        this.A00 = c8661qv;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.A00.A01 = System.currentTimeMillis();
            C8661QV.A00(this.A00);
            this.A00.A06.AAK(this.A00.A03.A1U(), new C8514O8().A03(this.A00.getViewabilityChecker()).A02(this.A00.getTouchDataRecorder()).A05());
            return false;
        }
        return false;
    }
}
