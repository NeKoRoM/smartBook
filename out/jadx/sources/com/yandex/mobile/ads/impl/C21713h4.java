package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h4 */
/* JADX INFO: loaded from: classes10.dex */
public final class C21713h4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final fc0 f153077a;

    public C21713h4(@NotNull fc0 hostValidator) {
        Intrinsics.m151744j(hostValidator, "hostValidator");
        this.f153077a = hostValidator;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m136897a(@NotNull JSONObject jsonObject) {
        Intrinsics.m151744j(jsonObject, "jsonObject");
        String strOptString = jsonObject.optString("dev_ad_host", null);
        this.f153077a.getClass();
        if (fc0.m136134a(strOptString)) {
            return strOptString;
        }
        return null;
    }
}
