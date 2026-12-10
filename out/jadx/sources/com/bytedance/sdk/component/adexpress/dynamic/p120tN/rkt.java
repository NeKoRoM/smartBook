package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.p124vc.wXo;

/* JADX INFO: loaded from: classes8.dex */
public class rkt implements DSW {
    private DSW AlY;

    /* JADX INFO: renamed from: Sg */
    private Context f64415Sg;
    private wXo YFl;

    /* JADX INFO: renamed from: tN */
    private AbstractC6044wN f64416tN;

    public rkt(Context context, AbstractC6044wN abstractC6044wN, DSW dsw) {
        this.f64415Sg = context;
        this.f64416tN = abstractC6044wN;
        this.AlY = dsw;
        AlY();
    }

    private void AlY() {
        this.YFl = new wXo(this.f64415Sg);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) qsH.YFl(this.f64415Sg, 120.0f));
        layoutParams.gravity = 17;
        this.YFl.setLayoutParams(layoutParams);
        this.YFl.setClipChildren(false);
        this.YFl.setGuideText(this.AlY.Cqy());
        AbstractC6044wN abstractC6044wN = this.f64416tN;
        if (abstractC6044wN != null) {
            this.YFl.setOnClickListener((View.OnClickListener) abstractC6044wN.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: Sg */
    public void mo57318Sg() {
        wXo wxo = this.YFl;
        if (wxo != null) {
            wxo.m57397Sg();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    public void YFl() {
        wXo wxo = this.YFl;
        if (wxo != null) {
            wxo.YFl();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: tN */
    public ViewGroup mo57319tN() {
        return this.YFl;
    }
}
