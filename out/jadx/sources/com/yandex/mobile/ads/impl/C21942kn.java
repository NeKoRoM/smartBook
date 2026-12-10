package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kn */
/* JADX INFO: loaded from: classes4.dex */
public final class C21942kn implements InterfaceC22746xe<C21878jn> {
    @Override // com.yandex.mobile.ads.impl.InterfaceC22746xe
    /* JADX INFO: renamed from: a */
    public final C21878jn mo134745a(JSONObject jsonAsset) throws n11 {
        Intrinsics.m151744j(jsonAsset, "jsonAsset");
        if (jsonAsset.has("value") && jsonAsset.isNull("value")) {
            return new C21878jn(C21878jn.a.f154254c, null);
        }
        C21878jn.a aVar = C21878jn.a.f154253b;
        String strM136244a = fm0.m136244a(jsonAsset, "jsonAsset", "value", "jsonAttribute", "value");
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        return new C21878jn(aVar, strM136244a);
    }
}
