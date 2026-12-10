package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.tN */
/* JADX INFO: loaded from: classes3.dex */
public class C6843tN extends com.bytedance.sdk.openadsdk.core.p176wN.AlY {
    public C6843tN(Context context) {
        super(context);
        YFl();
    }

    private void YFl() {
        setVisibility(8);
        setId(C6956GA.f67456Pj);
    }

    public void YFl(int i3, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (wwa.mo59368yn() || (wwa.mo59290ZS() && wwa.qsH())) {
            C6957GS.YFl((View) this, 0);
            C6859tN.YFl().YFl((int) C6957GS.YFl(getContext(), i3, true), this, wwa);
        }
    }
}
