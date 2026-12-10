package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class ro0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final so0 f157858a = new so0();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ux1 f157859b = new ux1();

    /* JADX INFO: renamed from: a */
    public final void m140429a() {
        this.f157858a.m140793a();
    }

    /* JADX INFO: renamed from: a */
    public final void m140430a(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        this.f157859b.getClass();
        if (ux1.m141797a()) {
            runnable.run();
        } else {
            this.f157858a.m140795a(runnable);
        }
    }
}
