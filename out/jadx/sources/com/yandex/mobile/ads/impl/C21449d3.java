package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d3 */
/* JADX INFO: loaded from: classes13.dex */
public final class C21449d3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21639g1 f151275a;

    public C21449d3(@NotNull C22157o1 adActivityListener) {
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        this.f151275a = adActivityListener;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC22348r1 m135209a(@NotNull C21976l7<?> adResponse, @NotNull wl1 closeVerificationController) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(closeVerificationController, "closeVerificationController");
        if (adResponse.m138425n() != EnumC21747hq.f153293f) {
            return new el0();
        }
        InterfaceC21639g1 interfaceC21639g1 = this.f151275a;
        return new fl1(interfaceC21639g1, closeVerificationController, new gl1(interfaceC21639g1));
    }
}
