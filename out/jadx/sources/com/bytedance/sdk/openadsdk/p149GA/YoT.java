package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.DSW;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.core.widget.YFl;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes.dex */
public class YoT extends DSW {
    public YoT(Context context) {
        this(context, null);
    }

    public YoT(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public YoT(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        YFl(context);
    }

    private void YFl(Context context) {
        setId(C6956GA.f67500pm);
        setVisibility(8);
        setBackgroundColor(Color.parseColor("#7f000000"));
        AlY alY = new AlY(getContext());
        alY.setId(C6956GA.JwO);
        alY.setScaleType(ImageView.ScaleType.CENTER_CROP);
        alY.setImageTintMode(PorterDuff.Mode.SRC_OVER);
        alY.setImageTintList(ColorStateList.valueOf(Color.parseColor("#7f000000")));
        alY.setBackgroundColor(Color.parseColor("#7f000000"));
        alY.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(alY);
        DSW dsw = new DSW(context);
        dsw.setId(C6956GA.wqc);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        dsw.setLayoutParams(layoutParams);
        addView(dsw);
        int iM60090tN = C6957GS.m60090tN(context, 44.0f);
        YFl yFl = new YFl(context);
        int i3 = C6956GA.f67466ZU;
        yFl.setId(i3);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iM60090tN, iM60090tN);
        layoutParams2.addRule(14);
        yFl.setLayoutParams(layoutParams2);
        yFl.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        dsw.addView(yFl);
        qsH qsh = new qsH(context);
        qsh.setId(C6956GA.BPI);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iM60090tN, iM60090tN);
        layoutParams3.addRule(8, i3);
        layoutParams3.addRule(19, i3);
        layoutParams3.addRule(5, i3);
        layoutParams3.addRule(7, i3);
        layoutParams3.addRule(18, i3);
        layoutParams3.addRule(6, i3);
        layoutParams3.addRule(14);
        qsh.setLayoutParams(layoutParams3);
        qsh.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_circle_solid_mian"));
        qsh.setGravity(17);
        qsh.setTextColor(-1);
        qsh.setTextSize(2, 19.0f);
        qsh.setTypeface(Typeface.defaultFromStyle(1));
        qsh.setVisibility(8);
        dsw.addView(qsh);
        qsH qsh2 = new qsH(context);
        int i4 = C6956GA.f67513zG;
        qsh2.setId(i4);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(3, i3);
        layoutParams4.addRule(14);
        layoutParams4.topMargin = C6957GS.m60090tN(context, 6.0f);
        qsh2.setLayoutParams(layoutParams4);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        qsh2.setEllipsize(truncateAt);
        qsh2.setMaxLines(1);
        qsh2.setTextColor(-1);
        qsh2.setTextSize(2, 12.0f);
        dsw.addView(qsh2);
        qsH qsh3 = new qsH(context);
        qsh3.setId(C6956GA.f67487ko);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 100.0f), C6957GS.m60090tN(context, 28.0f));
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, i4);
        layoutParams5.topMargin = C6957GS.m60090tN(context, 20.0f);
        qsh3.setLayoutParams(layoutParams5);
        qsh3.setMinWidth(C6957GS.m60090tN(context, 72.0f));
        qsh3.setMaxLines(1);
        qsh3.setEllipsize(truncateAt);
        qsh3.setTextColor(-1);
        qsh3.setTextSize(2, 14.0f);
        qsh3.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_ad_cover_btn_begin_bg"));
        qsh3.setGravity(17);
        int iM60090tN2 = C6957GS.m60090tN(context, 10.0f);
        int iM60090tN3 = C6957GS.m60090tN(context, 2.0f);
        qsh3.setPadding(iM60090tN2, iM60090tN3, iM60090tN2, iM60090tN3);
        qsh3.setVisibility(8);
        dsw.addView(qsh3);
    }
}
