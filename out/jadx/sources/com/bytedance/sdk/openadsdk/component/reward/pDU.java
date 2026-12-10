package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: classes10.dex */
class pDU implements TTClientBidding {
    private final C6565vc YFl;

    pDU(Context context, com.bytedance.sdk.openadsdk.core.model.YFl yFl) {
        this.YFl = new C6565vc(context, yFl);
    }

    /* JADX INFO: renamed from: Sg */
    public void m58549Sg() {
        this.YFl.YFl();
    }

    public C6565vc YFl() {
        return this.YFl;
    }

    public void YFl(boolean z2) {
        this.YFl.YFl(z2);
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
