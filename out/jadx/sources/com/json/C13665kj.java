package com.json;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.kj */
/* JADX INFO: loaded from: classes2.dex */
public class C13665kj {
    /* JADX INFO: renamed from: a */
    public static Map<String, Object> m95716a(Object[][] objArr) {
        HashMap map = new HashMap();
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    map.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
            }
        }
        return map;
    }
}
