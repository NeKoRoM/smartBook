package com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.YFl.wN */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnTouchListenerC6058wN implements View.OnTouchListener {
    private qsH AlY;

    /* JADX INFO: renamed from: Sg */
    private float f64402Sg;
    private float YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f64403tN;

    /* JADX INFO: renamed from: wN */
    private int f64404wN;

    public ViewOnTouchListenerC6058wN(qsH qsh, int i3) {
        this.AlY = qsh;
        this.f64404wN = i3;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        qsH qsh;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.YFl = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float y2 = motionEvent.getY();
                this.f64402Sg = y2;
                if (Math.abs(y2 - this.YFl) > 10.0f) {
                    this.f64403tN = true;
                }
            }
        } else {
            if (!this.f64403tN) {
                return false;
            }
            int iM56895Sg = com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(AlY.YFl(), Math.abs(this.f64402Sg - this.YFl));
            if (this.f64402Sg - this.YFl < 0.0f && iM56895Sg > this.f64404wN && (qsh = this.AlY) != null) {
                qsh.YFl();
                this.YFl = 0.0f;
                this.f64402Sg = 0.0f;
                this.f64403tN = false;
            }
        }
        return true;
    }
}
