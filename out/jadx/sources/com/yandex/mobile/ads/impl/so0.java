package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class so0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f158414a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public final void m140793a() {
        this.f158414a.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m140794a(@NotNull on1.RunnableC22198a runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        this.f158414a.postDelayed(runnable, 50L);
    }

    /* JADX INFO: renamed from: a */
    public final void m140795a(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        this.f158414a.post(runnable);
    }
}
