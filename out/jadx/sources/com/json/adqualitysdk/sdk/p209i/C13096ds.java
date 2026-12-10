package com.json.adqualitysdk.sdk.p209i;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ds */
/* JADX INFO: loaded from: classes11.dex */
public final class C13096ds {

    /* JADX INFO: renamed from: ﻛ */
    private static Map<String, String> f97962 = new HashMap();

    /* JADX INFO: renamed from: ﻐ */
    public static String m92512(String str) {
        String str2 = f97962.get(str);
        if (str2 != null) {
            return str2;
        }
        f97962.put(str, str);
        return str;
    }
}
