package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class h31 implements c01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final m41.InterfaceC22042b f153076a;

    public h31(@NotNull m41.InterfaceC22042b responseCreationListener) {
        Intrinsics.m151744j(responseCreationListener, "responseCreationListener");
        this.f153076a = responseCreationListener;
    }

    @Override // com.yandex.mobile.ads.impl.c01
    /* JADX INFO: renamed from: a */
    public final void mo133686a(@NotNull e31 sliderAd) {
        Intrinsics.m151744j(sliderAd, "sliderAd");
        this.f153076a.mo133849a(sliderAd);
    }

    @Override // com.yandex.mobile.ads.impl.c01
    /* JADX INFO: renamed from: a */
    public final void mo133687a(@NotNull k11 nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        this.f153076a.mo133849a(nativeAd);
    }

    @Override // com.yandex.mobile.ads.impl.c01
    /* JADX INFO: renamed from: a */
    public final void mo133688a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        this.f153076a.mo133850a(error);
    }

    @Override // com.yandex.mobile.ads.impl.c01
    /* JADX INFO: renamed from: a */
    public final void mo133689a(@NotNull ArrayList nativeAds) {
        Intrinsics.m151744j(nativeAds, "nativeAds");
        this.f153076a.mo133850a(C22485t6.m141014v());
    }
}
