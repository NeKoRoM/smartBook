package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class ae1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final h12 f149919a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final m40 f149920b;

    public /* synthetic */ ae1(h12 h12Var) {
        this(h12Var, new m40());
    }

    public ae1(@NotNull h12 urlJsonParser, @NotNull m40 extrasParser) {
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        Intrinsics.m151744j(extrasParser, "extrasParser");
        this.f149919a = urlJsonParser;
        this.f149920b = extrasParser;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0069  */
    @NotNull
    /* JADX INFO: renamed from: a */
    public final yd1 m133933a(@NotNull JSONObject jsonObject) throws JSONException, n11 {
        LinkedHashMap linkedHashMap;
        Intrinsics.m151744j(jsonObject, "jsonObject");
        String strM136244a = fm0.m136244a(jsonObject, "jsonAsset", "package", "jsonAttribute", "package");
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        this.f149919a.getClass();
        String strM136874a = h12.m136874a("url", jsonObject);
        JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("extras");
        this.f149920b.getClass();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            if (itKeys.hasNext()) {
                linkedHashMap = new LinkedHashMap();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObjectOptJSONObject.isNull(next)) {
                        Object obj = jSONObjectOptJSONObject.get(next);
                        Intrinsics.m151741g(next);
                        Intrinsics.m151741g(obj);
                        linkedHashMap.put(next, obj);
                    }
                }
            } else {
                linkedHashMap = null;
            }
        } else {
            linkedHashMap = null;
        }
        return new yd1(strM136244a, strM136874a, linkedHashMap);
    }
}
