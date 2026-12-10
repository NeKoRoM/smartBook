package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class hw1 implements InterfaceC21624fr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21624fr f153336a;

    public hw1(@NotNull InterfaceC21624fr nativeAdEventListener) {
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        this.f153336a = nativeAdEventListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    /* JADX INFO: renamed from: a */
    public final void mo133658a(@Nullable AdImpressionData adImpressionData) {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void closeNativeAd() {
        this.f153336a.closeNativeAd();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onAdClicked() {
        this.f153336a.onAdClicked();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onLeftApplication() {
        this.f153336a.onLeftApplication();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onReturnedToApplication() {
        this.f153336a.onReturnedToApplication();
    }
}
