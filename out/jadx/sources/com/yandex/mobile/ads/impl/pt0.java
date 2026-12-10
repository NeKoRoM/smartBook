package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationData;
import com.monetization.ads.mediation.banner.C17673c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class pt0 implements InterfaceC21734hh {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<String> f156867a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final MediationData f156868b;

    public pt0(@NotNull C21976l7<String> adResponse, @NotNull MediationData mediationData) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(mediationData, "mediationData");
        this.f156867a = adResponse;
        this.f156868b = mediationData;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21734hh
    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC21674gh mo137011a(@NotNull C21409ch loadController) {
        Intrinsics.m151744j(loadController, "loadController");
        return new C17673c(loadController, this.f156867a, this.f156868b);
    }
}
