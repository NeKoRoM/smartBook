package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public final class em0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static HashMap m135874a(@NotNull JSONObject jsonObject) {
        Object obj;
        Intrinsics.m151744j(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jsonObject.keys();
        Intrinsics.m151741g(itKeys);
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Intrinsics.m151741g(key);
            Intrinsics.m151744j(jsonObject, "<this>");
            Intrinsics.m151744j(key, "key");
            try {
                obj = jsonObject.get(key);
            } catch (JSONException unused) {
                obj = null;
            }
            if (obj != null) {
                if (obj instanceof JSONObject) {
                    map.put(key, m135874a((JSONObject) obj));
                } else {
                    map.put(key, obj);
                }
            }
        }
        return map;
    }
}
