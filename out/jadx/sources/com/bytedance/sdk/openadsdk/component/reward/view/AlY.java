package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.common.C6453eT;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes13.dex */
public class AlY {
    /* JADX INFO: renamed from: Sg */
    public static void m58561Sg(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        View c6573tN = new C6573tN(context);
        c6573tN.setId(C6956GA.YoT);
        c6573tN.setVisibility(8);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        frameLayout.addView(c6573tN, layoutParams);
        View c6826wN = new C6826wN(context);
        c6826wN.setId(C6956GA.f67442GA);
        c6826wN.setVisibility(8);
        frameLayout.addView(c6826wN, new FrameLayout.LayoutParams(-1, -1));
        View alY = new com.bytedance.sdk.component.NjR.AlY(context, true);
        alY.setLayerType(2, null);
        alY.setVisibility(4);
        alY.setId(C6956GA.pDU);
        frameLayout.addView(alY, new FrameLayout.LayoutParams(-1, -1));
        View frameLayout2 = new FrameLayout(context);
        frameLayout2.setId(C6956GA.f67440EH);
        frameLayout2.setVisibility(4);
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        View alY2 = new com.bytedance.sdk.component.NjR.AlY(context, true);
        alY2.setVisibility(8);
        alY2.setId(C6956GA.rkt);
        frameLayout.addView(alY2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(new RFEndCardBackUpLayout(context), new FrameLayout.LayoutParams(-1, -1));
    }

    public static void YFl(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.p176wN.DSW dsw = new com.bytedance.sdk.openadsdk.core.p176wN.DSW(context);
        dsw.setId(C6956GA.f67468bZ);
        dsw.setBackgroundColor(Color.parseColor("#F8F8F8"));
        frameLayout.addView(dsw, new FrameLayout.LayoutParams(-1, -1));
        View c6453eT = new C6453eT(context);
        c6453eT.setId(C6956GA.UZM);
        dsw.addView(c6453eT, new RelativeLayout.LayoutParams(-1, -1));
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setId(C6956GA.f67463YI);
        c6826wN.setOrientation(1);
        c6826wN.setVisibility(8);
        c6826wN.setGravity(1);
        c6826wN.setId(C6956GA.f67443GS);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        dsw.addView(c6826wN, layoutParams);
        C6839lG c6839lG = new C6839lG(context);
        c6839lG.setId(C6956GA.dXO);
        c6826wN.addView(c6839lG, new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 80.0f), C6957GS.m60090tN(context, 80.0f)));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh.setId(C6956GA.Cfr);
        qsh.setTextColor(Color.parseColor("#161823"));
        qsh.setTextSize(2, 24.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = C6957GS.m60090tN(context, 12.0f);
        c6826wN.addView(qsh, layoutParams2);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh2 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh2.setId(C6956GA.f67477hQ);
        qsh2.setGravity(17);
        qsh2.setTextColor(Color.parseColor("#80161823"));
        qsh2.setTextSize(2, 16.0f);
        qsh2.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        int iM60090tN = C6957GS.m60090tN(context, 60.0f);
        layoutParams3.leftMargin = iM60090tN;
        layoutParams3.rightMargin = iM60090tN;
        layoutParams3.setMarginStart(iM60090tN);
        layoutParams3.setMarginEnd(layoutParams3.rightMargin);
        layoutParams3.topMargin = C6957GS.m60090tN(context, 8.0f);
        c6826wN.addView(qsh2, layoutParams3);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh3 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh3.setId(C6956GA.f67501pq);
        qsh3.setGravity(17);
        qsh3.setTextColor(-1);
        qsh3.setText(C6133qO.YFl(context, "tt_video_mobile_go_detail"));
        qsh3.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 255.0f), C6957GS.m60090tN(context, 44.0f));
        layoutParams4.topMargin = C6957GS.m60090tN(context, 32.0f);
        c6826wN.addView(qsh3, layoutParams4);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh4 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh4.setId(C6956GA.f67444Ga);
        qsh4.setGravity(17);
        qsh4.setTextColor(-16777216);
        qsh4.setText("Sorry,this AD fails to load...");
        qsh4.setVisibility(8);
        qsh4.setGravity(1);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(13);
        dsw.addView(qsh4, layoutParams5);
        View pAGLogoView = new PAGLogoView(context);
        pAGLogoView.setId(C6956GA.f67494mn);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, C6957GS.m60090tN(context, 14.0f));
        layoutParams6.addRule(12);
        int iM60090tN2 = C6957GS.m60090tN(context, 16.0f);
        layoutParams6.leftMargin = iM60090tN2;
        layoutParams6.setMarginStart(iM60090tN2);
        layoutParams6.bottomMargin = C6957GS.m60090tN(context, 20.0f);
        dsw.addView(pAGLogoView, layoutParams6);
    }
}
