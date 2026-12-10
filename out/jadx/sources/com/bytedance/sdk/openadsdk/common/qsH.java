package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.p176wN.C6825vc;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes9.dex */
public class qsH extends RelativeLayout {
    public qsH(Context context) {
        super(context);
        YFl();
    }

    private void YFl() {
        setId(C6956GA.f67515zz);
        setBackgroundColor(-1);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, C6957GS.m60090tN(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        int i3 = C6956GA.Vmj;
        alY.setId(i3);
        alY.setClickable(true);
        alY.setFocusable(true);
        alY.setPadding(C6957GS.m60090tN(context, 12.0f), C6957GS.m60090tN(context, 14.0f), C6957GS.m60090tN(context, 12.0f), C6957GS.m60090tN(context, 14.0f));
        alY.setImageResource(C6133qO.AlY(context, "tt_ad_xmark"));
        addView(alY, new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 40.0f), C6957GS.m60090tN(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY2 = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        int i4 = C6956GA.f67438Bn;
        alY2.setId(i4);
        alY2.setPadding(C6957GS.m60090tN(context, 8.0f), C6957GS.m60090tN(context, 10.0f), C6957GS.m60090tN(context, 8.0f), C6957GS.m60090tN(context, 10.0f));
        alY2.setImageResource(C6133qO.AlY(context, "tt_ad_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 40.0f), C6957GS.m60090tN(context, 44.0f));
        layoutParams.addRule(11);
        addView(alY2, layoutParams);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        qsh.setId(C6956GA.f67482in);
        qsh.setSingleLine(true);
        qsh.setEllipsize(TextUtils.TruncateAt.END);
        qsh.setGravity(17);
        qsh.setTextColor(Color.parseColor("#222222"));
        qsh.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 191.0f), C6957GS.m60090tN(context, 24.0f));
        layoutParams2.addRule(15);
        layoutParams2.addRule(0, i4);
        layoutParams2.addRule(1, i3);
        int iM60090tN = C6957GS.m60090tN(context, 10.0f);
        layoutParams2.leftMargin = iM60090tN;
        layoutParams2.rightMargin = iM60090tN;
        addView(qsh, layoutParams2);
        C6825vc c6825vc = new C6825vc(context, null, R.style.Widget.ProgressBar.Horizontal);
        c6825vc.setId(C6956GA.uGS);
        c6825vc.setProgress(1);
        c6825vc.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_privacy_progress_style"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, C6957GS.m60090tN(context, 2.0f));
        layoutParams3.addRule(12);
        addView(c6825vc, layoutParams3);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, C6957GS.m60090tN(context, 0.5f));
        layoutParams4.addRule(12);
        addView(view, layoutParams4);
    }
}
