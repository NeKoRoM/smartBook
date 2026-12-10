package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class tz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Map<p41, sz0> f159035a;

    public tz0(@NotNull lo1 sdkEnvironmentModule) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        this.f159035a = MapsKt.m151210o(TuplesKt.m150704a(p41.f156587c, new p31(sdkEnvironmentModule)), TuplesKt.m150704a(p41.f156588d, new a31(sdkEnvironmentModule)), TuplesKt.m150704a(p41.f156589e, new ft1()));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final sz0 m141257a(@Nullable p41 p41Var) {
        return this.f159035a.get(p41Var);
    }
}
