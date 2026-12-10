package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.p124vc.C6087bZ;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bZ */
/* JADX INFO: loaded from: classes13.dex */
public class C6034bZ extends C6043vc {
    private int YFl;

    public C6034bZ(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        this.YFl = 0;
        C6087bZ c6087bZ = new C6087bZ(context, null);
        this.f64346EH = c6087bZ;
        c6087bZ.setTag(Integer.valueOf(getClickArea()));
        addView(this.f64346EH, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Sco
    public boolean NjR() {
        DynamicRootView dynamicRootView;
        super.NjR();
        double dM57089GA = this.YoT.m57089GA();
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg() && (dM57089GA < 0.0d || dM57089GA > 5.0d || ((dynamicRootView = this.pDU) != null && dynamicRootView.getRenderRequest() != null && this.pDU.getRenderRequest().m56948nc() != 4))) {
            this.f64346EH.setVisibility(8);
            return true;
        }
        double d3 = (dM57089GA < 0.0d || dM57089GA > 5.0d) ? 5.0d : dM57089GA;
        this.f64346EH.setVisibility(0);
        ((C6087bZ) this.f64346EH).YFl(d3, this.YoT.DSW(), (int) this.YoT.m57123wN(), ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57096Sg())) + ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.YFl())) + ((int) com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(this.f64349eT, this.YoT.m57123wN())));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        int iYFl = (int) ((com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57123wN()) * 5.0f) + com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.m57120tN() + com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl(), this.YoT.AlY())));
        if (this.DSW > iYFl && 4 == this.YoT.qsH()) {
            this.YFl = (this.DSW - iYFl) / 2;
        }
        this.DSW = iYFl;
        return new FrameLayout.LayoutParams(this.DSW, this.qsH);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN
    /* JADX INFO: renamed from: vc */
    public void mo57309vc() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.DSW, this.qsH);
        layoutParams.topMargin = this.f64351nc;
        int i3 = this.NjR + this.YFl;
        layoutParams.leftMargin = i3;
        layoutParams.setMarginStart(i3);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
