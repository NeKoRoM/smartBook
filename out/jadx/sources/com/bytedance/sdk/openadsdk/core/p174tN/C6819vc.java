package com.bytedance.sdk.openadsdk.core.p174tN;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.tN.vc */
/* JADX INFO: loaded from: classes9.dex */
public class C6819vc extends AlY {
    public C6819vc(Context context, Wwa wwa, AdSlot adSlot) {
        super(context, wwa, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p174tN.AlY
    public void YFl(Context context, Wwa wwa, AdSlot adSlot) {
        C6813Sg c6813Sg = new C6813Sg(context, wwa, adSlot);
        this.YFl = c6813Sg;
        c6813Sg.addOnAttachStateChangeListener(this.f67026vc);
    }

    /* JADX INFO: renamed from: tN */
    public YFl m59735tN() {
        C6818tN c6818tN = this.YFl;
        if (c6818tN != null) {
            return ((C6813Sg) c6818tN).getVideoModel();
        }
        return null;
    }
}
