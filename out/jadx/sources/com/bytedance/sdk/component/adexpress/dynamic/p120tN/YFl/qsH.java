package com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.AlY;

/* JADX INFO: loaded from: classes9.dex */
public class qsH implements View.OnTouchListener {
    private float AlY;
    private float DSW;

    /* JADX INFO: renamed from: Sg */
    private final boolean f64391Sg;
    private final com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH YFl;

    /* JADX INFO: renamed from: tN */
    private final int f64392tN = 10;

    /* JADX INFO: renamed from: vc */
    private float f64393vc;

    /* JADX INFO: renamed from: wN */
    private float f64394wN;

    public qsH(com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH qsh, boolean z2) {
        this.YFl = qsh;
        this.f64391Sg = z2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH qsh;
        com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH qsh2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.AlY = motionEvent.getX();
            this.f64394wN = motionEvent.getY();
            new StringBuilder(", mStartY: ").append(this.f64394wN);
        } else if (action == 1) {
            this.f64393vc = motionEvent.getX();
            this.DSW = motionEvent.getY();
            new StringBuilder(", mEndY: ").append(this.DSW);
            if (this.f64391Sg || (qsh2 = this.YFl) == null) {
                float f3 = this.f64393vc - this.AlY;
                float f4 = this.DSW - this.f64394wN;
                if (com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(AlY.YFl(), Math.abs((float) Math.sqrt((f3 * f3) + (f4 * f4)))) > 10.0f && (qsh = this.YFl) != null) {
                    qsh.YFl();
                }
            } else {
                qsh2.YFl();
            }
        }
        return true;
    }
}
