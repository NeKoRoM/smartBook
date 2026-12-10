package com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.YFl.vc */
/* JADX INFO: loaded from: classes11.dex */
public class ViewOnTouchListenerC6057vc implements View.OnTouchListener {

    /* JADX INFO: renamed from: tN */
    private static int f64399tN = 10;
    private boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private float f64400Sg;
    private float YFl;

    /* JADX INFO: renamed from: wN */
    private qsH f64401wN;

    public ViewOnTouchListenerC6057vc(qsH qsh) {
        this.f64401wN = qsh;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.YFl = motionEvent.getX();
            this.f64400Sg = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (Math.abs(x2 - this.YFl) >= f64399tN || Math.abs(y2 - this.f64400Sg) >= f64399tN) {
                    this.AlY = true;
                }
            } else if (action == 3) {
                this.AlY = false;
            }
        } else {
            if (this.AlY) {
                this.AlY = false;
                return false;
            }
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            if (Math.abs(x3 - this.YFl) >= f64399tN || Math.abs(y3 - this.f64400Sg) >= f64399tN) {
                this.AlY = false;
            } else {
                qsH qsh = this.f64401wN;
                if (qsh != null) {
                    qsh.YFl();
                }
            }
        }
        return true;
    }
}
