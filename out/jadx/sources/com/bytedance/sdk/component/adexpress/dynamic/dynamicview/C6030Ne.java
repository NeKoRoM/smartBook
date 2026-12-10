package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Ne */
/* JADX INFO: loaded from: classes5.dex */
public class C6030Ne extends C6043vc implements InterfaceC6046tN {

    /* JADX INFO: renamed from: Sg */
    private int f64314Sg;
    private int YFl;
    private int aIu;

    public C6030Ne(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        YFl();
    }

    private void YFl() {
        List<com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH> listM57165eT = this.f64347GA.m57165eT();
        if (listM57165eT == null || listM57165eT.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh : listM57165eT) {
            if (qsh.m57167nc().YFl() == 21) {
                this.YFl = (int) (this.DSW - com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, qsh.qsH()));
            }
            if (qsh.m57167nc().YFl() == 20) {
                this.f64314Sg = (int) (this.DSW - com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, qsh.qsH()));
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        setBackground(getBackgroundDrawable());
        setPadding((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57120tN()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57096Sg()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.AlY()), (int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.YFl()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC6046tN
    public void YFl(CharSequence charSequence, boolean z2, int i3, boolean z3) {
        this.aIu = i3;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.aIu == 0) {
            setMeasuredDimension(this.f64314Sg, this.qsH);
        } else {
            setMeasuredDimension(this.YFl, this.qsH);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN
    /* JADX INFO: renamed from: vc */
    public void mo57309vc() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i3 = this.NjR;
        layoutParams.leftMargin = i3;
        layoutParams.topMargin = this.f64351nc;
        layoutParams.setMarginStart(i3);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
