package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.p124vc.C6078Ne;
import com.bytedance.sdk.component.adexpress.p124vc.DSW;

/* JADX INFO: loaded from: classes13.dex */
public class AlY extends C6060lG<DSW> {
    public AlY(Context context, AbstractC6044wN abstractC6044wN, com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW dsw) {
        super(context, abstractC6044wN, dsw);
        YFl(dsw);
    }

    private void YFl(com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW dsw) {
        this.YFl = new DSW(this.f64406Sg);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) qsH.YFl(this.f64406Sg, dsw.m57107iY());
        this.YFl.setLayoutParams(layoutParams);
        this.YFl.setSlideText(this.AlY.Cqy());
        C6078Ne c6078Ne = this.YFl;
        if (c6078Ne instanceof DSW) {
            ((DSW) c6078Ne).setButtonText(this.AlY.m57116nc());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.C6060lG
    protected void AlY() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.C6060lG, com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: Sg */
    public void mo57318Sg() {
        this.YFl.mo57353Sg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.C6060lG, com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    public void YFl() {
        this.YFl.YFl();
    }
}
