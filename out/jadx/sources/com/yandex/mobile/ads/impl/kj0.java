package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAdBreak;
import com.yandex.mobile.ads.instream.InstreamAdBreakEventListener;
import com.yandex.mobile.ads.instream.inroll.Inroll;
import com.yandex.mobile.ads.instream.pauseroll.Pauseroll;
import com.yandex.mobile.ads.instream.player.p358ad.InstreamAdPlayer;
import com.yandex.mobile.ads.instream.player.p358ad.InstreamAdView;
import com.yandex.mobile.ads.video.playback.VideoAdPlaybackListener;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class kj0 implements Inroll, Pauseroll {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ap0 f154673a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ge2 f154674b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hh0 f154675c;

    public /* synthetic */ kj0(ap0 ap0Var) {
        this(ap0Var, new ge2(), new hh0());
    }

    @JvmOverloads
    public kj0(@NotNull ap0 manualAdBreakPlaybackController, @NotNull ge2 videoAdAdapterCache, @NotNull hh0 updateCreativeUiElementsListener) {
        Intrinsics.m151744j(manualAdBreakPlaybackController, "manualAdBreakPlaybackController");
        Intrinsics.m151744j(videoAdAdapterCache, "videoAdAdapterCache");
        Intrinsics.m151744j(updateCreativeUiElementsListener, "updateCreativeUiElementsListener");
        this.f154673a = manualAdBreakPlaybackController;
        this.f154674b = videoAdAdapterCache;
        this.f154675c = updateCreativeUiElementsListener;
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    @NotNull
    public final InstreamAdBreak getInstreamAdBreak() {
        return new wd2(this.f154673a.m134068a());
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void invalidate() {
        this.f154673a.m134073b();
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void pause() {
        this.f154673a.m134074c();
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void play(@NotNull InstreamAdView instreamAdView) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        this.f154673a.m134069a(instreamAdView);
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void prepare(@NotNull InstreamAdPlayer instreamAdPlayer) {
        Intrinsics.m151744j(instreamAdPlayer, "instreamAdPlayer");
        this.f154673a.m134070a(new ce2(instreamAdPlayer, this.f154674b));
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void resume() {
        this.f154673a.m134075d();
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void setListener(@Nullable InstreamAdBreakEventListener instreamAdBreakEventListener) {
        this.f154673a.m134071a(instreamAdBreakEventListener != null ? new xd2(instreamAdBreakEventListener) : null);
    }

    @Override // com.yandex.mobile.ads.instream.inroll.Inroll, com.yandex.mobile.ads.instream.pauseroll.Pauseroll
    public final void setVideoAdPlaybackListener(@Nullable VideoAdPlaybackListener videoAdPlaybackListener) {
        this.f154673a.m134072a(new C22641vo(CollectionsKt.m151047s(videoAdPlaybackListener != null ? new lf2(videoAdPlaybackListener, this.f154674b) : null, this.f154675c)));
    }
}
