package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class q22<T> implements h52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i42<T> f157070a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final n82 f157071b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final u42<T> f157072c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final u82 f157073d;

    /* JADX INFO: renamed from: e */
    private boolean f157074e;

    public /* synthetic */ q22(i42 i42Var, t82 t82Var, o82 o82Var, u42 u42Var) {
        this(i42Var, t82Var, o82Var, u42Var, new u82(t82Var));
    }

    public q22(@NotNull i42 videoAdInfo, @NotNull t82 videoViewProvider, @NotNull o82 videoTracker, @NotNull u42 playbackEventsListener, @NotNull u82 videoVisibleAreaValidator) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(playbackEventsListener, "playbackEventsListener");
        Intrinsics.m151744j(videoVisibleAreaValidator, "videoVisibleAreaValidator");
        this.f157070a = videoAdInfo;
        this.f157071b = videoTracker;
        this.f157072c = playbackEventsListener;
        this.f157073d = videoVisibleAreaValidator;
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        if (this.f157074e || j4 <= 0 || !this.f157073d.m141371a()) {
            return;
        }
        this.f157074e = true;
        this.f157071b.mo137455h();
        this.f157072c.mo134191i(this.f157070a);
    }
}
