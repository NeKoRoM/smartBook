package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.DSW;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes3.dex */
public class qsH extends AbstractC6271nc {
    public qsH(Context context) {
        this(context, null);
    }

    public qsH(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public qsH(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    protected com.bytedance.sdk.openadsdk.core.p176wN.qsH AlY(Context context) {
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qshAlY = super.AlY(context);
        qshAlY.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_download_corner_bg"));
        qshAlY.setTextSize(2, 15.0f);
        return qshAlY;
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    /* JADX INFO: renamed from: Sg */
    protected com.bytedance.sdk.openadsdk.core.p176wN.qsH mo57976Sg(Context context) {
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qshMo57976Sg = super.mo57976Sg(context);
        qshMo57976Sg.setGravity(16);
        qshMo57976Sg.setMaxWidth(C6957GS.m60090tN(context, 250.0f));
        qshMo57976Sg.setTextColor(-1);
        qshMo57976Sg.setTextSize(2, 17.0f);
        qshMo57976Sg.setText("APP NAME");
        return qshMo57976Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    protected void YFl(Context context) {
        int iM60090tN = C6957GS.m60090tN(context, 10.0f);
        int iM60090tN2 = C6957GS.m60090tN(context, 16.0f);
        int iM60090tN3 = C6957GS.m60090tN(context, 15.0f);
        int iM60090tN4 = C6957GS.m60090tN(context, 20.0f);
        DSW dsw = new DSW(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        dsw.setLayoutParams(layoutParams);
        addView(dsw);
        C6824tN c6824tNM57979wN = m57979wN(context);
        this.YFl = c6824tNM57979wN;
        c6824tNM57979wN.setId(C6956GA.f67436Af);
        this.YFl.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        dsw.addView(this.YFl);
        AlY alYM57978vc = m57978vc(context);
        this.f65223Sg = alYM57978vc;
        alYM57978vc.setId(C6956GA.f67511yn);
        this.f65223Sg.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        dsw.addView(this.f65223Sg);
        DSW dsw2 = new DSW(context);
        int i3 = C6956GA.Gnp;
        dsw2.setId(i3);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, C6957GS.m60090tN(context, 60.0f));
        layoutParams2.addRule(12);
        layoutParams2.rightMargin = iM60090tN3;
        layoutParams2.leftMargin = iM60090tN3;
        layoutParams2.bottomMargin = iM60090tN3;
        layoutParams2.setMarginEnd(iM60090tN3);
        layoutParams2.setMarginStart(iM60090tN3);
        dsw2.setBackgroundColor(Color.parseColor("#26000000"));
        dsw2.setLayoutParams(layoutParams2);
        dsw.addView(dsw2);
        C6839lG c6839lGDSW = DSW(context);
        this.f65224tN = c6839lGDSW;
        int i4 = C6956GA.f67496ni;
        c6839lGDSW.setId(i4);
        int iM60090tN5 = C6957GS.m60090tN(context, 50.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iM60090tN5, iM60090tN5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.f65224tN.setLayoutParams(layoutParams3);
        dsw2.addView(this.f65224tN);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qshMo57976Sg = mo57976Sg(context);
        this.AlY = qshMo57976Sg;
        qshMo57976Sg.setId(C6956GA.IXB);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.leftMargin = iM60090tN4;
        layoutParams4.setMarginStart(iM60090tN4);
        layoutParams4.addRule(1, i4);
        layoutParams4.addRule(17, i4);
        this.AlY.setLayoutParams(layoutParams4);
        dsw2.addView(this.AlY);
        com.bytedance.sdk.openadsdk.core.p176wN.qsH qshAlY = AlY(context);
        this.f65225vc = qshAlY;
        qshAlY.setId(C6956GA.Gmi);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 100.0f), C6957GS.m60090tN(context, 30.0f));
        layoutParams5.addRule(21);
        layoutParams5.addRule(11);
        layoutParams5.addRule(15);
        layoutParams5.rightMargin = iM60090tN;
        layoutParams5.setMarginEnd(iM60090tN);
        this.f65225vc.setLayoutParams(layoutParams5);
        dsw2.addView(this.f65225vc);
        View viewQsH = qsH(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(2, i3);
        layoutParams6.leftMargin = iM60090tN2;
        layoutParams6.bottomMargin = iM60090tN;
        viewQsH.setLayoutParams(layoutParams6);
        dsw.addView(viewQsH);
    }
}
