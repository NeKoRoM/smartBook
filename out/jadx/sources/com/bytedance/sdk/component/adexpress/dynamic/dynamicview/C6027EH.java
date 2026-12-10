package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6004vc;
import com.bytedance.sdk.component.adexpress.p124vc.C6090nc;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.EH */
/* JADX INFO: loaded from: classes8.dex */
public class C6027EH extends C6043vc {

    /* JADX INFO: renamed from: Sg */
    com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH f64313Sg;
    String YFl;

    public C6027EH(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh, String str) {
        super(context, dynamicRootView, qsh);
        this.YFl = str;
        this.f64313Sg = qsh;
        C6090nc lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private C6090nc getLottieView() {
        com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh = this.f64347GA;
        if (qsh == null || qsh.m57167nc() == null || this.f64349eT == null || TextUtils.isEmpty(this.YFl)) {
            return null;
        }
        C6004vc c6004vcM57294wN = this.f64347GA.m57167nc().m57294wN();
        String strVmj = c6004vcM57294wN != null ? c6004vcM57294wN.Vmj() : "";
        if (TextUtils.isEmpty(strVmj)) {
            return null;
        }
        String str = this.YFl + "static/lotties/" + strVmj + ".json";
        C6090nc c6090nc = new C6090nc(this.f64349eT);
        c6090nc.setImageLottieTosPath(str);
        c6090nc.qsH();
        return c6090nc;
    }
}
