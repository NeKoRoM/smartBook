package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class eu1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final gn0 f152135a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final gu1 f152136b;

    public /* synthetic */ eu1(gn0 gn0Var, h12 h12Var) {
        this(gn0Var, h12Var, new gu1(h12Var));
    }

    public eu1(@NotNull gn0 linkJsonParser, @NotNull h12 urlJsonParser, @NotNull gu1 valueParser) {
        Intrinsics.m151744j(linkJsonParser, "linkJsonParser");
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        Intrinsics.m151744j(valueParser, "valueParser");
        this.f152135a = linkJsonParser;
        this.f152136b = valueParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final du1 m135990a(@NotNull JSONObject jsonObject) throws JSONException, n11 {
        Intrinsics.m151744j(jsonObject, "jsonObject");
        String strM136244a = fm0.m136244a(jsonObject, "jsonAsset", "name", "jsonAttribute", "name");
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        JSONObject jSONObject = jsonObject.getJSONObject("link");
        gn0 gn0Var = this.f152135a;
        Intrinsics.m151741g(jSONObject);
        fn0 fn0VarM136771a = gn0Var.m136771a(jSONObject);
        JSONObject jSONObject2 = jsonObject.getJSONObject("value");
        gu1 gu1Var = this.f152136b;
        Intrinsics.m151741g(jSONObject2);
        return new du1(fn0VarM136771a, strM136244a, gu1Var.mo134745a(jSONObject2));
    }
}
