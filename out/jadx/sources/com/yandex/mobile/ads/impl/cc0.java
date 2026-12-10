package com.yandex.mobile.ads.impl;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class cc0 implements Callable<bc0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f150929a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ec0 f150930b;

    public cc0(@NotNull String checkHost, @NotNull InterfaceC22335qq defaultHostAccessChecker, @NotNull ec0 hostAccessCheckerProvider) {
        Intrinsics.m151744j(checkHost, "checkHost");
        Intrinsics.m151744j(defaultHostAccessChecker, "defaultHostAccessChecker");
        Intrinsics.m151744j(hostAccessCheckerProvider, "hostAccessCheckerProvider");
        this.f150929a = checkHost;
        this.f150930b = hostAccessCheckerProvider;
    }

    @Override // java.util.concurrent.Callable
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bc0 call() {
        boolean zMo138335a = this.f150930b.m135754a().mo138335a(this.f150929a);
        dl0.m135495a(new Object[0]);
        return new bc0(zMo138335a);
    }
}
