package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hw */
/* JADX INFO: loaded from: classes12.dex */
public final class C21753hw implements InterfaceC21304b0<C21629fw> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final h12 f153333a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final be1 f153334b;

    public C21753hw(@NotNull h12 urlJsonParser, @NotNull be1 preferredPackagesParser) {
        Intrinsics.m151744j(urlJsonParser, "urlJsonParser");
        Intrinsics.m151744j(preferredPackagesParser, "preferredPackagesParser");
        this.f153333a = urlJsonParser;
        this.f153334b = preferredPackagesParser;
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
        this.f153333a.getClass();
        return new C21629fw(strM136244a, h12.m136874a("fallbackUrl", jsonObject), this.f153334b.m134397a(jsonObject.optJSONArray("preferredPackages")));
    }
}
