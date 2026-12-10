package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t4 */
/* JADX INFO: loaded from: classes13.dex */
public final class C22481t4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashMap f158618a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final LinkedHashMap f158619b = new LinkedHashMap();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22162o4 m140965a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return (C22162o4) this.f158618a.get(videoAd);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final tj0 m140966a(@NotNull C22162o4 adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        return (tj0) this.f158619b.get(adInfo);
    }

    /* JADX INFO: renamed from: a */
    public final void m140967a(@NotNull C22162o4 adInfo, @NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(adInfo, "adInfo");
        this.f158618a.put(videoAd, adInfo);
        this.f158619b.put(adInfo, videoAd);
    }
}
