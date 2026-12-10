package com.bytedance.sdk.openadsdk.component.NjR;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes13.dex */
public class DSW extends com.bytedance.sdk.openadsdk.core.p176wN.DSW {

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.sdk.openadsdk.core.p176wN.AlY f65671Sg;
    private final com.bytedance.sdk.openadsdk.core.p176wN.AlY YFl;

    public DSW(@NonNull Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        C6957GS.m60090tN(context, 12.0f);
        int iM60090tN = C6957GS.m60090tN(context, 16.0f);
        int iM60090tN2 = C6957GS.m60090tN(context, 20.0f);
        C6957GS.m60090tN(context, 24.0f);
        int iM60090tN3 = C6957GS.m60090tN(context, 28.0f);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        this.YFl = alY;
        alY.setId(520093713);
        int iM60090tN4 = C6957GS.m60090tN(getContext(), 5.0f);
        alY.setPadding(iM60090tN4, iM60090tN4, iM60090tN4, iM60090tN4);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        alY.setScaleType(scaleType);
        alY.setBackground(com.bytedance.sdk.openadsdk.core.widget.AlY.YFl());
        alY.setImageResource(C6133qO.AlY(C6707lG.YFl(), "tt_reward_full_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM60090tN3, iM60090tN3);
        layoutParams.topMargin = iM60090tN2;
        layoutParams.leftMargin = iM60090tN;
        layoutParams.setMarginStart(iM60090tN);
        alY.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY2 = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        this.f65671Sg = alY2;
        alY2.setId(520093714);
        alY2.setPadding(iM60090tN4, iM60090tN4, iM60090tN4, iM60090tN4);
        alY2.setScaleType(scaleType);
        alY2.setBackground(com.bytedance.sdk.openadsdk.core.widget.AlY.YFl());
        alY2.setImageResource(C6133qO.AlY(C6707lG.YFl(), "tt_close_btn"));
        if (alY2.getDrawable() != null) {
            alY2.getDrawable().setAutoMirrored(true);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iM60090tN3, iM60090tN3);
        layoutParams2.topMargin = iM60090tN2;
        layoutParams2.rightMargin = iM60090tN;
        layoutParams2.setMarginEnd(iM60090tN);
        layoutParams2.addRule(11);
        layoutParams2.addRule(21);
        alY2.setLayoutParams(layoutParams2);
        addView(alY);
        addView(alY2);
    }

    public View getTopDislike() {
        return this.YFl;
    }

    public com.bytedance.sdk.openadsdk.core.p176wN.AlY getTopSkip() {
        return this.f65671Sg;
    }
}
