package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.km */
/* JADX INFO: loaded from: classes5.dex */
public final class C21941km implements r02 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final pi0 f154715a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22812y5 f154716b;

    @JvmOverloads
    public C21941km(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22577uq coreInstreamAdBreak, @NotNull qj0 instreamVastAdPlayer, @NotNull i42 videoAdInfo, @NotNull n82 videoTracker, @NotNull w32 playbackListener, @NotNull C21686gs creativeAssetsProvider, @NotNull ak0 instreamVideoClicksProvider, @NotNull j62 videoClicks, @NotNull pi0 clickListener, @NotNull C22812y5 adPlayerVolumeConfigurator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(playbackListener, "playbackListener");
        Intrinsics.m151744j(creativeAssetsProvider, "creativeAssetsProvider");
        Intrinsics.m151744j(instreamVideoClicksProvider, "instreamVideoClicksProvider");
        Intrinsics.m151744j(videoClicks, "videoClicks");
        Intrinsics.m151744j(clickListener, "clickListener");
        Intrinsics.m151744j(adPlayerVolumeConfigurator, "adPlayerVolumeConfigurator");
        this.f154715a = clickListener;
        this.f154716b = adPlayerVolumeConfigurator;
    }

    @Override // com.yandex.mobile.ads.impl.r02
    /* JADX INFO: renamed from: a */
    public final void mo134076a(@NotNull a40 instreamAdView) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        instreamAdView.setOnClickListener(null);
        instreamAdView.setClickable(false);
    }

    @Override // com.yandex.mobile.ads.impl.r02
    /* JADX INFO: renamed from: a */
    public final void mo134077a(@NotNull a40 instreamAdView, @NotNull bj0 controlsState) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        Intrinsics.m151744j(controlsState, "controlsState");
        instreamAdView.setOnClickListener(this.f154715a);
        this.f154716b.m143080a(controlsState.m134498a(), controlsState.m134501d());
    }
}
