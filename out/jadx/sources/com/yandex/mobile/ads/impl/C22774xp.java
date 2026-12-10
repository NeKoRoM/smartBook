package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xp */
/* JADX INFO: loaded from: classes13.dex */
public final class C22774xp {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Map<String, EnumC22707wp> f161024a = MapsKt.m151210o(TuplesKt.m150704a("html", EnumC22707wp.f160602b), TuplesKt.m150704a("native", EnumC22707wp.f160603c));

    @Nullable
    /* JADX INFO: renamed from: a */
    public static EnumC22707wp m142810a(@NotNull Map headers) {
        Intrinsics.m151744j(headers, "headers");
        return f161024a.get(kb0.m138112a(headers, rd0.f157685v));
    }
}
