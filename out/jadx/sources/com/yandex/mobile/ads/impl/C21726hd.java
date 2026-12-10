package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hd */
/* JADX INFO: loaded from: classes10.dex */
public final class C21726hd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Map<EnumC22311qd, String> f153159a = MapsKt.m151210o(TuplesKt.m150704a(EnumC22311qd.f157260c, "Network error"), TuplesKt.m150704a(EnumC22311qd.f157261d, "Invalid response"), TuplesKt.m150704a(EnumC22311qd.f157259b, "Unknown"));

    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m136967a(@Nullable EnumC22311qd enumC22311qd) {
        String str = f153159a.get(enumC22311qd);
        return str == null ? "Unknown" : str;
    }
}
