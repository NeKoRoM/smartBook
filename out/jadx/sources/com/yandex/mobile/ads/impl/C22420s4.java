package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s4 */
/* JADX INFO: loaded from: classes13.dex */
public final class C22420s4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashMap f158189a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final LinkedHashMap f158190b = new LinkedHashMap();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22107n4 m140611a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return (C22107n4) this.f158189a.get(videoAd);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final tj0 m140612a(@NotNull C22107n4 adInfo) {
        Intrinsics.m151744j(adInfo, "adInfo");
        return (tj0) this.f158190b.get(adInfo);
    }

    /* JADX INFO: renamed from: a */
    public final void m140613a(@NotNull C22107n4 adInfo, @NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(adInfo, "adInfo");
        this.f158189a.put(videoAd, adInfo);
        this.f158190b.put(adInfo, videoAd);
    }
}
