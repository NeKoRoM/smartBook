package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.GA.wN */
/* JADX INFO: loaded from: classes2.dex */
public class C6274wN extends AbstractC6271nc {
    private AlY DSW;
    private qsH qsH;

    public C6274wN(Context context) {
        this(context, null);
    }

    public C6274wN(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C6274wN(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    protected void YFl(Context context) {
        int iM60090tN = C6957GS.m60090tN(context, 6.0f);
        setPadding(iM60090tN, iM60090tN, iM60090tN, iM60090tN);
        C6824tN c6824tNM57979wN = m57979wN(context);
        this.YFl = c6824tNM57979wN;
        c6824tNM57979wN.setId(C6956GA.f67436Af);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        int iM60090tN2 = C6957GS.m60090tN(context, 26.0f);
        layoutParams.topMargin = iM60090tN2;
        this.YFl.setLayoutParams(layoutParams);
        addView(this.YFl);
        AlY alY = new AlY(context);
        this.DSW = alY;
        alY.setId(C6956GA.f67465ZS);
        this.DSW.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.topMargin = iM60090tN2;
        this.DSW.setLayoutParams(layoutParams2);
        addView(this.DSW);
        PAGLogoView pAGLogoViewQsH = qsH(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        int iM60090tN3 = C6957GS.m60090tN(context, 10.0f);
        layoutParams3.leftMargin = iM60090tN3;
        layoutParams3.topMargin = iM60090tN3;
        layoutParams3.bottomMargin = iM60090tN3;
        pAGLogoViewQsH.setLayoutParams(layoutParams3);
        addView(pAGLogoViewQsH);
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        c6826wN.setOrientation(0);
        c6826wN.setGravity(17);
        addView(c6826wN);
        qsH qsh = new qsH(context);
        this.qsH = qsh;
        qsh.setId(C6956GA.f67455PT);
        this.qsH.setEllipsize(TextUtils.TruncateAt.END);
        this.qsH.setMaxLines(1);
        this.qsH.setTextColor(-1);
        this.qsH.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        this.qsH.setLayoutParams(layoutParams4);
        c6826wN.addView(this.qsH);
    }

    public qsH getTtBuDescTV() {
        return this.qsH;
    }

    public AlY getTtBuImg() {
        return this.DSW;
    }
}
