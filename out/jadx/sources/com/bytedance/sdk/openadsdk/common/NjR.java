package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes7.dex */
public class NjR extends RelativeLayout {
    public NjR(Context context) {
        super(context);
        YFl();
    }

    private void YFl() {
        Context context = getContext();
        int iM60090tN = C6957GS.m60090tN(context, 12.0f);
        setLayoutParams(new ViewGroup.LayoutParams(-1, C6957GS.m60090tN(context, 44.0f)));
        setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        alY.setId(520093720);
        alY.setClickable(true);
        alY.setFocusable(true);
        alY.setImageDrawable(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_leftbackicon_selector"));
        int iM60090tN2 = C6957GS.m60090tN(context, 24.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM60090tN2, iM60090tN2);
        layoutParams.leftMargin = iM60090tN;
        layoutParams.addRule(15);
        addView(alY, layoutParams);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY2 = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        alY2.setId(520093716);
        alY2.setClickable(true);
        alY2.setFocusable(true);
        alY2.setImageDrawable(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_titlebar_close_seletor"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iM60090tN2, iM60090tN2);
        layoutParams2.leftMargin = iM60090tN;
        layoutParams2.addRule(15);
        layoutParams2.addRule(1, 520093720);
        addView(alY2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY3 = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        int i3 = C6956GA.f67485kA;
        alY3.setId(i3);
        alY3.setImageDrawable(C6133qO.m57505tN(context, "tt_ad_feedback_new"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iM60090tN2, iM60090tN2);
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.rightMargin = iM60090tN;
        addView(alY3, layoutParams3);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh.setId(C6956GA.SVa);
        qsh.setSingleLine(true);
        qsh.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        qsh.setGravity(17);
        qsh.setTextColor(-16777216);
        qsh.setTextSize(1, 16.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 240.0f), -2);
        layoutParams4.addRule(15);
        layoutParams4.addRule(1, 520093716);
        layoutParams4.addRule(0, i3);
        int iM60090tN3 = C6957GS.m60090tN(context, 25.0f);
        layoutParams4.rightMargin = iM60090tN3;
        layoutParams4.leftMargin = iM60090tN3;
        addView(qsh, layoutParams4);
    }
}
