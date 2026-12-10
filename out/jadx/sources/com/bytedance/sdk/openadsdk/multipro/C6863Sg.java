package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.Sg */
/* JADX INFO: loaded from: classes10.dex */
public class C6863Sg {
    public static Boolean YFl;

    /* JADX INFO: renamed from: Sg */
    public static void m59811Sg() {
        YFl = Boolean.FALSE;
        BinderPoolService.YFl = true;
    }

    public static void YFl() {
        Boolean bool = Boolean.TRUE;
        YFl = bool;
        com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_info", "is_support_multi_process", bool);
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m59812tN() {
        Boolean bool = YFl;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!pDU.m59525wN()) {
            return false;
        }
        if (YFl == null) {
            YFl = Boolean.valueOf(com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("sp_multi_info", "is_support_multi_process", false));
        }
        return YFl.booleanValue();
    }
}
