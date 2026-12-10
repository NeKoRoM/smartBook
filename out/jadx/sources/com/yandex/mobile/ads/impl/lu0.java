package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class lu0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final r32 f155235a;

    public lu0(@NotNull r32 versionParser) {
        Intrinsics.m151744j(versionParser, "versionParser");
        this.f155235a = versionParser;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m138656a(@NotNull String current, @Nullable String str) {
        Intrinsics.m151744j(current, "current");
        if (str == null || StringsKt.m158041n0(str)) {
            return true;
        }
        this.f155235a.getClass();
        q32 q32VarM140232a = r32.m140232a(current);
        if (q32VarM140232a == null) {
            return true;
        }
        this.f155235a.getClass();
        q32 q32VarM140232a2 = r32.m140232a(str);
        return q32VarM140232a2 == null || q32VarM140232a.compareTo(q32VarM140232a2) >= 0;
    }
}
