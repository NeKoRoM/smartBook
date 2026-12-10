package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes2.dex */
public class PAGLogoView extends LinearLayout {
    public PAGLogoView(Context context) {
        this(context, null);
    }

    public PAGLogoView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PAGLogoView(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        initView(context);
    }

    @RequiresApi
    public PAGLogoView(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        initView(context);
    }

    private void initView(Context context) {
        C6957GS.m60090tN(context, 1.0f);
        int iM60090tN = C6957GS.m60090tN(context, 2.0f);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alY = new com.bytedance.sdk.openadsdk.core.p176wN.AlY(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 14.0f), C6957GS.m60090tN(context, 6.0f));
        layoutParams.leftMargin = iM60090tN;
        alY.setLayoutParams(layoutParams);
        alY.setImageDrawable(C6133qO.m57505tN(context, "tt_ad_logo"));
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qsh = new com.bytedance.sdk.openadsdk.core.p176wN.qsH(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams2.leftMargin = iM60090tN;
        layoutParams2.rightMargin = iM60090tN;
        qsh.setLayoutParams(layoutParams2);
        qsh.setText(C6133qO.YFl(context, "tt_logo_en"));
        qsh.setTextSize(1, 8.0f);
        qsh.setGravity(17);
        qsh.setTextColor(Color.parseColor("#BFFFFFFF"));
        addView(alY);
        addView(qsh);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#26000000"));
        gradientDrawable.setCornerRadius(iM60090tN);
        setBackground(gradientDrawable);
        setGravity(16);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -2;
        layoutParams.height = C6957GS.m60090tN(getContext(), 12.0f);
        super.setLayoutParams(com.bytedance.sdk.openadsdk.core.p176wN.NjR.YFl(this, layoutParams));
    }
}
