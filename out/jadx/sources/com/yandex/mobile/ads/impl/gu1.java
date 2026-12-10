package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class gu1 implements InterfaceC22746xe<fu1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final gf0 f152958a;

    public /* synthetic */ gu1(h12 h12Var) {
        this(h12Var, new gf0(h12Var));
    }

    public gu1(@NotNull h12 urlJsonParser, @NotNull gf0 imageParser) {
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        Intrinsics.m151744j(imageParser, "imageParser");
        this.f152958a = imageParser;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22746xe
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final fu1 mo134745a(@NotNull JSONObject jsonAsset) throws JSONException, n11 {
        Intrinsics.m151744j(jsonAsset, "jsonAsset");
        String strM136244a = fm0.m136244a(jsonAsset, "jsonAsset", "title", "jsonAttribute", "title");
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        JSONObject jSONObject = jsonAsset.getJSONObject("image");
        gf0 gf0Var = this.f152958a;
        Intrinsics.m151741g(jSONObject);
        return new fu1(gf0Var.m136683b(jSONObject), strM136244a);
    }
}
