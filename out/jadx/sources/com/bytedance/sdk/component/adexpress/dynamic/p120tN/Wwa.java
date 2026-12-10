package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.p124vc.C6088eT;

/* JADX INFO: loaded from: classes8.dex */
public class Wwa implements DSW<C6088eT> {
    private final C6088eT YFl;

    public Wwa(Context context, AbstractC6044wN abstractC6044wN, DSW dsw) {
        C6088eT c6088eT = new C6088eT(context);
        this.YFl = c6088eT;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) qsH.YFl(context, dsw.m57107iY() > 0 ? dsw.m57107iY() : AlY.m56889Sg() ? 0 : 120);
        c6088eT.setLayoutParams(layoutParams);
        c6088eT.setClipChildren(false);
        c6088eT.setText(dsw.Cqy());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: AlY, reason: merged with bridge method [inline-methods] */
    public C6088eT mo57319tN() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: Sg */
    public void mo57318Sg() {
        C6088eT c6088eT = this.YFl;
        if (c6088eT != null) {
            c6088eT.m57375Sg();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    public void YFl() {
        C6088eT c6088eT = this.YFl;
        if (c6088eT != null) {
            c6088eT.YFl();
        }
    }
}
