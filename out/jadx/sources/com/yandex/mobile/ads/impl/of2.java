package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.player.content.VideoPlayer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class of2 implements InterfaceC22905zr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final VideoPlayer f156301a;

    public of2(@NotNull VideoPlayer videoPlayer) {
        Intrinsics.m151744j(videoPlayer, "videoPlayer");
        this.f156301a = videoPlayer;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    /* JADX INFO: renamed from: a */
    public final void mo136788a(@Nullable n72 n72Var) {
        this.f156301a.setVideoPlayerListener(n72Var != null ? new pf2(n72Var) : null);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof of2) && Intrinsics.m151739e(this.f156301a, ((of2) obj).f156301a);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final long getVideoDuration() {
        return this.f156301a.getVideoDuration();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final long getVideoPosition() {
        return this.f156301a.getVideoPosition();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final float getVolume() {
        return this.f156301a.getVolume();
    }

    public final int hashCode() {
        return this.f156301a.hashCode();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final void pauseVideo() {
        this.f156301a.pauseVideo();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final void prepareVideo() {
        this.f156301a.prepareVideo();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22905zr
    public final void resumeVideo() {
        this.f156301a.resumeVideo();
    }

    @NotNull
    public final String toString() {
        return "YandexVideoPlayerAdapter(videoPlayer=" + this.f156301a + ")";
    }
}
