package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d4 */
/* JADX INFO: loaded from: classes8.dex */
public final class C21450d4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i42<tj0> f151287a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final rj0 f151288b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final v52 f151289c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final n82 f151290d;

    public C21450d4(@NotNull i42 videoAdInfo, @NotNull rj0 playbackController, @NotNull hf0 imageProvider, @NotNull v52 statusController, @NotNull o82 videoTracker) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(playbackController, "playbackController");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(statusController, "statusController");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        this.f151287a = videoAdInfo;
        this.f151288b = playbackController;
        this.f151289c = statusController;
        this.f151290d = videoTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final rj0 m135221a() {
        return this.f151288b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final v52 m135222b() {
        return this.f151289c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final i42<tj0> m135223c() {
        return this.f151287a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final n82 m135224d() {
        return this.f151290d;
    }
}
