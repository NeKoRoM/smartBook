package com.bytedance.sdk.openadsdk.AlY.YFl;

import com.bytedance.sdk.component.p129vc.YFl.C6145Sg;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.pDU.p184tN.InterfaceC6898Sg;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: loaded from: classes3.dex */
class YoT implements InterfaceC6898Sg {
    public static final YoT YFl = new YoT();

    private YoT() {
    }

    private void YFl(com.bytedance.sdk.component.qsH.qsH qsh) {
        if (qsh == null) {
            return;
        }
        if (C6979mn.m60183vc()) {
            qsh.run();
        } else {
            C6979mn.m60175Sg(qsh, 5);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.InterfaceC6898Sg
    public void YFl(InterfaceC6891Sg interfaceC6891Sg) {
        YFl(interfaceC6891Sg, false);
    }

    @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.InterfaceC6898Sg
    public void YFl(final InterfaceC6891Sg interfaceC6891Sg, final boolean z2) {
        YFl(new com.bytedance.sdk.component.qsH.qsH("uploadLogEvent") { // from class: com.bytedance.sdk.openadsdk.AlY.YFl.YoT.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InterfaceC6895tN logStats = interfaceC6891Sg.getLogStats();
                    if (logStats == null) {
                        return;
                    }
                    com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.YFl yFl = new com.bytedance.sdk.component.p129vc.YFl.AlY.YFl.YFl(C6958Ne.YFl(), logStats.YFl());
                    yFl.m57542tN((byte) 0);
                    yFl.mo57526Sg(z2 ? (byte) 2 : (byte) 3);
                    yFl.YFl((byte) 1);
                    if (C6145Sg.m57546Sg()) {
                        AlY.YFl(C6707lG.YFl(), C6863Sg.m59812tN());
                    }
                    C6145Sg.YFl(yFl);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
