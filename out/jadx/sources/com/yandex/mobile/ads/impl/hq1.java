package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class hq1 implements InterfaceC22905zr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vf1 f153302a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final yc1 f153303b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final l72 f153304c;

    public hq1(@NotNull mf1 progressProvider, @NotNull yc1 playerVolumeController, @NotNull l72 eventsController) {
        Intrinsics.m151744j(progressProvider, "progressProvider");
        Intrinsics.m151744j(playerVolumeController, "playerVolumeController");
        Intrinsics.m151744j(eventsController, "eventsController");
        this.f153302a = progressProvider;
        this.f153303b = playerVolumeController;
        this.f153304c = eventsController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    /* JADX INFO: renamed from: a */
    public final void mo136788a(@Nullable n72 n72Var) {
        this.f153304c.m138492a(n72Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final long getVideoDuration() {
        return this.f153302a.mo138808a().m134316b();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final long getVideoPosition() {
        return this.f153302a.mo138808a().m134317c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final float getVolume() {
        Float fM143175a = this.f153303b.m143175a();
        if (fM143175a != null) {
            return fM143175a.floatValue();
        }
        return 0.0f;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final void pauseVideo() {
        this.f153304c.onVideoPaused();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final void prepareVideo() {
        this.f153304c.onVideoPrepared();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final void resumeVideo() {
        this.f153304c.onVideoResumed();
    }
}
