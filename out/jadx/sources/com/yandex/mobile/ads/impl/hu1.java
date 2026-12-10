package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class hu1 implements InterfaceC21304b0<au1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final eu1 f153326a;

    @JvmOverloads
    public hu1(@NotNull h12 urlJsonParser, @NotNull hj1 reporter, @NotNull eu1 itemParser) {
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(itemParser, "itemParser");
        this.f153326a = itemParser;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21304b0
    /* JADX INFO: renamed from: a */
    public final InterfaceC22723x mo134141a(JSONObject jsonObject) throws JSONException, n11 {
        Intrinsics.m151744j(jsonObject, "jsonObject");
        String strM136244a = fm0.m136244a(jsonObject, "jsonAsset", "type", "jsonAttribute", "type");
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        JSONArray jSONArray = jsonObject.getJSONArray("items");
        Intrinsics.m151741g(jSONArray);
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i3);
            eu1 eu1Var = this.f153326a;
            Intrinsics.m151741g(jSONObject);
            arrayList.add(eu1Var.m135990a(jSONObject));
        }
        if (arrayList.isEmpty()) {
            throw new n11("Native Ad json has not required attributes");
        }
        return new au1(strM136244a, arrayList);
    }
}
