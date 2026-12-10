package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6825vc;
import com.bytedance.sdk.openadsdk.core.p176wN.DSW;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.qsH;

/* JADX INFO: loaded from: classes12.dex */
public class pDU extends DSW {
    public pDU(Context context) {
        this(context, null);
    }

    public pDU(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public pDU(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        YFl(context);
    }

    private void YFl(Context context) {
        setBackgroundColor(Color.parseColor("#000000"));
        setId(520093726);
        int iM60090tN = C6957GS.m60090tN(context, 60.0f);
        C6824tN c6824tN = new C6824tN(context);
        c6824tN.setId(C6956GA.f67503qf);
        c6824tN.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        c6824tN.setBackgroundColor(0);
        addView(c6824tN);
        AlY alY = new AlY(context);
        alY.setId(C6956GA.HVP);
        alY.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        alY.setScaleType(ImageView.ScaleType.CENTER_CROP);
        c6824tN.addView(alY);
        C6825vc c6825vc = new C6825vc(context);
        c6825vc.setId(C6956GA.f67476ep);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM60090tN, iM60090tN);
        layoutParams.gravity = 17;
        c6825vc.setLayoutParams(layoutParams);
        c6825vc.setIndeterminateDrawable(qsH.YFl(context, "tt_video_loading_progress_bar"));
        c6824tN.addView(c6825vc);
        AlY alY2 = new AlY(context);
        alY2.setId(C6956GA.f67451Lx);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        alY2.setLayoutParams(layoutParams2);
        alY2.setScaleType(ImageView.ScaleType.CENTER);
        alY2.setImageDrawable(qsH.YFl(context, "tt_play_movebar_textpage"));
        alY2.setVisibility(8);
        addView(alY2);
        View yoT = new YoT(context);
        yoT.setId(C6956GA.f67500pm);
        yoT.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(yoT);
    }
}
