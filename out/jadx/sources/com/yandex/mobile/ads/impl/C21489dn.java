package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dn */
/* JADX INFO: loaded from: classes.dex */
public final class C21489dn implements InterfaceC21304b0<InterfaceC22723x> {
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
        return new C21354bn(strM136244a);
    }
}
