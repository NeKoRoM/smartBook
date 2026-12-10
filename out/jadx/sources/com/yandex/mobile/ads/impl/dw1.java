package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class dw1 implements InterfaceC22746xe<String> {
    @Override // com.yandex.mobile.ads.impl.InterfaceC22746xe
    /* JADX INFO: renamed from: a */
    public final String mo134745a(JSONObject jsonAsset) throws n11 {
        Intrinsics.m151744j(jsonAsset, "jsonAsset");
        String strM136244a = fm0.m136244a(jsonAsset, "jsonAsset", "value", "jsonAttribute", "value");
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        return strM136244a;
    }
}
