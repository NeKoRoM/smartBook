package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class gq1 implements InterfaceC22905zr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final uf1 f152893a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final xc1 f152894b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final m72 f152895c;

    public gq1(@NotNull lf1 progressProvider, @NotNull xc1 playerVolumeController, @NotNull m72 eventsController) {
        Intrinsics.m151744j(progressProvider, "progressProvider");
        Intrinsics.m151744j(playerVolumeController, "playerVolumeController");
        Intrinsics.m151744j(eventsController, "eventsController");
        this.f152893a = progressProvider;
        this.f152894b = playerVolumeController;
        this.f152895c = eventsController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    /* JADX INFO: renamed from: a */
    public final void mo136788a(@Nullable n72 n72Var) {
        this.f152895c.m138813a(n72Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final long getVideoDuration() {
        return this.f152893a.mo138392a().m134869b();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final long getVideoPosition() {
        return this.f152893a.mo138392a().m134870c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final float getVolume() {
        Float fM142705a = this.f152894b.m142705a();
        if (fM142705a != null) {
            return fM142705a.floatValue();
        }
        return 0.0f;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final void pauseVideo() {
        this.f152895c.onVideoPaused();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final void prepareVideo() {
        this.f152895c.onVideoPrepared();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final void resumeVideo() {
        this.f152895c.onVideoResumed();
    }
}
