package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class cv1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22680wa f151155a;

    public cv1(@NotNull C22680wa advertiserPresentController) {
        Intrinsics.m151744j(advertiserPresentController, "advertiserPresentController");
        this.f151155a = advertiserPresentController;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final bv1 m135085a(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        if (videoAdInfo.m137224f() != null) {
            return bv1.f150662c;
        }
        return this.f151155a.m142377a() ? bv1.f150663d : bv1.f150661b;
    }
}
