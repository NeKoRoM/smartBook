package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.GA.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C6272tN extends AbstractC6271nc {
    public C6272tN(Context context) {
        this(context, null);
    }

    public C6272tN(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C6272tN(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    /* JADX INFO: renamed from: Sg */
    protected qsH mo57976Sg(Context context) {
        qsH qshMo57976Sg = super.mo57976Sg(context);
        qshMo57976Sg.setTextColor(-1);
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
        layoutParams.weight = 337.0f;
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
        layoutParams3.weight = 263.0f;
        c6826wN2.setLayoutParams(layoutParams3);
        c6826wN2.setOrientation(1);
        c6826wN2.setGravity(81);
        int iM60090tN2 = C6957GS.m60090tN(context, 16.0f);
        c6826wN2.setPadding(iM60090tN2, iM60090tN2, iM60090tN2, iM60090tN2);
        c6826wN.addView(c6826wN2);
        C6839lG c6839lGDSW = DSW(context);
        this.f65224tN = c6839lGDSW;
        c6839lGDSW.setId(C6956GA.f67496ni);
        int iM60090tN3 = C6957GS.m60090tN(context, 45.0f);
        this.f65224tN.setLayoutParams(new LinearLayout.LayoutParams(iM60090tN3, iM60090tN3));
        c6826wN2.addView(this.f65224tN);
        qsH qshMo57976Sg = mo57976Sg(context);
        this.AlY = qshMo57976Sg;
        qshMo57976Sg.setId(C6956GA.IXB);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = C6957GS.m60090tN(context, 4.0f);
        this.AlY.setLayoutParams(layoutParams4);
        c6826wN2.addView(this.AlY);
        qsH qshMo57977tN = mo57977tN(context);
        this.f65226wN = qshMo57977tN;
        qshMo57977tN.setId(C6956GA.f67510xg);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = iM60090tN;
        layoutParams5.bottomMargin = C6957GS.m60090tN(context, 25.0f);
        this.f65226wN.setLayoutParams(layoutParams5);
        c6826wN2.addView(this.f65226wN);
        qsH qshAlY = AlY(context);
        this.f65225vc = qshAlY;
        qshAlY.setId(C6956GA.Gmi);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, C6957GS.m60090tN(context, 32.0f));
        layoutParams6.topMargin = iM60090tN2;
        this.f65225vc.setLayoutParams(layoutParams6);
        c6826wN2.addView(this.f65225vc);
    }
}
