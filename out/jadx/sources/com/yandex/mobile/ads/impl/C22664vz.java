package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vz */
/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class C22664vz implements InterfaceC21304b0<InterfaceC22723x> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22098my f160361a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i00 f160362b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final rz1 f160363c;

    public C22664vz(@NotNull C22098my designJsonParser, @NotNull i00 divKitDesignParser, @NotNull rz1 trackingUrlsParser) {
        Intrinsics.m151744j(designJsonParser, "designJsonParser");
        Intrinsics.m151744j(divKitDesignParser, "divKitDesignParser");
        Intrinsics.m151744j(trackingUrlsParser, "trackingUrlsParser");
        this.f160361a = designJsonParser;
        this.f160362b = divKitDesignParser;
        this.f160363c = trackingUrlsParser;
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
        this.f160363c.getClass();
        Intrinsics.m151744j(jsonObject, "jsonObject");
        JSONArray jSONArray = jsonObject.getJSONArray("trackingUrls");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            String string = jSONArray.getString(i3);
            Intrinsics.m151741g(string);
            arrayList.add(string);
        }
        JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("design");
        C21756hy c21756hyM139002a = jSONObjectOptJSONObject != null ? this.f160361a.m139002a(jSONObjectOptJSONObject) : null;
        d00 d00VarM137167a = c21756hyM139002a != null ? this.f160362b.m137167a(c21756hyM139002a) : null;
        if (d00VarM137167a != null) {
            return new C22531tz(strM136244a, d00VarM137167a, arrayList);
        }
        throw new n11("Native Ad json has not required attributes");
    }
}
