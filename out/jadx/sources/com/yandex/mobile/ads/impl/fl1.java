package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class fl1 implements InterfaceC22348r1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wl1 f152459a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final gl1 f152460b;

    public fl1(@NotNull InterfaceC21639g1 adActivityListener, @NotNull wl1 closeVerificationController, @NotNull gl1 rewardController) {
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(closeVerificationController, "closeVerificationController");
        Intrinsics.m151744j(rewardController, "rewardController");
        this.f152459a = closeVerificationController;
        this.f152460b = rewardController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22348r1
    /* JADX INFO: renamed from: b */
    public final void mo135872b() {
        this.f152459a.m142466a();
        this.f152460b.m136748a();
    }
}
