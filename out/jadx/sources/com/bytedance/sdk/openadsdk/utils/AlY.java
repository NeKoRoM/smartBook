package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.json.C14170v8;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class AlY {
    public static String YFl(String str) {
        if (!com.bytedance.sdk.component.utils.YoT.AlY() || TextUtils.isEmpty(str)) {
            return str;
        }
        com.bytedance.sdk.openadsdk.core.model.DSW dsw = new com.bytedance.sdk.openadsdk.core.model.DSW(com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().m58911GA());
        StringBuilder sb = new StringBuilder(str);
        Iterator<String> it = dsw.m59199Sg().iterator();
        while (it.hasNext()) {
            if (sb.toString().contains(it.next())) {
                if (sb.toString().contains("?")) {
                    sb.append(C14170v8.i.f104244c);
                    sb.append(dsw.YFl());
                } else {
                    sb.append("?");
                    sb.append(dsw.YFl());
                }
            }
        }
        return sb.toString();
    }
}
