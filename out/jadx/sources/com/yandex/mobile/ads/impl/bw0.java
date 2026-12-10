package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class bw0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final cw0 f150666a;

    public bw0(@NotNull cw0 mobileAdsExecutorProvider) {
        Intrinsics.m151744j(mobileAdsExecutorProvider, "mobileAdsExecutorProvider");
        this.f150666a = mobileAdsExecutorProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m134634a(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        this.f150666a.m135092a().execute(runnable);
    }

    /* JADX INFO: renamed from: b */
    public final void m134635b(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        this.f150666a.m135093b().execute(runnable);
    }
}
