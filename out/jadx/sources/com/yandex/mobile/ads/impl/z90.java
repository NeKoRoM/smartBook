package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class z90 implements InterfaceC21823iy<ExtendedNativeAdView> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private InterfaceC21823iy<ExtendedNativeAdView> f161853a;

    public z90(@NotNull k11 nativeAdPrivate, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull C22077mm clickConnector, @NotNull hj1 reporter, @NotNull InterfaceC21823iy<ExtendedNativeAdView> divKitAdBinder) {
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(clickConnector, "clickConnector");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(divKitAdBinder, "divKitAdBinder");
        this.f161853a = divKitAdBinder;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(ViewGroup viewGroup) {
        ExtendedNativeAdView fullscreenNativeAdView = (ExtendedNativeAdView) viewGroup;
        Intrinsics.m151744j(fullscreenNativeAdView, "fullscreenNativeAdView");
        this.f161853a.mo133662a(fullscreenNativeAdView);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        this.f161853a.mo133663c();
    }
}
