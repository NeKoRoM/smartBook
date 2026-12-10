package com.bytedance.sdk.openadsdk.pDU.p183Sg;

import com.bytedance.sdk.component.qsH.InterfaceC6114tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.AlY;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;

/* JADX INFO: loaded from: classes8.dex */
public class YFl implements InterfaceC6114tN {
    @Override // com.bytedance.sdk.component.qsH.InterfaceC6114tN
    public void YFl(final com.bytedance.sdk.component.qsH.p126Sg.YFl yFl) {
        C6897tN.YFl();
        C6897tN.YFl("stats_sdk_thread_num", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.pDU.Sg.YFl.1
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                com.bytedance.sdk.component.qsH.p126Sg.YFl yFl2;
                if (!C6707lG.AlY().mo59632Ld() || (yFl2 = yFl) == null || yFl2.YFl() == null) {
                    return null;
                }
                return AlY.m59839Sg().YFl("stats_sdk_thread_num").m59842Sg(yFl.YFl().toString());
            }
        });
    }
}
