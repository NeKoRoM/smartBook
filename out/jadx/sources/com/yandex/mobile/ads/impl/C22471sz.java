package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sz */
/* JADX INFO: loaded from: classes13.dex */
public final class C22471sz {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static InterfaceC21823iy m140897a(@NotNull k11 nativeAdPrivate, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull C22077mm clickConnector, @NotNull hj1 reporter) {
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(clickConnector, "clickConnector");
        Intrinsics.m151744j(reporter, "reporter");
        if (!(nativeAdPrivate instanceof ht1)) {
            return new h01(nativeAdPrivate, contentCloseListener, nativeAdEventListener, clickConnector, reporter, new kz0(), new l11(), new C21732hf(l11.m138359a(nativeAdPrivate)));
        }
        ht1 ht1Var = (ht1) nativeAdPrivate;
        return new gt1(ht1Var, contentCloseListener, nativeAdEventListener, clickConnector, reporter, new kz0(), new l11(), new C21732hf(l11.m138361b(ht1Var)));
    }
}
