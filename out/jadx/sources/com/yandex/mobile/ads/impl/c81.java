package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public final class c81 implements InterfaceC22746xe<String> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final el1 f150838a;

    @JvmOverloads
    public c81(@NotNull el1 reviewCountFormatter) {
        Intrinsics.m151744j(reviewCountFormatter, "reviewCountFormatter");
        this.f150838a = reviewCountFormatter;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22746xe
    /* JADX INFO: renamed from: a */
    public final String mo134745a(JSONObject jsonAsset) throws JSONException, n11 {
        Intrinsics.m151744j(jsonAsset, "jsonAsset");
        String strM136244a = fm0.m136244a(jsonAsset, "jsonAsset", "name", "jsonAttribute", "name");
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        Intrinsics.m151744j(jsonAsset, "jsonAsset");
        Intrinsics.m151744j("value", "jsonAttribute");
        String string = jsonAsset.getString("value");
        if (string == null || string.length() == 0 || Intrinsics.m151739e(string, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(string);
        return Intrinsics.m151739e("review_count", strM136244a) ? this.f150838a.m135873a(string) : string;
    }
}
