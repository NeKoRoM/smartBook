package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.DSW;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.GA.EH */
/* JADX INFO: loaded from: classes.dex */
public class C6267EH extends DSW {
    public C6267EH(Context context) {
        this(context, null);
    }

    public C6267EH(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C6267EH(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        YFl(context);
    }

    private void YFl(Context context) {
        setId(C6956GA.f67483iv);
        setBackgroundColor(Color.parseColor("#00000000"));
        setGravity(16);
        setVisibility(8);
        qsH qsh = new qsH(context);
        int i3 = C6956GA.f67478hf;
        qsh.setId(i3);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        qsh.setLayoutParams(layoutParams);
        qsh.setIncludeFontPadding(false);
        qsh.setText(C6133qO.YFl(context, "tt_video_without_wifi_tips"));
        qsh.setTextColor(Color.parseColor("#cacaca"));
        qsh.setTextSize(2, 14.0f);
        addView(qsh);
        DSW dsw = new DSW(context);
        dsw.setId(C6956GA.Xrd);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(3, i3);
        layoutParams2.addRule(13);
        dsw.setLayoutParams(layoutParams2);
        addView(dsw);
        AlY alY = new AlY(context);
        alY.setId(C6956GA.f67486kU);
        int iM60090tN = C6957GS.m60090tN(context, 44.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iM60090tN, iM60090tN);
        layoutParams3.addRule(15);
        alY.setLayoutParams(layoutParams3);
        alY.setImageDrawable(C6133qO.m57505tN(context, "tt_new_play_video"));
        alY.setScaleType(ImageView.ScaleType.FIT_XY);
        dsw.addView(alY);
    }
}
