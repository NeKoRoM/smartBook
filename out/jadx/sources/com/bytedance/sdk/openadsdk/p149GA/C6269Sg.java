package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.p176wN.DSW;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.GA.Sg */
/* JADX INFO: loaded from: classes4.dex */
public class C6269Sg extends AbstractC6271nc {
    public C6269Sg(Context context) {
        this(context, null);
    }

    public C6269Sg(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C6269Sg(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    /* JADX INFO: renamed from: Sg */
    protected qsH mo57976Sg(Context context) {
        qsH qshMo57976Sg = super.mo57976Sg(context);
        qshMo57976Sg.setTextColor(-1);
        qshMo57976Sg.setTextSize(2, 13.0f);
        qshMo57976Sg.setText("Pangle");
        return qshMo57976Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    protected void YFl(Context context) {
        C6826wN c6826wN = new C6826wN(context);
        c6826wN.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        c6826wN.setOrientation(1);
        addView(c6826wN);
        C6824tN c6824tN = new C6824tN(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 2.0f;
        c6824tN.setLayoutParams(layoutParams);
        c6826wN.addView(c6824tN);
        C6824tN c6824tNM57979wN = m57979wN(context);
        this.YFl = c6824tNM57979wN;
        c6824tNM57979wN.setId(C6956GA.f67436Af);
        this.YFl.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        c6824tN.addView(this.YFl);
        AlY alYM57978vc = m57978vc(context);
        this.f65223Sg = alYM57978vc;
        alYM57978vc.setId(C6956GA.f67511yn);
        this.f65223Sg.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        c6824tN.addView(this.f65223Sg);
        PAGLogoView pAGLogoViewQsH = qsH(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 80;
        int iM60090tN = C6957GS.m60090tN(context, 10.0f);
        layoutParams2.leftMargin = iM60090tN;
        layoutParams2.topMargin = iM60090tN;
        layoutParams2.bottomMargin = iM60090tN;
        pAGLogoViewQsH.setLayoutParams(layoutParams2);
        c6824tN.addView(pAGLogoViewQsH);
        C6826wN c6826wN2 = new C6826wN(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 1.0f;
        c6826wN2.setLayoutParams(layoutParams3);
        c6826wN2.setOrientation(1);
        c6826wN2.setGravity(81);
        int iM60090tN2 = C6957GS.m60090tN(context, 16.0f);
        c6826wN2.setPadding(iM60090tN2, iM60090tN2, iM60090tN2, iM60090tN2);
        c6826wN.addView(c6826wN2);
        DSW dsw = new DSW(context);
        dsw.setId(C6956GA.ECi);
        dsw.setLayoutParams(new LinearLayout.LayoutParams(-2, C6957GS.m60090tN(context, 40.0f)));
        dsw.setGravity(17);
        c6826wN2.addView(dsw);
        C6839lG c6839lGDSW = DSW(context);
        this.f65224tN = c6839lGDSW;
        c6839lGDSW.setId(C6956GA.f67496ni);
        int iM60090tN3 = C6957GS.m60090tN(context, 35.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iM60090tN3, iM60090tN3);
        layoutParams4.addRule(20);
        layoutParams4.addRule(9);
        layoutParams4.addRule(15);
        this.f65224tN.setLayoutParams(layoutParams4);
        dsw.addView(this.f65224tN);
        qsH qshMo57976Sg = mo57976Sg(context);
        this.AlY = qshMo57976Sg;
        qshMo57976Sg.setId(C6956GA.IXB);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, iM60090tN * 2);
        int iM60090tN4 = C6957GS.m60090tN(context, 6.0f);
        layoutParams5.leftMargin = iM60090tN4;
        layoutParams5.setMarginStart(iM60090tN4);
        layoutParams5.addRule(1, this.f65224tN.getId());
        layoutParams5.addRule(17, this.f65224tN.getId());
        this.AlY.setLayoutParams(layoutParams5);
        dsw.addView(this.AlY);
        qsH qshMo57977tN = mo57977tN(context);
        this.f65226wN = qshMo57977tN;
        qshMo57977tN.setId(C6956GA.f67510xg);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, C6957GS.m60090tN(context, 20.0f));
        layoutParams6.addRule(3, this.AlY.getId());
        layoutParams6.addRule(8, this.f65224tN.getId());
        layoutParams6.addRule(17, this.f65224tN.getId());
        layoutParams6.addRule(1, this.f65224tN.getId());
        layoutParams6.leftMargin = iM60090tN4;
        layoutParams6.setMarginStart(iM60090tN4);
        this.f65226wN.setLayoutParams(layoutParams6);
        dsw.addView(this.f65226wN);
        qsH qshAlY = AlY(context);
        this.f65225vc = qshAlY;
        qshAlY.setId(C6956GA.Gmi);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, C6957GS.m60090tN(context, 22.0f));
        layoutParams7.topMargin = iM60090tN2;
        this.f65225vc.setLayoutParams(layoutParams7);
        c6826wN2.addView(this.f65225vc);
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    /* JADX INFO: renamed from: tN */
    protected qsH mo57977tN(Context context) {
        qsH qshMo57977tN = super.mo57977tN(context);
        qshMo57977tN.setTextColor(-1);
        return qshMo57977tN;
    }
}
