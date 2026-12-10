package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
final class wq1 implements vq1 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ao0 f160620b;

    public wq1(@NotNull ao0 localStorage) {
        Intrinsics.m151744j(localStorage, "localStorage");
        this.f160620b = localStorage;
    }

    @Override // com.yandex.mobile.ads.impl.vq1
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo142215a() {
        return this.f160620b.mo134058d("ServerSideClientIP");
    }

    @Override // com.yandex.mobile.ads.impl.vq1
    /* JADX INFO: renamed from: a */
    public final void mo142216a(@Nullable String str) {
        this.f160620b.mo134051a("ServerSideClientIP", str);
    }
}
