package com.yandex.mobile.ads.impl;

import android.app.Activity;
import com.yandex.mobile.ads.common.AdInfo;
import com.yandex.mobile.ads.interstitial.InterstitialAd;
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class he2 implements InterstitialAd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21292ar f153189a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final fd2 f153190b;

    public he2(@NotNull InterfaceC21292ar coreInterstitialAd, @NotNull fd2 adInfoConverter) {
        Intrinsics.m151744j(coreInterstitialAd, "coreInterstitialAd");
        Intrinsics.m151744j(adInfoConverter, "adInfoConverter");
        this.f153189a = coreInterstitialAd;
        this.f153190b = adInfoConverter;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof he2) && Intrinsics.m151739e(((he2) obj).f153189a, this.f153189a);
    }

    @Override // com.yandex.mobile.ads.interstitial.InterstitialAd
    @NotNull
    public final AdInfo getInfo() {
        fd2 fd2Var = this.f153190b;
        C21684gq info = this.f153189a.getInfo();
        fd2Var.getClass();
        return fd2.m136140a(info);
    }

    public final int hashCode() {
        return this.f153189a.hashCode();
    }

    @Override // com.yandex.mobile.ads.interstitial.InterstitialAd
    public final void setAdEventListener(@Nullable InterstitialAdEventListener interstitialAdEventListener) {
        this.f153189a.mo134079a(new ie2(interstitialAdEventListener));
    }

    @Override // com.yandex.mobile.ads.interstitial.InterstitialAd
    public final void show(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.f153189a.show(activity);
    }
}
