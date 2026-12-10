package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class vo1 implements d90 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f160030a;

    public vo1(@NotNull lo1 sdkEnvironmentModule) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        this.f160030a = sdkEnvironmentModule;
    }

    @Override // com.yandex.mobile.ads.impl.d90
    @NotNull
    /* JADX INFO: renamed from: a */
    public final c90<fl0> mo135289a(@NotNull i90<fl0> loadController) {
        Intrinsics.m151744j(loadController, "loadController");
        return new po1(loadController, this.f160030a);
    }

    @Override // com.yandex.mobile.ads.impl.d90
    @NotNull
    /* JADX INFO: renamed from: b */
    public final c90<nl1> mo135290b(@NotNull i90<nl1> loadController) {
        Intrinsics.m151744j(loadController, "loadController");
        return new po1(loadController, this.f160030a);
    }

    @Override // com.yandex.mobile.ads.impl.d90
    @NotNull
    /* JADX INFO: renamed from: c */
    public final c90<C22826yd> mo135291c(@NotNull i90<C22826yd> loadController) {
        Intrinsics.m151744j(loadController, "loadController");
        return new po1(loadController, this.f160030a);
    }
}
