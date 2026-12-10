package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ce2 implements InterfaceC22776xq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InstreamAdPlayer f150948a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ge2 f150949b;

    public ce2(@NotNull InstreamAdPlayer instreamAdPlayer, @NotNull ge2 videoAdAdapterCache) {
        Intrinsics.m151744j(instreamAdPlayer, "instreamAdPlayer");
        Intrinsics.m151744j(videoAdAdapterCache, "videoAdAdapterCache");
        this.f150948a = instreamAdPlayer;
        this.f150949b = videoAdAdapterCache;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: a */
    public final long mo134883a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f150949b.m136678a(videoAd).getDuration();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: a */
    public final void mo134884a(@Nullable ai0 ai0Var) {
        this.f150948a.setInstreamAdPlayerListener(ai0Var != null ? new ee2(ai0Var, this.f150949b, new de2()) : null);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: a */
    public final void mo134885a(@NotNull tj0 videoAd, float f3) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f150948a.setVolume(this.f150949b.m136678a(videoAd), f3);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: b */
    public final long mo134886b(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f150948a.getAdPosition(this.f150949b.m136678a(videoAd));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: c */
    public final void mo134887c(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f150948a.playAd(this.f150949b.m136678a(videoAd));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: d */
    public final void mo134888d(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f150948a.prepareAd(this.f150949b.m136678a(videoAd));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: e */
    public final void mo134889e(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f150948a.releaseAd(this.f150949b.m136678a(videoAd));
        this.f150949b.m136679b(videoAd);
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof ce2) && Intrinsics.m151739e(((ce2) obj).f150948a, this.f150948a);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: f */
    public final void mo134890f(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f150948a.pauseAd(this.f150949b.m136678a(videoAd));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: g */
    public final void mo134891g(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f150948a.resumeAd(this.f150949b.m136678a(videoAd));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: h */
    public final void mo134892h(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f150948a.skipAd(this.f150949b.m136678a(videoAd));
    }

    public final int hashCode() {
        return this.f150948a.hashCode();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: i */
    public final void mo134893i(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f150948a.stopAd(this.f150949b.m136678a(videoAd));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: j */
    public final boolean mo134894j(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f150948a.isPlayingAd(this.f150949b.m136678a(videoAd));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: k */
    public final float mo134895k(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f150948a.getVolume(this.f150949b.m136678a(videoAd));
    }
}
