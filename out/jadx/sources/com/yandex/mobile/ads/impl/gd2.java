package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.playback.model.AdPodInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class gd2 implements AdPodInfo {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final e52 f152759a;

    public gd2(@NotNull e52 adPodInfo) {
        Intrinsics.m151744j(adPodInfo, "adPodInfo");
        this.f152759a = adPodInfo;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gd2) && Intrinsics.m151739e(this.f152759a, ((gd2) obj).f152759a);
    }

    @Override // com.yandex.mobile.ads.video.playback.model.AdPodInfo
    public final int getAdPosition() {
        return this.f152759a.m135698a();
    }

    @Override // com.yandex.mobile.ads.video.playback.model.AdPodInfo
    public final int getAdsCount() {
        return this.f152759a.m135699b();
    }

    public final int hashCode() {
        return this.f152759a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "YandexAdPodInfo(adPodInfo=" + this.f152759a + ")";
    }
}
