package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class rp1 implements g31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f157875a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f157876b;

    public rp1(@NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f157875a = sdkEnvironmentModule;
        this.f157876b = adConfiguration;
    }

    @Override // com.yandex.mobile.ads.impl.g31
    @NotNull
    /* JADX INFO: renamed from: a */
    public final f31 mo135074a(@NotNull a11 nativeAdLoadManager) {
        Intrinsics.m151744j(nativeAdLoadManager, "nativeAdLoadManager");
        lo1 lo1Var = this.f157875a;
        return new qp1(lo1Var, nativeAdLoadManager, this.f157876b, new np1(lo1Var));
    }
}
