package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class z51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s82 f161807a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final z62 f161808b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21645g3 f161809c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21976l7<?> f161810d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final w62 f161811e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final u51 f161812f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final er1 f161813g;

    public z51(@NotNull s82 videoViewAdapter, @NotNull z62 videoOptions, @NotNull C21645g3 adConfiguration, @NotNull C21976l7 adResponse, @NotNull w62 videoImpressionListener, @NotNull p51 nativeVideoPlaybackEventListener, @Nullable er1 er1Var) {
        Intrinsics.m151744j(videoViewAdapter, "videoViewAdapter");
        Intrinsics.m151744j(videoOptions, "videoOptions");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(videoImpressionListener, "videoImpressionListener");
        Intrinsics.m151744j(nativeVideoPlaybackEventListener, "nativeVideoPlaybackEventListener");
        this.f161807a = videoViewAdapter;
        this.f161808b = videoOptions;
        this.f161809c = adConfiguration;
        this.f161810d = adResponse;
        this.f161811e = videoImpressionListener;
        this.f161812f = nativeVideoPlaybackEventListener;
        this.f161813g = er1Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final y51 m143505a(@NotNull Context context, @NotNull f51 videoAdPlayer, @NotNull i42 videoAdInfo, @NotNull o82 videoTracker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        return new y51(context, this.f161810d, this.f161809c, videoAdPlayer, videoAdInfo, this.f161808b, this.f161807a, new z42(this.f161809c, this.f161810d), videoTracker, this.f161811e, this.f161812f, this.f161813g);
    }
}
