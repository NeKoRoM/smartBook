package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.p124vc.C6079Sg;

/* JADX INFO: loaded from: classes5.dex */
public class YFl implements DSW {
    private C6079Sg YFl;

    public YFl(Context context, AbstractC6044wN abstractC6044wN, DSW dsw) {
        double dM57112lL = dsw.m57112lL();
        dM57112lL = dM57112lL == 0.0d ? 1.0d : dM57112lL;
        double dM57126zz = dsw.m57126zz();
        double d3 = dM57126zz != 0.0d ? dM57126zz : 1.0d;
        int dynamicWidth = (int) (((double) abstractC6044wN.getDynamicWidth()) * 0.32d * dM57112lL);
        int dynamicWidth2 = (int) (((double) abstractC6044wN.getDynamicWidth()) * 0.32d * d3);
        this.YFl = new C6079Sg(context, dynamicWidth, dynamicWidth2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicWidth, dynamicWidth2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) qsH.YFl(context, dsw.Hjb() - 7);
        layoutParams.leftMargin = (int) qsH.YFl(context, dsw.m57104dd() - 3);
        this.YFl.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: Sg */
    public void mo57318Sg() {
        this.YFl.m57365Sg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    public void YFl() {
        this.YFl.YFl();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: tN */
    public ViewGroup mo57319tN() {
        return this.YFl;
    }
}
