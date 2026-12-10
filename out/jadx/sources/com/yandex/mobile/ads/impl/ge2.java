package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.playback.model.VideoAd;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ge2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ConcurrentHashMap<tj0, VideoAd> f152771a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ConcurrentHashMap<VideoAd, tj0> f152772b = new ConcurrentHashMap<>();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final tj0 m136677a(@NotNull VideoAd yandexVideoAd) {
        Intrinsics.m151744j(yandexVideoAd, "yandexVideoAd");
        tj0 tj0Var = this.f152772b.get(yandexVideoAd);
        if (tj0Var == null) {
            tk0.m141121a("Incorrect state exception. Released VideoAd usage detected inside InstreamAdPlayerListener. Please, check your InStream callbacks notification order.", new Object[0]);
        }
        return tj0Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final VideoAd m136678a(@NotNull tj0 coreVideoAd) {
        Intrinsics.m151744j(coreVideoAd, "coreVideoAd");
        VideoAd videoAd = this.f152771a.get(coreVideoAd);
        if (videoAd != null) {
            return videoAd;
        }
        kf2 kf2Var = new kf2(coreVideoAd, new j42());
        this.f152771a.put(coreVideoAd, kf2Var);
        this.f152772b.put(kf2Var, coreVideoAd);
        return kf2Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m136679b(@NotNull tj0 coreVideoAd) {
        Intrinsics.m151744j(coreVideoAd, "coreVideoAd");
        this.f152771a.remove(coreVideoAd);
    }

    /* JADX INFO: renamed from: b */
    public final void m136680b(@NotNull VideoAd videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f152772b.remove(videoAd);
    }
}
