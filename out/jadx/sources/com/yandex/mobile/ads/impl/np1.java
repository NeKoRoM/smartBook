package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class np1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f155981a;

    public np1(@NotNull lo1 sdkEnvironmentModule) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        this.f155981a = sdkEnvironmentModule;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final n01 m139214a(@NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        iq1 iq1Var = new iq1();
        en1 en1Var = new en1();
        lo1 lo1Var = this.f155981a;
        return new n01(new fn1(adResponse), en1Var, iq1Var, new fp1(lo1Var, adResponse, new vs0(lo1Var, adResponse), new ss0(), new us0(), new ts0()), new zp1());
    }
}
