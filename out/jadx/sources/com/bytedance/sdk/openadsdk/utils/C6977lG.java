package com.bytedance.sdk.openadsdk.utils;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.lG */
/* JADX INFO: loaded from: classes3.dex */
public class C6977lG {
    public static int YFl() {
        try {
            int iMaxMemory = (int) (Runtime.getRuntime().maxMemory() / 33554432);
            if (iMaxMemory <= 2) {
                return 2;
            }
            if (iMaxMemory >= 5) {
                return 5;
            }
            return iMaxMemory;
        } catch (Throwable unused) {
            return 2;
        }
    }
}
