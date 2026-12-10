package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class v21 implements InterfaceC21624fr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21409ch f159700a;

    public v21(@NotNull C21409ch adViewController) {
        Intrinsics.m151744j(adViewController, "adViewController");
        this.f159700a = adViewController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    /* JADX INFO: renamed from: a */
    public final void mo133658a(@Nullable AdImpressionData adImpressionData) {
        this.f159700a.mo134931a(adImpressionData);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void closeNativeAd() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onAdClicked() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onLeftApplication() {
        this.f159700a.onLeftApplication();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onReturnedToApplication() {
        this.f159700a.onReturnedToApplication();
    }
}
