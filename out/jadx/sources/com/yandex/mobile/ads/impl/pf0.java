package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class pf0 implements InterfaceC22746xe<mf0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final gf0 f156704a;

    public /* synthetic */ pf0() {
        h12 h12Var = new h12();
        this(h12Var, new gf0(h12Var));
    }

    @JvmOverloads
    public pf0(@NotNull h12 urlJsonParser, @NotNull gf0 imageParser) {
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        Intrinsics.m151744j(imageParser, "imageParser");
        this.f156704a = imageParser;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22746xe
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final mf0 mo134745a(@NotNull JSONObject jsonAsset) throws JSONException, n11 {
        Intrinsics.m151744j(jsonAsset, "jsonAsset");
        if (!jsonAsset.has("value") || jsonAsset.isNull("value")) {
            dl0.m135497b(new Object[0]);
            throw new n11("Native Ad json has not required attributes");
        }
        JSONObject jSONObject = jsonAsset.getJSONObject("value");
        gf0 gf0Var = this.f156704a;
        Intrinsics.m151741g(jSONObject);
        return gf0Var.m136683b(jSONObject);
    }
}
