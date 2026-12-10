package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.C6707lG;

/* JADX INFO: loaded from: classes6.dex */
public class AlY {
    public static String YFl = "com.bytedance.openadsdk";

    /* JADX INFO: renamed from: Sg */
    public static String f67175Sg = "content://" + YFl + ".TTMultiProvider";

    static {
        YFl();
    }

    public static void YFl() {
        if (C6707lG.YFl() != null) {
            YFl = C6707lG.YFl().getPackageName();
            f67175Sg = "content://" + YFl + ".TTMultiProvider";
        }
    }
}
