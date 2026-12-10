package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class rj0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i42<tj0> f157769a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hf0 f157770b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final qj0 f157771c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final sj0 f157772d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final i22<tj0> f157773e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final hj0 f157774f;

    @JvmOverloads
    public rj0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull zh0 instreamAdPlayerController, @NotNull si0 viewHolderManager, @NotNull C22577uq adBreak, @NotNull i42 videoAdVideoAdInfo, @NotNull v52 adStatusController, @NotNull o82 videoTracker, @NotNull hf0 imageProvider, @NotNull u42 eventsListener, @NotNull C21645g3 adConfiguration, @NotNull tj0 videoAd, @NotNull qj0 instreamVastAdPlayer, @NotNull ik0 videoViewProvider, @NotNull v72 videoRenderValidator, @NotNull i52 progressEventsObservable, @NotNull sj0 eventsController, @NotNull i22 vastPlaybackController, @NotNull bf0 imageLoadManager, @NotNull C22874z4 adLoadingPhasesManager, @NotNull hj0 instreamImagesLoader, @NotNull hi0 progressTrackersConfigurator, @NotNull th0 adParameterManager, @NotNull lh0 requestParameterManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(viewHolderManager, "viewHolderManager");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(videoAdVideoAdInfo, "videoAdVideoAdInfo");
        Intrinsics.m151744j(adStatusController, "adStatusController");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(eventsListener, "eventsListener");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(videoRenderValidator, "videoRenderValidator");
        Intrinsics.m151744j(progressEventsObservable, "progressEventsObservable");
        Intrinsics.m151744j(eventsController, "eventsController");
        Intrinsics.m151744j(vastPlaybackController, "vastPlaybackController");
        Intrinsics.m151744j(imageLoadManager, "imageLoadManager");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(instreamImagesLoader, "instreamImagesLoader");
        Intrinsics.m151744j(progressTrackersConfigurator, "progressTrackersConfigurator");
        Intrinsics.m151744j(adParameterManager, "adParameterManager");
        Intrinsics.m151744j(requestParameterManager, "requestParameterManager");
        this.f157769a = videoAdVideoAdInfo;
        this.f157770b = imageProvider;
        this.f157771c = instreamVastAdPlayer;
        this.f157772d = eventsController;
        this.f157773e = vastPlaybackController;
        this.f157774f = instreamImagesLoader;
        progressTrackersConfigurator.m137027a(progressEventsObservable);
        vastPlaybackController.m137200a(adParameterManager);
        vastPlaybackController.m137199a(requestParameterManager);
    }

    /* JADX INFO: renamed from: a */
    public final void m140344a() {
        this.f157773e.m137198a();
        this.f157774f.getClass();
    }

    /* JADX INFO: renamed from: b */
    public final void m140345b() {
        this.f157773e.m137201b();
    }

    /* JADX INFO: renamed from: c */
    public final void m140346c() {
        this.f157773e.m137202c();
    }

    /* JADX INFO: renamed from: d */
    public final void m140347d() {
        this.f157773e.m137203d();
        this.f157774f.m137038a(this.f157769a, this.f157770b, this.f157772d);
    }

    /* JADX INFO: renamed from: e */
    public final void m140348e() {
        this.f157771c.m140082d();
        this.f157772d.m140754a();
    }

    /* JADX INFO: renamed from: f */
    public final void m140349f() {
        this.f157773e.m137204e();
    }

    /* JADX INFO: renamed from: g */
    public final void m140350g() {
        this.f157773e.m137205f();
        this.f157772d.m140754a();
    }
}
