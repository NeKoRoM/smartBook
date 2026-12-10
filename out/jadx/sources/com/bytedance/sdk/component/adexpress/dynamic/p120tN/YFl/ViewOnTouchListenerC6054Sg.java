package com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.NjR;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.YFl.Sg */
/* JADX INFO: loaded from: classes11.dex */
public class ViewOnTouchListenerC6054Sg implements View.OnTouchListener {
    private boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private float f64381Sg;
    private float YFl;

    /* JADX INFO: renamed from: tN */
    private long f64382tN;

    /* JADX INFO: renamed from: vc */
    private qsH f64383vc;

    /* JADX INFO: renamed from: wN */
    private NjR f64384wN;

    public ViewOnTouchListenerC6054Sg(NjR njR, qsH qsh) {
        this.f64384wN = njR;
        this.f64383vc = qsh;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f64382tN = System.currentTimeMillis();
            this.YFl = motionEvent.getX();
            this.f64381Sg = motionEvent.getY();
            this.f64384wN.m57325wN();
        } else if (action != 1) {
            if (action == 2) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (Math.abs(x2 - this.YFl) >= com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(AlY.YFl(), 10.0f) || Math.abs(y2 - this.f64381Sg) >= com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(AlY.YFl(), 10.0f)) {
                    this.AlY = true;
                    this.f64384wN.m57324vc();
                }
            }
        } else {
            if (this.AlY) {
                return false;
            }
            if (System.currentTimeMillis() - this.f64382tN >= 1500) {
                qsH qsh = this.f64383vc;
                if (qsh != null) {
                    qsh.YFl();
                }
            } else {
                this.f64384wN.m57324vc();
            }
        }
        return true;
    }
}
