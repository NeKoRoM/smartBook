package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.EH */
/* JADX INFO: loaded from: classes.dex */
class C6488EH implements TTClientBidding {
    private final qsH YFl;

    C6488EH(Context context, com.bytedance.sdk.openadsdk.core.model.YFl yFl, AdSlot adSlot) {
        this.YFl = new qsH(context, yFl, adSlot);
    }

    /* JADX INFO: renamed from: Sg */
    public void m58320Sg() {
        this.YFl.YFl();
    }

    public qsH YFl() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d3, String str, String str2) {
        this.YFl.loss(d3, str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d3) {
        this.YFl.win(d3);
    }
}
