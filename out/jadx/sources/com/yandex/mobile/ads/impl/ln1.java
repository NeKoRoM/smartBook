package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class ln1 implements InterfaceC21734hh {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f155195a;

    public ln1(@NotNull lo1 sdkEnvironmentModule) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        this.f155195a = sdkEnvironmentModule;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21734hh
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC21674gh mo137011a(@NotNull C21409ch loadController) {
        Intrinsics.m151744j(loadController, "loadController");
        lo1 lo1Var = this.f155195a;
        C21645g3 c21645g3M134469e = loadController.m134469e();
        C21546eh c21546eh = new C21546eh();
        nn1 nn1Var = new nn1(lo1Var, c21645g3M134469e, loadController);
        return new kn1(loadController, lo1Var, c21645g3M134469e, c21546eh, nn1Var, new to1(c21645g3M134469e, c21546eh, nn1Var), new in1(c21645g3M134469e));
    }
}
