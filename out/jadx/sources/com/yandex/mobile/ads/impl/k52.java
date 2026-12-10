package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k52<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wg1 f154409a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final qf1 f154410b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final q22<T> f154411c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final y22<T> f154412d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ba2<T> f154413e;

    public k52(@NotNull Context context, @NotNull i42 videoAdInfo, @NotNull t82 videoViewProvider, @NotNull v52 adStatusController, @NotNull o82 videoTracker, @NotNull b52 videoAdPlayer, @NotNull u42 playbackEventsListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(adStatusController, "adStatusController");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(playbackEventsListener, "playbackEventsListener");
        this.f154409a = new wg1(videoTracker);
        this.f154410b = new qf1(context, videoAdInfo);
        this.f154411c = new q22<>(videoAdInfo, videoViewProvider, videoTracker, playbackEventsListener);
        this.f154412d = new y22<>(videoViewProvider, videoTracker, videoAdPlayer);
        this.f154413e = new ba2<>(videoAdInfo, videoViewProvider, adStatusController, videoTracker, playbackEventsListener);
    }

    /* JADX INFO: renamed from: a */
    public final void m137932a(@NotNull i52 progressEventsObservable) {
        Intrinsics.m151744j(progressEventsObservable, "progressEventsObservable");
        progressEventsObservable.m137232a(this.f154409a, this.f154410b, this.f154412d, this.f154411c, this.f154413e);
        progressEventsObservable.m137233a(this.f154413e);
    }
}
