package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class v60 implements InterfaceC21304b0<t60> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final h12 f159765a;

    public v60(@NotNull h12 urlJsonParser) {
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        this.f159765a = urlJsonParser;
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
            JSONObject jsonAsset = jSONArray.getJSONObject(i3);
            Intrinsics.m151741g(jsonAsset);
            Intrinsics.m151744j(jsonAsset, "jsonAsset");
            Intrinsics.m151744j("title", "jsonAttribute");
            String string = jsonAsset.getString("title");
            if (string == null || string.length() == 0 || Intrinsics.m151739e(string, "null")) {
                throw new n11("Native Ad json has not required attributes");
            }
            Intrinsics.m151741g(string);
            this.f159765a.getClass();
            arrayList.add(new t60.C22486a(string, h12.m136874a("url", jsonAsset)));
        }
        if (arrayList.isEmpty()) {
            throw new n11("Native Ad json has not required attributes");
        }
        return new t60(strM136244a, arrayList);
    }
}
