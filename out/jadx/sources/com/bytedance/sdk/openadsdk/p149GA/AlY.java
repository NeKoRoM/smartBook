package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.p176wN.DSW;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes7.dex */
public class AlY extends AbstractC6271nc {
    public AlY(Context context) {
        this(context, null);
    }

    public AlY(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlY(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    protected void YFl(Context context) {
        int iM60090tN = C6957GS.m60090tN(context, 10.0f);
        C6826wN c6826wN = new C6826wN(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        c6826wN.setLayoutParams(layoutParams);
        layoutParams.gravity = 17;
        c6826wN.setOrientation(1);
        c6826wN.setPadding(iM60090tN, iM60090tN, iM60090tN, iM60090tN);
        addView(c6826wN);
        C6824tN c6824tN = new C6824tN(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 3.0f;
        c6824tN.setLayoutParams(layoutParams2);
        c6826wN.addView(c6824tN);
        C6824tN c6824tNM57979wN = m57979wN(context);
        this.YFl = c6824tNM57979wN;
        c6824tNM57979wN.setId(C6956GA.f67436Af);
        this.YFl.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        c6824tN.addView(this.YFl);
        com.bytedance.sdk.openadsdk.core.p176wN.AlY alYM57978vc = m57978vc(context);
        this.f65223Sg = alYM57978vc;
        alYM57978vc.setId(C6956GA.f67511yn);
        this.f65223Sg.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        c6824tN.addView(this.f65223Sg);
        PAGLogoView pAGLogoViewQsH = qsH(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        layoutParams3.leftMargin = iM60090tN;
        layoutParams3.topMargin = iM60090tN;
        layoutParams3.bottomMargin = iM60090tN;
        pAGLogoViewQsH.setLayoutParams(layoutParams3);
        c6824tN.addView(pAGLogoViewQsH);
        DSW dsw = new DSW(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 1.0f;
        dsw.setLayoutParams(layoutParams4);
        c6826wN.addView(dsw);
        C6839lG c6839lGDSW = DSW(context);
        this.f65224tN = c6839lGDSW;
        int i3 = C6956GA.f67496ni;
        c6839lGDSW.setId(i3);
        int iM60090tN2 = C6957GS.m60090tN(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iM60090tN2, iM60090tN2);
        layoutParams5.addRule(15);
        this.f65224tN.setLayoutParams(layoutParams5);
        dsw.addView(this.f65224tN);
        qsH qshMo57976Sg = mo57976Sg(context);
        this.AlY = qshMo57976Sg;
        qshMo57976Sg.setId(C6956GA.IXB);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(15);
        layoutParams6.leftMargin = iM60090tN;
        layoutParams6.setMarginStart(iM60090tN);
        layoutParams6.addRule(1, i3);
        layoutParams6.addRule(17, i3);
        this.AlY.setLayoutParams(layoutParams6);
        dsw.addView(this.AlY);
        qsH qshAlY = AlY(context);
        this.f65225vc = qshAlY;
        qshAlY.setId(C6956GA.Gmi);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 100.0f), C6957GS.m60090tN(context, 32.0f));
        layoutParams7.addRule(11);
        layoutParams7.addRule(21);
        layoutParams7.addRule(15);
        this.f65225vc.setLayoutParams(layoutParams7);
        dsw.addView(this.f65225vc);
    }
}
