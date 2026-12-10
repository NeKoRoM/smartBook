package com.bytedance.adsdk.ugeno.core.p105Sg;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.core.C5879nc;
import com.bytedance.adsdk.ugeno.core.YoT;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.Sg.Sg */
/* JADX INFO: loaded from: classes.dex */
public class C5873Sg {
    private Context AlY;

    /* JADX INFO: renamed from: Sg */
    private float f63627Sg;
    private float YFl;

    /* JADX INFO: renamed from: tN */
    private C5879nc f63628tN;

    /* JADX INFO: renamed from: wN */
    private boolean f63629wN;

    public C5873Sg(Context context, C5879nc c5879nc) {
        this.AlY = context;
        this.f63628tN = c5879nc;
    }

    public boolean YFl(YoT yoT, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.YFl = motionEvent.getX();
            this.f63627Sg = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (Math.abs(x2 - this.YFl) >= 15.0f || Math.abs(y2 - this.f63627Sg) >= 15.0f) {
                    this.f63629wN = true;
                }
            } else if (action == 3) {
                this.f63629wN = false;
            }
        } else {
            if (this.f63629wN) {
                this.f63629wN = false;
                return false;
            }
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            if (Math.abs(x3 - this.YFl) >= 15.0f || Math.abs(y3 - this.f63627Sg) >= 15.0f) {
                this.f63629wN = false;
            } else if (yoT != null) {
                yoT.YFl(this.f63628tN, abstractViewOnTouchListenerC5858Sg, abstractViewOnTouchListenerC5858Sg);
                return true;
            }
        }
        return true;
    }
}
