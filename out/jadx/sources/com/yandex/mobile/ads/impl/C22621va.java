package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.va */
/* JADX INFO: loaded from: classes10.dex */
public final class C22621va {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i42<tj0> f159832a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22680wa f159833b;

    public C22621va(@NotNull i42<tj0> videoAdInfo, @NotNull C22680wa advertiserPresentController) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(advertiserPresentController, "advertiserPresentController");
        this.f159832a = videoAdInfo;
        this.f159833b = advertiserPresentController;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC22548ua m141965a() {
        bv1 bv1VarM135085a = new cv1(this.f159833b).m135085a(this.f159832a);
        mu1 mu1VarM137224f = this.f159832a.m137224f();
        if (bv1.f150662c != bv1VarM135085a || mu1VarM137224f == null) {
            return bv1.f150663d == bv1VarM135085a ? new q10() : new C21957kw();
        }
        return new lu1(mu1VarM137224f);
    }
}
