package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class zq1 implements yq1 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ao0 f161993b;

    public zq1(@NotNull ao0 localStorage) {
        Intrinsics.m151744j(localStorage, "localStorage");
        this.f161993b = localStorage;
    }

    @Override // com.yandex.mobile.ads.impl.yq1
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo143311a() {
        return this.f161993b.mo134058d("SessionData");
    }

    @Override // com.yandex.mobile.ads.impl.yq1
    /* JADX INFO: renamed from: a */
    public final void mo143312a(@Nullable String str) {
        this.f161993b.mo134051a("SessionData", str);
    }
}
