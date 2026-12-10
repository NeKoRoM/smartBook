package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class h12 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m136874a(@NotNull String key, @NotNull JSONObject jsonObject) throws JSONException, n11 {
        Intrinsics.m151744j(jsonObject, "jsonObject");
        Intrinsics.m151744j(key, "key");
        String strM136244a = fm0.m136244a(jsonObject, "jsonAsset", key, "jsonAttribute", key);
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        if (strM136244a.length() != 0) {
            return strM136244a;
        }
        throw new n11("Native Ad json has not required attributes");
    }
}
