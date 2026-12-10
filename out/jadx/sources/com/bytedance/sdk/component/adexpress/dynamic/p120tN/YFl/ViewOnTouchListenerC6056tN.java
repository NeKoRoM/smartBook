package com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.YFl.tN */
/* JADX INFO: loaded from: classes4.dex */
public class ViewOnTouchListenerC6056tN implements View.OnTouchListener {
    private float AlY;
    private int DSW;
    private boolean NjR;

    /* JADX INFO: renamed from: Sg */
    private float f64395Sg;
    private float YFl;
    private boolean qsH;

    /* JADX INFO: renamed from: tN */
    private float f64396tN;

    /* JADX INFO: renamed from: vc */
    private qsH f64397vc;

    /* JADX INFO: renamed from: wN */
    private boolean f64398wN;

    public ViewOnTouchListenerC6056tN(qsH qsh) {
        this(qsh, 5);
    }

    public ViewOnTouchListenerC6056tN(qsH qsh, int i3) {
        this.DSW = 5;
        this.qsH = true;
        this.f64397vc = qsh;
        if (i3 > 0) {
            this.DSW = i3;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        qsH qsh;
        qsH qsh2;
        qsH qsh3;
        if (this.NjR) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.YFl = motionEvent.getX();
            this.f64395Sg = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                this.AlY = motionEvent.getX();
                this.f64396tN = motionEvent.getY();
                if (Math.abs(this.AlY - this.YFl) > 10.0f) {
                    this.f64398wN = true;
                }
                if (Math.abs(this.AlY - this.YFl) > 8.0f || Math.abs(this.f64396tN - this.f64395Sg) > 8.0f) {
                    this.qsH = false;
                }
                int iM56895Sg = com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(AlY.YFl(), Math.abs(this.AlY - this.YFl));
                if (this.AlY > this.YFl && iM56895Sg > this.DSW && (qsh3 = this.f64397vc) != null) {
                    qsh3.YFl();
                    this.NjR = true;
                }
            }
        } else {
            if (!this.f64398wN && !this.qsH) {
                return false;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            int iM56895Sg2 = com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(AlY.YFl(), Math.abs(this.AlY - this.YFl));
            if (this.AlY > this.YFl && iM56895Sg2 > this.DSW && (qsh2 = this.f64397vc) != null) {
                qsh2.YFl();
                this.NjR = true;
            }
            float fAbs = Math.abs(x2 - this.YFl);
            float fAbs2 = Math.abs(y2 - this.f64395Sg);
            if ((fAbs < 8.0f || fAbs2 < 8.0f) && (qsh = this.f64397vc) != null) {
                qsh.mo57322Sg();
                this.NjR = true;
            }
        }
        return true;
    }
}
