package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class k51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zb1 f154406a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final r72 f154407b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ga2 f154408c;

    public k51(@NotNull s82 viewAdapter, @NotNull f51 nativeVideoAdPlayer, @NotNull n61 videoViewProvider, @NotNull u51 listener) {
        Intrinsics.m151744j(viewAdapter, "viewAdapter");
        Intrinsics.m151744j(nativeVideoAdPlayer, "nativeVideoAdPlayer");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(listener, "listener");
        h51 h51Var = new h51(nativeVideoAdPlayer);
        this.f154406a = new zb1(listener);
        this.f154407b = new r72(viewAdapter);
        this.f154408c = new ga2(h51Var, videoViewProvider);
    }

    /* JADX INFO: renamed from: a */
    public final void m137931a(@NotNull i52 progressEventsObservable) {
        Intrinsics.m151744j(progressEventsObservable, "progressEventsObservable");
        progressEventsObservable.m137232a(this.f154406a, this.f154407b, this.f154408c);
    }
}
