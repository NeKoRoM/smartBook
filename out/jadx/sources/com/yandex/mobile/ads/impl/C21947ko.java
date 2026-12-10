package com.yandex.mobile.ads.impl;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ko */
/* JADX INFO: loaded from: classes10.dex */
public final class C21947ko {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static C22258po m138294a(@NotNull k11 nativeAd, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull InterfaceC21823iy adTypeSpecificBinder, @NotNull hj1 reporter) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(adTypeSpecificBinder, "adTypeSpecificBinder");
        Intrinsics.m151744j(reporter, "reporter");
        C21563er adAssets = nativeAd.getAdAssets();
        return new C22258po(new aa0(nativeAd, contentCloseListener, nativeAdEventListener, reporter, new C21732hf(CollectionsKt.m151042n()), new jz0()), new C22050mb(adAssets, new i01()), new gr0(adAssets, new wz0()), new ch1(adAssets, new dh1(), new gz0(), new wz0()), adTypeSpecificBinder);
    }
}
