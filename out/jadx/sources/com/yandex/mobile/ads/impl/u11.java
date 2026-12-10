package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class u11 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f159067a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f159068b;

    public u11(@NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f159067a = sdkEnvironmentModule;
        this.f159068b = adConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final g31 m141273a(@NotNull C21976l7<s11> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        MediationData mediationDataM138396B = adResponse.m138396B();
        return mediationDataM138396B != null ? new cu0(adResponse, mediationDataM138396B) : new rp1(this.f159067a, this.f159068b);
    }
}
