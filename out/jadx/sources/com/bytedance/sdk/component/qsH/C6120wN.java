package com.bytedance.sdk.component.qsH;

/* JADX INFO: renamed from: com.bytedance.sdk.component.qsH.wN */
/* JADX INFO: loaded from: classes8.dex */
public class C6120wN {
    private static InterfaceC6113nc YFl = new InterfaceC6113nc() { // from class: com.bytedance.sdk.component.qsH.wN.1
        @Override // com.bytedance.sdk.component.qsH.InterfaceC6113nc
        public NjR createThreadFactory(int i3, String str) {
            return new NjR(i3, str);
        }
    };

    public static InterfaceC6113nc YFl() {
        return YFl;
    }

    public static void YFl(InterfaceC6113nc interfaceC6113nc) {
        YFl = interfaceC6113nc;
    }
}
