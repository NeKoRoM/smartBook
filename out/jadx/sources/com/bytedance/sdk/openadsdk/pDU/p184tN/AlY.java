package com.bytedance.sdk.openadsdk.pDU.p184tN;

import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;

/* JADX INFO: loaded from: classes4.dex */
class AlY implements InterfaceC6898Sg {
    private static volatile AlY YFl;

    private AlY() {
    }

    public static AlY YFl() {
        if (YFl == null) {
            synchronized (AlY.class) {
                try {
                    if (YFl == null) {
                        YFl = new AlY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.InterfaceC6898Sg
    public void YFl(InterfaceC6891Sg interfaceC6891Sg) {
    }

    @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.InterfaceC6898Sg
    public void YFl(InterfaceC6891Sg interfaceC6891Sg, boolean z2) {
    }
}
