package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b40 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f150198a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f150199b;

    public b40(@NotNull String type, @NotNull String value) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(value, "value");
        this.f150198a = type;
        this.f150199b = value;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m134195a() {
        return this.f150198a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m134196b() {
        return this.f150199b;
    }
}
