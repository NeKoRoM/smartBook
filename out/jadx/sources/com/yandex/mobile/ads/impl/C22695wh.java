package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wh */
/* JADX INFO: loaded from: classes3.dex */
public final class C22695wh {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22559uh f160533a;

    public /* synthetic */ C22695wh() {
        this(new C22559uh());
    }

    public C22695wh(@NotNull C22559uh base64Decoder) {
        Intrinsics.m151744j(base64Decoder, "base64Decoder");
        this.f160533a = base64Decoder;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m142434a(@NotNull String key, @NotNull JSONObject jsonObject) throws JSONException, n11 {
        Intrinsics.m151744j(jsonObject, "jsonObject");
        Intrinsics.m151744j(key, "key");
        String strM136244a = fm0.m136244a(jsonObject, "jsonAsset", key, "jsonAttribute", key);
        if (strM136244a == null || strM136244a.length() == 0 || Intrinsics.m151739e(strM136244a, "null")) {
            throw new n11("Native Ad json has not required attributes");
        }
        Intrinsics.m151741g(strM136244a);
        this.f160533a.getClass();
        String strM141416b = C22559uh.m141416b(strM136244a);
        if (strM141416b == null || strM141416b.length() == 0) {
            throw new n11("Native Ad json has attribute with broken base64 encoding");
        }
        return strM141416b;
    }
}
