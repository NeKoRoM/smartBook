package com.bytedance.sdk.component.adexpress.dynamic.p120tN.YFl;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.p120tN.qsH;

/* JADX INFO: loaded from: classes.dex */
public class AlY implements View.OnTouchListener {
    private float AlY;
    private float DSW;
    private qsH NjR;

    /* JADX INFO: renamed from: Sg */
    private float f64369Sg;
    private float YFl;

    /* JADX INFO: renamed from: eT */
    private boolean f64370eT;

    /* JADX INFO: renamed from: nc */
    private int f64371nc;
    private boolean qsH;

    /* JADX INFO: renamed from: tN */
    private float f64372tN;

    /* JADX INFO: renamed from: vc */
    private float f64373vc;

    /* JADX INFO: renamed from: wN */
    private boolean f64374wN = true;

    public AlY(qsH qsh, int i3, boolean z2) {
        this.NjR = qsh;
        this.f64371nc = i3;
        this.f64370eT = z2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        qsH qsh;
        qsH qsh2;
        qsH qsh3;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.YFl = motionEvent.getX();
            this.f64369Sg = motionEvent.getY();
            this.f64373vc = motionEvent.getY();
            this.f64374wN = true;
        } else if (action != 1) {
            if (action == 2) {
                float y2 = motionEvent.getY();
                this.DSW = y2;
                if (Math.abs(y2 - this.f64373vc) > 10.0f) {
                    this.qsH = true;
                }
                this.AlY = motionEvent.getX();
                this.f64372tN = motionEvent.getY();
                if (Math.abs(this.AlY - this.YFl) > 8.0f || Math.abs(this.f64372tN - this.f64369Sg) > 8.0f) {
                    this.f64374wN = false;
                }
            }
        } else {
            if (!this.qsH && !this.f64374wN) {
                return false;
            }
            if (this.f64370eT || (qsh3 = this.NjR) == null) {
                int iM56895Sg = com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(com.bytedance.sdk.component.adexpress.AlY.YFl(), Math.abs(this.DSW - this.f64373vc));
                if (this.DSW - this.f64373vc < 0.0f && iM56895Sg > this.f64371nc && (qsh2 = this.NjR) != null) {
                    qsh2.YFl();
                } else if (this.f64374wN && (qsh = this.NjR) != null) {
                    qsh.YFl();
                }
            } else {
                qsh3.YFl();
            }
        }
        return true;
    }
}
