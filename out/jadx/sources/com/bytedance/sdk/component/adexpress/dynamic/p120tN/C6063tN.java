package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.p124vc.C6098wN;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C6063tN implements DSW {
    C6098wN YFl;

    public C6063tN(Context context, AbstractC6044wN abstractC6044wN, DSW dsw) {
        this.YFl = new C6098wN(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(abstractC6044wN.getDynamicHeight(), abstractC6044wN.getDynamicHeight());
        layoutParams.gravity = 17;
        this.YFl.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: AlY, reason: merged with bridge method [inline-methods] */
    public C6098wN mo57319tN() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: Sg */
    public void mo57318Sg() {
        this.YFl.m57392Sg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    public void YFl() {
        this.YFl.YFl();
    }
}
