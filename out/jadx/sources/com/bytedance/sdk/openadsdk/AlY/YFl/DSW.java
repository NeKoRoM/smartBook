package com.bytedance.sdk.openadsdk.AlY.YFl;

import com.bytedance.sdk.component.DSW.p111Sg.C5915Sg;
import com.bytedance.sdk.component.p129vc.YFl.p137wN.InterfaceC6180tN;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;

/* JADX INFO: loaded from: classes4.dex */
class DSW implements InterfaceC6180tN {
    private final C5915Sg YFl;

    public DSW() {
        C5915Sg c5915SgM56734tN = C6859tN.YFl().m59796Sg().m56734tN();
        this.YFl = c5915SgM56734tN;
        c5915SgM56734tN.YFl(7);
        c5915SgM56734tN.YFl("track_url");
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p137wN.InterfaceC6180tN
    public com.bytedance.sdk.component.p129vc.YFl.p137wN.AlY YFl() {
        return new NjR(this.YFl.YFl());
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p137wN.InterfaceC6180tN
    public void YFl(String str) {
        this.YFl.m56729Sg(str);
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.p137wN.InterfaceC6180tN
    public void YFl(String str, String str2) {
        this.YFl.m56730Sg(str, str2);
    }
}
