package com.bytedance.adsdk.ugeno.AlY;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.AlY.vc */
/* JADX INFO: loaded from: classes4.dex */
public class C5840vc {
    private static Map<String, C5839tN> YFl = new HashMap();

    public static C5839tN YFl(String str) {
        return YFl.get(str);
    }

    public static void YFl(List<C5839tN> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (C5839tN c5839tN : list) {
            if (c5839tN != null) {
                YFl.put(c5839tN.YFl(), c5839tN);
            }
        }
    }
}
