package com.bytedance.sdk.openadsdk.p149GA;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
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

/* JADX INFO: loaded from: classes7.dex */
public class NjR extends AbstractC6271nc {
    public NjR(Context context) {
        this(context, null);
    }

    public NjR(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NjR(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    protected qsH AlY(Context context) {
        qsH qshAlY = super.AlY(context);
        qshAlY.setBackground(com.bytedance.sdk.openadsdk.utils.qsH.YFl(context, "tt_download_corner_bg"));
        qshAlY.setTextSize(2, 14.0f);
        return qshAlY;
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    /* JADX INFO: renamed from: Sg */
    protected qsH mo57976Sg(Context context) {
        qsH qsh = new qsH(context);
        qsh.setEllipsize(TextUtils.TruncateAt.END);
        qsh.setGravity(16);
        qsh.setMaxWidth(C6957GS.m60090tN(context, 153.0f));
        qsh.setSingleLine();
        qsh.setText("Pangle");
        qsh.setTextColor(-1);
        qsh.setTextSize(2, 14.0f);
        return qsh;
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    protected void YFl(Context context) {
        int iM60090tN = C6957GS.m60090tN(context, 10.0f);
        int iM60090tN2 = C6957GS.m60090tN(context, 6.0f);
        int iM60090tN3 = C6957GS.m60090tN(context, 16.0f);
        int iM60090tN4 = C6957GS.m60090tN(context, 15.0f);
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
        layoutParams2.addRule(12);
        dsw2.setLayoutParams(layoutParams2);
        dsw2.setBackgroundColor(Color.parseColor("#26000000"));
        dsw2.setGravity(16);
        dsw2.setPadding(iM60090tN4, 0, 0, 0);
        dsw.addView(dsw2);
        C6839lG c6839lGDSW = DSW(context);
        this.f65224tN = c6839lGDSW;
        int i4 = C6956GA.f67496ni;
        c6839lGDSW.setId(i4);
        int iM60090tN5 = C6957GS.m60090tN(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iM60090tN5, iM60090tN5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        layoutParams3.leftMargin = iM60090tN;
        layoutParams3.setMarginStart(iM60090tN);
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
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(C6957GS.m60090tN(context, 130.0f), C6957GS.m60090tN(context, 20.0f));
        layoutParams5.leftMargin = iM60090tN2;
        layoutParams5.setMarginStart(iM60090tN2);
        this.AlY.setLayoutParams(layoutParams5);
        c6826wN.addView(this.AlY);
        qsH qshMo57977tN = mo57977tN(context);
        this.f65226wN = qshMo57977tN;
        qshMo57977tN.setId(C6956GA.f67510xg);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = iM60090tN2;
        layoutParams6.setMarginStart(iM60090tN2);
        this.f65226wN.setLayoutParams(layoutParams6);
        c6826wN.addView(this.f65226wN);
        qsH qshAlY = AlY(context);
        this.f65225vc = qshAlY;
        qshAlY.setId(C6956GA.Gmi);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(C6957GS.m60090tN(context, 80.0f), C6957GS.m60090tN(context, 30.0f));
        layoutParams7.addRule(21);
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        layoutParams7.rightMargin = iM60090tN;
        layoutParams7.setMarginEnd(iM60090tN);
        this.f65225vc.setLayoutParams(layoutParams7);
        dsw2.addView(this.f65225vc);
        View viewQsH = qsH(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, i3);
        layoutParams8.leftMargin = iM60090tN3;
        layoutParams8.bottomMargin = iM60090tN;
        viewQsH.setLayoutParams(layoutParams8);
        dsw.addView(viewQsH);
    }

    @Override // com.bytedance.sdk.openadsdk.p149GA.AbstractC6271nc
    /* JADX INFO: renamed from: tN */
    protected qsH mo57977tN(Context context) {
        qsH qshMo57977tN = super.mo57977tN(context);
        qshMo57977tN.setGravity(16);
        qshMo57977tN.setMaxWidth(C6957GS.m60090tN(context, 153.0f));
        qshMo57977tN.setTextColor(-1);
        qshMo57977tN.setTextSize(2, 13.0f);
        return qshMo57977tN;
    }
}
