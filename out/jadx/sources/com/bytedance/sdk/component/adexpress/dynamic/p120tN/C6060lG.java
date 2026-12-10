package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.p124vc.C6078Ne;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.lG */
/* JADX INFO: loaded from: classes11.dex */
public class C6060lG<E extends C6078Ne> implements DSW<E> {
    protected DSW AlY;

    /* JADX INFO: renamed from: Sg */
    protected Context f64406Sg;
    protected C6078Ne YFl;

    /* JADX INFO: renamed from: tN */
    protected AbstractC6044wN f64407tN;

    /* JADX INFO: renamed from: wN */
    protected int f64408wN;

    public C6060lG(Context context, AbstractC6044wN abstractC6044wN, DSW dsw) {
        this(context, abstractC6044wN, dsw, 0);
    }

    public C6060lG(Context context, AbstractC6044wN abstractC6044wN, DSW dsw, int i3) {
        this.f64408wN = i3;
        this.f64406Sg = context;
        this.f64407tN = abstractC6044wN;
        this.AlY = dsw;
        AlY();
    }

    protected void AlY() {
        this.YFl = new C6078Ne(this.f64406Sg, this.AlY.BPI());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) qsH.YFl(this.f64406Sg, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) qsH.YFl(this.f64406Sg, 100 - this.f64408wN);
        this.YFl.setLayoutParams(layoutParams);
        try {
            this.YFl.setGuideText(this.AlY.Cqy());
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: Sg */
    public void mo57318Sg() {
        this.YFl.mo57353Sg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    public void YFl() {
        this.YFl.YFl();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: wN, reason: merged with bridge method [inline-methods] */
    public E mo57319tN() {
        return (E) this.YFl;
    }
}
