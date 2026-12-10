package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAdRequestConfiguration;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class fe2 implements oa2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InstreamAdRequestConfiguration f152370a;

    public fe2(@NotNull InstreamAdRequestConfiguration adRequestConfiguration) {
        Intrinsics.m151744j(adRequestConfiguration, "adRequestConfiguration");
        this.f152370a = adRequestConfiguration;
    }

    @Override // com.yandex.mobile.ads.impl.oa2
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo136146a() {
        return this.f152370a.getPageId();
    }

    @Override // com.yandex.mobile.ads.impl.oa2
    @NotNull
    /* JADX INFO: renamed from: b */
    public final String mo136147b() {
        return this.f152370a.getCategoryId();
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fe2) && Intrinsics.m151739e(this.f152370a, ((fe2) obj).f152370a);
    }

    @Override // com.yandex.mobile.ads.impl.oa2
    @NotNull
    public final Map<String, String> getParameters() {
        Map<String, String> parameters = this.f152370a.getParameters();
        if (parameters != null) {
            return parameters;
        }
        Map<String, String> mapEmptyMap = Collections.emptyMap();
        Intrinsics.m151743i(mapEmptyMap, "emptyMap(...)");
        return mapEmptyMap;
    }

    public final int hashCode() {
        return this.f152370a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "YandexInstreamAdRequestConfigurationAdapter(adRequestConfiguration=" + this.f152370a + ")";
    }
}
