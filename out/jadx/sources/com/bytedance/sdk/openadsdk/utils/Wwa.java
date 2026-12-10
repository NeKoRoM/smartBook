package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.HashMap;

/* JADX INFO: loaded from: classes12.dex */
public class Wwa {
    public static void YFl(com.bytedance.sdk.component.NjR.AlY alY, String str) {
        HashMap map = new HashMap();
        map.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
        alY.YFl(str, map);
    }
}
