package com.bytedance.adsdk.ugeno.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class AlY {
    private static Map<String, C5872Sg> YFl = new HashMap();

    public static C5872Sg YFl(String str) {
        return YFl.get(str);
    }

    public static void YFl(List<C5872Sg> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (C5872Sg c5872Sg : list) {
            if (c5872Sg != null) {
                YFl.put(c5872Sg.YFl(), c5872Sg);
            }
        }
    }
}
