package com.bytedance.sdk.component.p138wN.AlY;

import com.bytedance.sdk.component.p138wN.InterfaceC6191Sg;
import com.bytedance.sdk.component.p138wN.p140tN.C6214tN;

/* JADX INFO: loaded from: classes12.dex */
public class AlY extends YFl {
    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public String YFl() {
        return "cache_policy";
    }

    @Override // com.bytedance.sdk.component.p138wN.AlY.NjR
    public void YFl(C6214tN c6214tN) {
        InterfaceC6191Sg interfaceC6191SgAIu = c6214tN.aIu();
        if (interfaceC6191SgAIu != null) {
            if (interfaceC6191SgAIu.mo57718tN()) {
                c6214tN.YFl(new C6185nc());
                return;
            } else if (interfaceC6191SgAIu.AlY()) {
                c6214tN.YFl(new C6187vc());
                return;
            }
        }
        c6214tN.YFl(new C6184eT());
    }
}
