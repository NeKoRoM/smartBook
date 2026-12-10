package com.bytedance.sdk.component.adexpress.dynamic.p120tN;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN;
import com.bytedance.sdk.component.adexpress.p124vc.C6096tN;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.tN.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class C6052Sg implements DSW {
    private C6096tN YFl;

    public C6052Sg(Context context, AbstractC6044wN abstractC6044wN, DSW dsw) {
        this.YFl = new C6096tN(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) qsH.YFl(context, 180.0f), (int) qsH.YFl(context, 180.0f));
        layoutParams.gravity = 17;
        this.YFl.setLayoutParams(layoutParams);
        this.YFl.setGuideText(dsw.Cqy());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: AlY, reason: merged with bridge method [inline-methods] */
    public C6096tN mo57319tN() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    /* JADX INFO: renamed from: Sg */
    public void mo57318Sg() {
        this.YFl.m57389Sg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p120tN.DSW
    public void YFl() {
        this.YFl.YFl();
    }
}
