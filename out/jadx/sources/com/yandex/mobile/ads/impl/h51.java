package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class h51 implements b52<v51> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final f51 f153084a;

    public h51(@NotNull f51 videoPlayer) {
        Intrinsics.m151744j(videoPlayer, "videoPlayer");
        this.f153084a = videoPlayer;
    }

    @Override // com.yandex.mobile.ads.impl.b52
    /* JADX INFO: renamed from: a */
    public final void mo134220a() {
        this.f153084a.mo136091a();
    }

    @Override // com.yandex.mobile.ads.impl.b52
    /* JADX INFO: renamed from: a */
    public final void mo134221a(@NotNull i42<v51> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f153084a.mo136095a(videoAdInfo.m137222d());
    }

    @Override // com.yandex.mobile.ads.impl.b52
    /* JADX INFO: renamed from: a */
    public final void mo134222a(@Nullable t42 t42Var) {
        this.f153084a.mo136094a(t42Var);
    }

    @Override // com.yandex.mobile.ads.impl.b52
    /* JADX INFO: renamed from: b */
    public final long mo134223b() {
        return this.f153084a.mo136097b();
    }

    @Override // com.yandex.mobile.ads.impl.b52
    /* JADX INFO: renamed from: c */
    public final void mo134224c() {
        this.f153084a.mo136098c();
    }

    @Override // com.yandex.mobile.ads.impl.b52
    public final long getAdPosition() {
        return this.f153084a.getAdPosition();
    }

    @Override // com.yandex.mobile.ads.impl.b52
    public final float getVolume() {
        return this.f153084a.getVolume();
    }

    @Override // com.yandex.mobile.ads.impl.b52
    public final boolean isPlayingAd() {
        return this.f153084a.isPlayingAd();
    }

    @Override // com.yandex.mobile.ads.impl.b52
    public final void pauseAd() {
        this.f153084a.pauseAd();
    }

    @Override // com.yandex.mobile.ads.impl.b52
    public final void resumeAd() {
        this.f153084a.resumeAd();
    }
}
