package com.bytedance.adsdk.ugeno.AlY.p098Sg;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.AlY.DSW;
import com.bytedance.adsdk.ugeno.DSW.C5843tN;
import com.bytedance.adsdk.ugeno.DSW.qsH;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.AlY.Sg.Sg */
/* JADX INFO: loaded from: classes12.dex */
public class C5832Sg extends YFl {
    private float NjR;
    private String YoT;

    /* JADX INFO: renamed from: eT */
    private int f63429eT;

    /* JADX INFO: renamed from: nc */
    private float f63430nc;

    public C5832Sg(Context context) {
        super(context);
        this.f63429eT = 0;
        this.YoT = "up";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    private boolean YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, MotionEvent motionEvent) {
        byte b3;
        DSW dsw;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.NjR = motionEvent.getX();
            this.f63430nc = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (this.f63429eT == 0 && (dsw = this.YFl) != null) {
                dsw.YFl(abstractViewOnTouchListenerC5858Sg, this.f63433vc, this.f63432tN.m56471Sg());
                return true;
            }
            int iM56481Sg = qsH.m56481Sg(this.qsH, x2 - this.NjR);
            int iM56481Sg2 = qsH.m56481Sg(this.qsH, y2 - this.f63430nc);
            switch (this.YoT) {
                case "up":
                    b3 = 0;
                    break;
                case "all":
                    b3 = 4;
                    break;
                case "down":
                    b3 = 1;
                    break;
                case "left":
                    b3 = 2;
                    break;
                case "right":
                    b3 = 3;
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 == 0) {
                iM56481Sg = -iM56481Sg2;
            } else if (b3 == 1) {
                iM56481Sg = iM56481Sg2;
            } else if (b3 == 2) {
                iM56481Sg = -iM56481Sg;
            } else if (b3 != 3) {
                iM56481Sg = (int) Math.abs(Math.sqrt(Math.pow(iM56481Sg, 2.0d) + Math.pow(iM56481Sg2, 2.0d)));
            }
            if (iM56481Sg < this.f63429eT) {
                return false;
            }
            DSW dsw2 = this.YFl;
            if (dsw2 != null) {
                this.NjR = 0.0f;
                this.f63430nc = 0.0f;
                dsw2.YFl(abstractViewOnTouchListenerC5858Sg, this.f63433vc, this.f63432tN.m56471Sg());
                return true;
            }
        }
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl
    public boolean YFl(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, String> map = this.f63434wN;
        if (map != null) {
            this.YoT = TextUtils.isEmpty(map.get("direction")) ? "all" : this.f63434wN.get("direction");
            this.f63429eT = C5843tN.YFl(this.f63434wN.get("distance"), 0);
        }
        return YFl(this.f63431Sg, (MotionEvent) objArr[0]);
    }
}
