package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public final class kh1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22559uh f154663a = new C22559uh();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final jh1 m138219a(@NotNull String readyResponse) throws JSONException {
        Intrinsics.m151744j(readyResponse, "readyResponse");
        this.f154663a.getClass();
        JSONObject jSONObject = new JSONObject(C22559uh.m141414a(readyResponse));
        HashMap map = new HashMap();
        String string = jSONObject.getString("body");
        JSONObject jSONObject2 = jSONObject.getJSONObject("headers");
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String string2 = jSONObject2.getString(next);
            Intrinsics.m151741g(next);
            Intrinsics.m151741g(string2);
            map.put(next, string2);
        }
        Intrinsics.m151741g(string);
        return new jh1(string, map);
    }
}
