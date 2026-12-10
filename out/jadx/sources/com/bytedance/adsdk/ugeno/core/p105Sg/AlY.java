package com.bytedance.adsdk.ugeno.core.p105Sg;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.DSW.qsH;
import com.bytedance.adsdk.ugeno.core.C5879nc;
import com.bytedance.adsdk.ugeno.core.YoT;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes5.dex */
public class AlY {
    private C5879nc AlY;
    private Context DSW;
    private boolean qsH;

    /* JADX INFO: renamed from: vc */
    private String f63625vc;

    /* JADX INFO: renamed from: wN */
    private C5879nc f63626wN;
    private float YFl = Float.MIN_VALUE;

    /* JADX INFO: renamed from: Sg */
    private float f63623Sg = Float.MIN_VALUE;

    /* JADX INFO: renamed from: tN */
    private int f63624tN = 0;

    public AlY(Context context, C5879nc c5879nc, C5879nc c5879nc2, boolean z2) {
        this.DSW = context;
        this.AlY = c5879nc;
        this.f63626wN = c5879nc2;
        this.qsH = z2;
        m56574Sg();
    }

    public AlY(Context context, C5879nc c5879nc, boolean z2) {
        this.DSW = context;
        this.AlY = c5879nc;
        this.qsH = z2;
        m56574Sg();
    }

    /* JADX INFO: renamed from: Sg */
    private void m56574Sg() {
        C5879nc c5879nc = this.AlY;
        if (c5879nc == null) {
            return;
        }
        this.f63624tN = c5879nc.m56597tN().optInt("slideThreshold");
        this.f63625vc = this.AlY.m56597tN().optString("slideDirection");
    }

    public void YFl() {
        this.YFl = Float.MIN_VALUE;
        this.f63623Sg = Float.MIN_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
    public boolean YFl(YoT yoT, AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, MotionEvent motionEvent) {
        float x2;
        float y2;
        int iM56481Sg;
        int iM56481Sg2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.YFl = motionEvent.getX();
            this.f63623Sg = motionEvent.getY();
        } else if (action == 1) {
            x2 = motionEvent.getX();
            y2 = motionEvent.getY();
            if (!this.qsH && Math.abs(x2 - this.YFl) <= 10.0f && Math.abs(y2 - this.f63623Sg) <= 10.0f && yoT != null) {
                YFl();
                yoT.YFl(this.f63626wN, abstractViewOnTouchListenerC5858Sg, abstractViewOnTouchListenerC5858Sg);
                return true;
            }
            if (this.f63624tN != 0 && yoT != null) {
                YFl();
                yoT.YFl(this.AlY, abstractViewOnTouchListenerC5858Sg, abstractViewOnTouchListenerC5858Sg);
                return true;
            }
            iM56481Sg = qsH.m56481Sg(this.DSW, x2 - this.YFl);
            iM56481Sg2 = qsH.m56481Sg(this.DSW, y2 - this.f63623Sg);
            if (TextUtils.equals(this.f63625vc, "up")) {
                iM56481Sg = -iM56481Sg2;
            } else if (!TextUtils.equals(this.f63625vc, "down")) {
                iM56481Sg = iM56481Sg2;
            } else if (TextUtils.equals(this.f63625vc, TtmlNode.LEFT)) {
                iM56481Sg = -iM56481Sg;
            } else if (!TextUtils.equals(this.f63625vc, TtmlNode.RIGHT)) {
                iM56481Sg = (int) Math.abs(Math.sqrt(Math.pow(iM56481Sg, 2.0d) + Math.pow(iM56481Sg2, 2.0d)));
            }
            if (iM56481Sg >= this.f63624tN) {
                YFl();
                return false;
            }
            if (yoT != null) {
                YFl();
                yoT.YFl(this.AlY, abstractViewOnTouchListenerC5858Sg, abstractViewOnTouchListenerC5858Sg);
                return true;
            }
            YFl();
        } else if (action == 3) {
            if (this.YFl == Float.MIN_VALUE || this.f63623Sg == Float.MIN_VALUE) {
                return false;
            }
            x2 = motionEvent.getX();
            y2 = motionEvent.getY();
            if (!this.qsH) {
            }
            if (this.f63624tN != 0) {
            }
            iM56481Sg = qsH.m56481Sg(this.DSW, x2 - this.YFl);
            iM56481Sg2 = qsH.m56481Sg(this.DSW, y2 - this.f63623Sg);
            if (TextUtils.equals(this.f63625vc, "up")) {
                iM56481Sg = -iM56481Sg2;
            } else if (!TextUtils.equals(this.f63625vc, "down")) {
                iM56481Sg = iM56481Sg2;
            } else if (TextUtils.equals(this.f63625vc, TtmlNode.LEFT)) {
                iM56481Sg = -iM56481Sg;
            } else if (!TextUtils.equals(this.f63625vc, TtmlNode.RIGHT)) {
                iM56481Sg = (int) Math.abs(Math.sqrt(Math.pow(iM56481Sg, 2.0d) + Math.pow(iM56481Sg2, 2.0d)));
            }
            if (iM56481Sg >= this.f63624tN) {
                YFl();
                return false;
            }
            if (yoT != null) {
                YFl();
                yoT.YFl(this.AlY, abstractViewOnTouchListenerC5858Sg, abstractViewOnTouchListenerC5858Sg);
                return true;
            }
            YFl();
        }
        return true;
    }
}
