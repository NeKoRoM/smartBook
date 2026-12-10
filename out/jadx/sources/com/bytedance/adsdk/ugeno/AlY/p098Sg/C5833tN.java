package com.bytedance.adsdk.ugeno.AlY.p098Sg;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.AlY.DSW;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.AlY.Sg.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C5833tN extends YFl {
    private float NjR;

    /* JADX INFO: renamed from: eT */
    private boolean f63435eT;

    /* JADX INFO: renamed from: nc */
    private float f63436nc;

    public C5833tN(Context context) {
        super(context);
    }

    public boolean YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.NjR = motionEvent.getRawX();
            this.f63436nc = motionEvent.getRawY();
        } else if (action != 1) {
            if (action == 2) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (Math.abs(rawX - this.NjR) >= 15.0f || Math.abs(rawY - this.f63436nc) >= 15.0f) {
                    this.f63435eT = true;
                }
            } else if (action == 3) {
                this.f63435eT = false;
            }
        } else {
            if (this.f63435eT) {
                this.f63435eT = false;
                this.NjR = 0.0f;
                this.f63436nc = 0.0f;
                return false;
            }
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            if (Math.abs(rawX2 - this.NjR) >= 15.0f || Math.abs(rawY2 - this.f63436nc) >= 15.0f) {
                this.f63435eT = false;
            } else {
                DSW dsw = this.YFl;
                if (dsw != null) {
                    dsw.YFl(abstractViewOnTouchListenerC5858Sg, this.f63433vc, this.f63432tN.m56471Sg());
                    this.NjR = 0.0f;
                    this.f63436nc = 0.0f;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl
    public boolean YFl(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        return YFl(this.f63431Sg, (MotionEvent) objArr[0]);
    }
}
