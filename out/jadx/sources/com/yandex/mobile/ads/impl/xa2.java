package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class xa2<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ua2 f160830a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final h71<T> f160831b;

    public xa2(@NotNull C21645g3 adConfiguration, @NotNull ab2<T> volleyResponseBodyParser, @NotNull ok1<T> responseBodyParser, @NotNull ua2 volleyMapper, @NotNull h71<T> responseParser) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(volleyResponseBodyParser, "volleyResponseBodyParser");
        Intrinsics.m151744j(responseBodyParser, "responseBodyParser");
        Intrinsics.m151744j(volleyMapper, "volleyMapper");
        Intrinsics.m151744j(responseParser, "responseParser");
        this.f160830a = volleyMapper;
        this.f160831b = responseParser;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21976l7<T> m142696a(@NotNull d71 networkResponse, @NotNull Map<String, String> headers, @NotNull EnumC21747hq responseAdType) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        Intrinsics.m151744j(headers, "headers");
        Intrinsics.m151744j(responseAdType, "responseAdType");
        this.f160830a.getClass();
        return this.f160831b.mo136910a(ua2.m141382a(networkResponse), headers, responseAdType);
    }
}
