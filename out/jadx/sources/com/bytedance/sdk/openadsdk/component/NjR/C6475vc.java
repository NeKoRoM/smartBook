package com.bytedance.sdk.openadsdk.component.NjR;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rkt;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.NjR.vc */
/* JADX INFO: loaded from: classes13.dex */
public class C6475vc extends AbstractC6474tN {

    /* JADX INFO: renamed from: GA */
    private final C6826wN f65683GA;
    private final rkt pDU;

    public C6475vc(Context context) {
        super(context);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#EDFCFF"), Color.parseColor("#FFF6FD")}));
        C6826wN c6826wN = new C6826wN(context);
        this.f65683GA = c6826wN;
        c6826wN.setId(520093758);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = C6957GS.m60090tN(context, 24.0f);
        layoutParams.topMargin = C6957GS.m60090tN(context, 56.0f);
        c6826wN.setLayoutParams(layoutParams);
        c6826wN.setClickable(false);
        c6826wN.setGravity(16);
        c6826wN.setOrientation(0);
        C6839lG c6839lG = new C6839lG(context);
        this.f65681vc = c6839lG;
        c6839lG.setId(520093759);
        this.f65681vc.setLayoutParams(new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 24.0f), C6957GS.m60090tN(context, 24.0f)));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.DSW = qsh;
        qsh.setId(520093761);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = C6957GS.m60090tN(context, 8.0f);
        this.DSW.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh2 = this.DSW;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qsh2.setEllipsize(truncateAt);
        this.DSW.setMaxLines(2);
        this.DSW.setTextColor(Color.parseColor("#161823"));
        this.DSW.setTextSize(12.0f);
        com.bytedance.sdk.openadsdk.core.p176wN.DSW dsw = new com.bytedance.sdk.openadsdk.core.p176wN.DSW(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 327.0f), -2);
        layoutParams3.addRule(13);
        layoutParams3.leftMargin = C6957GS.m60090tN(context, 24.0f);
        layoutParams3.rightMargin = C6957GS.m60090tN(context, 24.0f);
        dsw.setLayoutParams(layoutParams3);
        C6839lG c6839lG2 = new C6839lG(context);
        this.NjR = c6839lG2;
        int i3 = C6956GA.f67467Zu;
        c6839lG2.setId(i3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 80.0f), C6957GS.m60090tN(context, 80.0f));
        layoutParams4.addRule(14);
        this.NjR.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh3 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.f65679nc = qsh3;
        int i4 = C6956GA.f67469bg;
        qsh3.setId(i4);
        this.f65679nc.setTextSize(24.0f);
        this.f65679nc.setTextColor(Color.parseColor("#161823"));
        this.f65679nc.setGravity(17);
        this.f65679nc.setMaxLines(1);
        this.f65679nc.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, i3);
        layoutParams5.topMargin = C6957GS.m60090tN(context, 12.0f);
        layoutParams5.addRule(14);
        this.f65679nc.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh4 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.f65678eT = qsh4;
        int i5 = C6956GA.MJU;
        qsh4.setId(i5);
        this.f65678eT.setTextSize(16.0f);
        this.f65678eT.setTextColor(Color.parseColor("#80161823"));
        this.f65678eT.setGravity(17);
        this.f65678eT.setMaxLines(2);
        this.f65678eT.setEllipsize(truncateAt);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, i4);
        layoutParams6.topMargin = C6957GS.m60090tN(context, 4.0f);
        layoutParams6.addRule(14);
        this.f65678eT.setLayoutParams(layoutParams6);
        rkt rktVar = new rkt(context);
        this.pDU = rktVar;
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(14);
        layoutParams7.topMargin = C6957GS.m60090tN(context, 12.0f);
        rktVar.setLayoutParams(layoutParams7);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh5 = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        this.f65682wN = qsh5;
        qsh5.setId(520093717);
        this.f65682wN.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_reward_full_video_backup_btn_bg"));
        this.f65682wN.setEllipsize(truncateAt);
        this.f65682wN.setLines(1);
        this.f65682wN.setGravity(17);
        this.f65682wN.setTextColor(-1);
        this.f65682wN.setTextSize(16.0f);
        this.f65682wN.setTag("open_ad_click_button_tag");
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, C6957GS.m60090tN(context, 44.0f));
        layoutParams8.addRule(3, i5);
        layoutParams8.topMargin = C6957GS.m60090tN(context, 54.0f);
        layoutParams8.addRule(14);
        this.f65682wN.setLayoutParams(layoutParams8);
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        this.AlY = pAGLogoView;
        pAGLogoView.setId(520093757);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, C6957GS.m60090tN(context, 14.0f));
        layoutParams9.leftMargin = C6957GS.m60090tN(context, 16.0f);
        layoutParams9.bottomMargin = C6957GS.m60090tN(context, 24.0f);
        layoutParams9.addRule(12);
        this.AlY.setLayoutParams(layoutParams9);
        addView(this.qsH);
        c6826wN.addView(this.f65681vc);
        c6826wN.addView(this.DSW);
        addView(c6826wN);
        dsw.addView(this.NjR);
        dsw.addView(this.f65679nc);
        dsw.addView(this.f65678eT);
        dsw.addView(rktVar);
        dsw.addView(this.f65682wN);
        addView(dsw);
        addView(this.AlY);
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public com.bytedance.sdk.openadsdk.core.p176wN.AlY getAdIconView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public com.bytedance.sdk.openadsdk.core.p176wN.qsH getAdTitleTextView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public rkt getScoreBar() {
        return this.pDU;
    }

    @Override // com.bytedance.sdk.openadsdk.component.NjR.AbstractC6474tN
    public View getUserInfo() {
        return this.f65683GA;
    }
}
