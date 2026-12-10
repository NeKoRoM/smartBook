package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.core.p176wN.DSW;
import com.bytedance.sdk.openadsdk.core.p176wN.qsH;
import com.bytedance.sdk.openadsdk.core.widget.C6839lG;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.GA.vc */
/* JADX INFO: loaded from: classes13.dex */
public class C6273vc extends AbstractC6271nc {
    public C6273vc(Context context) {
        this(context, null);
    }

    public C6273vc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C6273vc(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    protected qsH AlY(Context context) {
        qsH qshAlY = super.AlY(context);
        qshAlY.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_download_corner_bg"));
        qshAlY.setTextSize(2, 8.0f);
        return qshAlY;
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    /* JADX INFO: renamed from: Sg */
    protected qsH mo57976Sg(Context context) {
        qsH qshMo57976Sg = super.mo57976Sg(context);
        qshMo57976Sg.setGravity(16);
        qshMo57976Sg.setMaxWidth(C6957GS.m60090tN(context, 53.0f));
        qshMo57976Sg.setTextColor(-1);
        qshMo57976Sg.setTextSize(2, 10.0f);
        return qshMo57976Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    protected void YFl(Context context) {
        int iM60090tN = C6957GS.m60090tN(context, 10.0f);
        int iM60090tN2 = C6957GS.m60090tN(context, 5.0f);
        int iM60090tN3 = C6957GS.m60090tN(context, 6.0f);
        int iM60090tN4 = C6957GS.m60090tN(context, 16.0f);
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
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, C6957GS.m60090tN(context, 48.0f));
        layoutParams2.setMargins(iM60090tN2, iM60090tN2, iM60090tN2, iM60090tN2);
        layoutParams2.addRule(12);
        dsw2.setBackgroundColor(Color.parseColor("#26000000"));
        dsw2.setGravity(16);
        dsw2.setLayoutParams(layoutParams2);
        dsw.addView(dsw2);
        C6839lG c6839lGDSW = DSW(context);
        this.f65224tN = c6839lGDSW;
        int i4 = C6956GA.f67496ni;
        c6839lGDSW.setId(i4);
        int iM60090tN5 = C6957GS.m60090tN(context, 25.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iM60090tN5, iM60090tN5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        this.f65224tN.setLayoutParams(layoutParams3);
        dsw2.addView(this.f65224tN);
        C6826wN c6826wN = new C6826wN(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(17, i4);
        layoutParams4.addRule(1, i4);
        c6826wN.setLayoutParams(layoutParams4);
        c6826wN.setGravity(16);
        c6826wN.setOrientation(1);
        dsw2.addView(c6826wN);
        qsH qshMo57976Sg = mo57976Sg(context);
        this.AlY = qshMo57976Sg;
        qshMo57976Sg.setId(C6956GA.IXB);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = iM60090tN3;
        layoutParams5.setMarginStart(iM60090tN3);
        this.AlY.setLayoutParams(layoutParams5);
        c6826wN.addView(this.AlY);
        qsH qshMo57977tN = mo57977tN(context);
        this.f65226wN = qshMo57977tN;
        qshMo57977tN.setId(C6956GA.f67510xg);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = iM60090tN3;
        layoutParams6.setMarginStart(iM60090tN3);
        this.f65226wN.setLayoutParams(layoutParams6);
        c6826wN.addView(this.f65226wN);
        qsH qshAlY = AlY(context);
        this.f65225vc = qshAlY;
        qshAlY.setId(C6956GA.Gmi);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(21);
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        this.f65225vc.setLayoutParams(layoutParams7);
        int iM60090tN6 = C6957GS.m60090tN(context, 4.0f);
        this.f65225vc.setPadding(iM60090tN6, iM60090tN6, iM60090tN6, iM60090tN6);
        dsw2.addView(this.f65225vc);
        View viewQsH = qsH(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, i3);
        layoutParams8.leftMargin = iM60090tN4;
        layoutParams8.bottomMargin = iM60090tN;
        viewQsH.setLayoutParams(layoutParams8);
        dsw.addView(viewQsH);
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    /* JADX INFO: renamed from: tN */
    protected qsH mo57977tN(Context context) {
        qsH qshMo57977tN = super.mo57977tN(context);
        qshMo57977tN.setGravity(16);
        qshMo57977tN.setMaxWidth(C6957GS.m60090tN(context, 53.0f));
        qshMo57977tN.setTextColor(-1);
        qshMo57977tN.setTextSize(2, 8.0f);
        return qshMo57977tN;
    }
}
