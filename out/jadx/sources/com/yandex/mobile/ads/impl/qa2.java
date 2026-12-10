package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class qa2 implements sj1<ka2> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22874z4 f157231a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final sj1<ka2> f157232b;

    public qa2(@NotNull C22874z4 adLoadingPhasesManager, @NotNull sj1<ka2> requestListener) {
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(requestListener, "requestListener");
        this.f157231a = adLoadingPhasesManager;
        this.f157232b = requestListener;
    }

    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a */
    public final void mo135243a(@NotNull b42 error) {
        Intrinsics.m151744j(error, "error");
        this.f157231a.m143497a(EnumC22809y4.f161274u);
        this.f157232b.mo135243a(error);
    }

    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a */
    public final void mo135244a(ka2 ka2Var) {
        ka2 vmap = ka2Var;
        Intrinsics.m151744j(vmap, "vmap");
        this.f157231a.m143497a(EnumC22809y4.f161274u);
        this.f157232b.mo135244a(vmap);
    }
}
