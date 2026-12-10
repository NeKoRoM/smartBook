package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dh */
/* JADX INFO: loaded from: classes.dex */
public final class C21479dh {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f151515a;

    public C21479dh(@NotNull lo1 sdkEnvironmentModule) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        this.f151515a = sdkEnvironmentModule;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC21734hh m135466a(@NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        MediationData mediationDataM138396B = adResponse.m138396B();
        if (mediationDataM138396B != null) {
            return new pt0(adResponse, mediationDataM138396B);
        }
        return EnumC22707wp.f160603c == adResponse.m138433v() ? new pp1(this.f151515a) : new ln1(this.f151515a);
    }
}
