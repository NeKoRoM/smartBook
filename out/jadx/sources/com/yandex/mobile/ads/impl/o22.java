package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class o22 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f156152a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22874z4 f156153b;

    public o22(@NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        this.f156152a = adConfiguration;
        this.f156153b = adLoadingPhasesManager;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final n22 m139340a(@NotNull Context context, @NotNull u22 configuration, @NotNull w22 requestListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(requestListener, "requestListener");
        k22 k22Var = new k22(configuration, new C22732x6(configuration.m141338a()));
        C21645g3 c21645g3 = this.f156152a;
        return new n22(context, c21645g3, configuration, this.f156153b, k22Var, requestListener, new d62(context, c21645g3, k22Var));
    }
}
