package com.bytedance.sdk.openadsdk.core.qsH;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes9.dex */
public class rkt extends YFl {

    /* JADX INFO: renamed from: GA */
    private C6766qO f66912GA;
    private FrameLayout YFl;
    private FrameLayout pDU;

    public rkt(@NonNull Context context) {
        super(context);
        this.f66857Sg = context;
    }

    /* JADX INFO: renamed from: Sg */
    private void m59585Sg() {
        this.DSW = C6957GS.m60090tN(this.f66857Sg, this.f66912GA.getExpectExpressWidth());
        this.qsH = C6957GS.m60090tN(this.f66857Sg, this.f66912GA.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.DSW, this.qsH);
        }
        layoutParams.width = this.DSW;
        layoutParams.height = this.qsH;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        this.f66860tN.Cfr();
        m59586tN();
    }

    /* JADX INFO: renamed from: tN */
    private void m59586tN() {
        C6824tN c6824tN = new C6824tN(this.f66857Sg);
        this.YFl = c6824tN;
        addView(c6824tN, new FrameLayout.LayoutParams(-1, -1));
        C6824tN c6824tN2 = new C6824tN(this.f66857Sg);
        this.pDU = c6824tN2;
        this.YFl.addView(c6824tN2, new FrameLayout.LayoutParams(-1, -1));
        this.pDU.removeAllViews();
    }

    @Override // com.bytedance.sdk.openadsdk.core.qsH.YFl
    protected void YFl(View view, int i3, com.bytedance.sdk.openadsdk.core.model.pDU pdu) {
        C6766qO c6766qO = this.f66912GA;
        if (c6766qO != null) {
            c6766qO.YFl(view, i3, pdu);
        }
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, C6766qO c6766qO, ViewGroup viewGroup) {
        if (wwa == null) {
            return;
        }
        setBackgroundColor(-1);
        this.f66860tN = wwa;
        this.f66912GA = c6766qO;
        if (wwa.mo59283Uv() == 7) {
            this.f66861vc = "rewarded_video";
        } else {
            this.f66861vc = "fullscreen_interstitial_ad";
        }
        m59585Sg();
        this.f66912GA.addView(this, new ViewGroup.LayoutParams(-2, -2));
        int i3 = C6956GA.rnG;
        View viewFindViewById = viewGroup.findViewById(i3);
        if (viewFindViewById != null) {
            Object tag = viewFindViewById.getTag(i3);
            if (tag instanceof String) {
                String str = (String) tag;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                C6859tN.YFl().YFl(str, viewFindViewById);
            }
        }
    }

    public View getBackupContainerBackgroundView() {
        return this.YFl;
    }

    public FrameLayout getVideoContainer() {
        return this.pDU;
    }
}
