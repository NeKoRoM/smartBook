package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xo */
/* JADX INFO: loaded from: classes5.dex */
public final class C22773xo {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final eh0 f161014a;

    public /* synthetic */ C22773xo() {
        this(new eh0());
    }

    public C22773xo(@NotNull eh0 installedPackagesJsonParser) {
        Intrinsics.m151744j(installedPackagesJsonParser, "installedPackagesJsonParser");
        this.f161014a = installedPackagesJsonParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final k70 m142807a(@NotNull String conditionKey, @NotNull JSONObject jsonNativeAd) throws JSONException, n11 {
        Intrinsics.m151744j(jsonNativeAd, "jsonNativeAd");
        Intrinsics.m151744j(conditionKey, "conditionKey");
        JSONObject jSONObject = jsonNativeAd.getJSONObject(conditionKey);
        eh0 eh0Var = this.f161014a;
        Intrinsics.m151741g(jSONObject);
        return new k70(eh0Var.m135792a(jSONObject));
    }
}
