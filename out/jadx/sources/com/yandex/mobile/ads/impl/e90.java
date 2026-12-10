package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class e90 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f151877a;

    public e90(@NotNull lo1 sdkEnvironmentModule) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        this.f151877a = sdkEnvironmentModule;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final d90 m135731a(@NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        MediationData mediationDataM138396B = adResponse.m138396B();
        if (mediationDataM138396B != null) {
            return new st0(adResponse, mediationDataM138396B);
        }
        return EnumC22707wp.f160603c == adResponse.m138433v() ? new sp1(this.f151877a) : new vo1(this.f151877a);
    }
}
