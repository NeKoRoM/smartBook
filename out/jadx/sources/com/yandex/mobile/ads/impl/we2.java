package com.yandex.mobile.ads.impl;

import android.app.Activity;
import com.yandex.mobile.ads.common.AdInfo;
import com.yandex.mobile.ads.rewarded.RewardedAd;
import com.yandex.mobile.ads.rewarded.RewardedAdEventListener;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class we2 implements RewardedAd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22519tr f160497a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final fd2 f160498b;

    public we2(@NotNull InterfaceC22519tr coreRewardedAd, @NotNull fd2 adInfoConverter) {
        Intrinsics.m151744j(coreRewardedAd, "coreRewardedAd");
        Intrinsics.m151744j(adInfoConverter, "adInfoConverter");
        this.f160497a = coreRewardedAd;
        this.f160498b = adInfoConverter;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof we2) && Intrinsics.m151739e(((we2) obj).f160497a, this.f160497a);
    }

    @Override // com.yandex.mobile.ads.rewarded.RewardedAd
    @NotNull
    public final AdInfo getInfo() {
        fd2 fd2Var = this.f160498b;
        C21684gq info = this.f160497a.getInfo();
        fd2Var.getClass();
        return fd2.m136140a(info);
    }

    public final int hashCode() {
        return this.f160497a.hashCode();
    }

    @Override // com.yandex.mobile.ads.rewarded.RewardedAd
    public final void setAdEventListener(@Nullable RewardedAdEventListener rewardedAdEventListener) {
        this.f160497a.mo141130a(new xe2(rewardedAdEventListener));
    }

    @Override // com.yandex.mobile.ads.rewarded.RewardedAd
    public final void show(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.f160497a.show(activity);
    }
}
