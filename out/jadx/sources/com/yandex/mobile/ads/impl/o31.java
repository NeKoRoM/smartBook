package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class o31 implements InterfaceC21624fr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21639g1 f156157a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final u90 f156158b;

    public o31(@NotNull C22157o1 adActivityListener, @NotNull u90 fullscreenAdtuneCloseEnabledProvider) {
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(fullscreenAdtuneCloseEnabledProvider, "fullscreenAdtuneCloseEnabledProvider");
        this.f156157a = adActivityListener;
        this.f156158b = fullscreenAdtuneCloseEnabledProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    /* JADX INFO: renamed from: a */
    public final void mo133658a(@Nullable AdImpressionData adImpressionData) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("impression_data_key", adImpressionData);
        this.f156157a.mo136517a(16, bundle);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void closeNativeAd() {
        if (this.f156158b.m141376a()) {
            this.f156157a.mo136515a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onAdClicked() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onLeftApplication() {
        this.f156157a.mo136517a(17, null);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onReturnedToApplication() {
        this.f156157a.mo136517a(18, null);
    }
}
