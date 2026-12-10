package com.bytedance.sdk.openadsdk.qsH;

import android.text.TextUtils;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.openadsdk.utils.C6982pq;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class AlY extends YFl {
    public static InterfaceC6924tN YFl;

    public static String YFl(AbstractC5917tN abstractC5917tN, String str) {
        InterfaceC6924tN interfaceC6924tNYFl;
        Map map;
        if (!C6982pq.m60187tN() || (interfaceC6924tNYFl = C6923Sg.YFl("net")) == null || (map = (Map) interfaceC6924tNYFl.YFl(1, str)) == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get("header");
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                abstractC5917tN.m56730Sg(str3, (String) map2.get(str3));
            }
        }
        return str;
    }
}
