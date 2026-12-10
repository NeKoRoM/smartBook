package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class js1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f154278a = new Object();

    /* JADX INFO: renamed from: b */
    private boolean f154279b;

    /* JADX INFO: renamed from: a */
    public final void m137831a(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        synchronized (this.f154278a) {
            if (this.f154279b) {
                return;
            }
            this.f154279b = true;
            Unit unit = Unit.f175455a;
            runnable.run();
        }
    }
}
