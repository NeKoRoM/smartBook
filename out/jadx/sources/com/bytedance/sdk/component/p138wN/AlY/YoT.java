package com.bytedance.sdk.component.p138wN.AlY;

import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;

/* JADX INFO: loaded from: classes11.dex */
public class YoT extends YFl {
    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public String YFl() {
        return "raw_cache";
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public void YFl(C6214tN c6214tN) {
        byte[] bArrYFl = c6214tN.m57780qO().m57798Sg(c6214tN.aIu()).YFl(c6214tN.m57779nc());
        if (bArrYFl == null) {
            c6214tN.YFl(new C6187vc());
        } else {
            c6214tN.YFl(new C6183Sg(bArrYFl, null));
        }
    }
}
