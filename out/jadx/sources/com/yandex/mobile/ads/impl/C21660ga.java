package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ga */
/* JADX INFO: loaded from: classes13.dex */
public final class C21660ga implements InterfaceC21304b0<InterfaceC22723x> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final h12 f152728a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final rz1 f152729b;

    public C21660ga(@NotNull h12 urlJsonParser, @NotNull rz1 trackingUrlsParser) {
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        Intrinsics.m151744j(trackingUrlsParser, "trackingUrlsParser");
        this.f152728a = urlJsonParser;
        this.f152729b = trackingUrlsParser;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21304b0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC22723x mo134141a(@NotNull JSONObject jsonObject) throws JSONException, n11 {
        Intrinsics.m151744j(jsonObject, "jsonObject");
        String strM136244a = fm0.m136244a(jsonObject, "jsonAsset", "type", "jsonAttribute", "type");
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        this.f152728a.getClass();
        String strM136874a = h12.m136874a("url", jsonObject);
        this.f152729b.getClass();
        Intrinsics.m151744j(jsonObject, "jsonObject");
        JSONArray jSONArray = jsonObject.getJSONArray("trackingUrls");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            String string = jSONArray.getString(i3);
            Intrinsics.m151741g(string);
            arrayList.add(string);
        }
        return new C21530ea(strM136244a, strM136874a, arrayList);
    }
}
