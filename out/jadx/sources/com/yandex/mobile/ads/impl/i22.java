package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class i22<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final b52<T> f153436a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final t82 f153437b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i42<T> f153438c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final v52 f153439d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final n82 f153440e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22874z4 f153441f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final o52 f153442g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final l52 f153443h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final t42<T> f153444i;

    public i22(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull b52 videoAdPlayer, @NotNull t82 videoViewProvider, @NotNull i42 videoAdInfo, @NotNull v72 videoRenderValidator, @NotNull v52 videoAdStatusController, @NotNull o82 videoTracker, @NotNull i52 progressEventsObservable, @NotNull u42 playbackEventsListener, @Nullable C21976l7 c21976l7) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoRenderValidator, "videoRenderValidator");
        Intrinsics.m151744j(videoAdStatusController, "videoAdStatusController");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(progressEventsObservable, "progressEventsObservable");
        Intrinsics.m151744j(playbackEventsListener, "playbackEventsListener");
        this.f153436a = videoAdPlayer;
        this.f153437b = videoViewProvider;
        this.f153438c = videoAdInfo;
        this.f153439d = videoAdStatusController;
        this.f153440e = videoTracker;
        C22874z4 c22874z4 = new C22874z4();
        this.f153441f = c22874z4;
        o52 o52Var = new o52(context, adConfiguration, c21976l7, videoAdInfo, c22874z4, videoAdStatusController, videoViewProvider, videoRenderValidator, videoTracker);
        this.f153442g = o52Var;
        l52 l52Var = new l52(videoAdPlayer, progressEventsObservable);
        this.f153443h = l52Var;
        this.f153444i = new t42<>(videoAdInfo, videoAdPlayer, l52Var, o52Var, videoAdStatusController, c22874z4, videoTracker, playbackEventsListener);
        new k52(context, videoAdInfo, videoViewProvider, videoAdStatusController, videoTracker, videoAdPlayer, playbackEventsListener).m137932a(progressEventsObservable);
    }

    /* JADX INFO: renamed from: a */
    public final void m137198a() {
        this.f153443h.m138391b();
        this.f153436a.mo134222a((t42) null);
        this.f153439d.m141915b();
        this.f153442g.m139364e();
        this.f153441f.m143496a();
    }

    /* JADX INFO: renamed from: a */
    public final void m137199a(@NotNull q52.InterfaceC22293a reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f153442g.m139360a(reportParameterManager);
    }

    /* JADX INFO: renamed from: a */
    public final void m137200a(@NotNull q52.InterfaceC22294b reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f153442g.m139361a(reportParameterManager);
    }

    /* JADX INFO: renamed from: b */
    public final void m137201b() {
        this.f153443h.m138391b();
        this.f153436a.pauseAd();
    }

    /* JADX INFO: renamed from: c */
    public final void m137202c() {
        this.f153436a.mo134224c();
    }

    /* JADX INFO: renamed from: d */
    public final void m137203d() {
        this.f153436a.mo134222a(this.f153444i);
        this.f153436a.mo134221a(this.f153438c);
        C22874z4 c22874z4 = this.f153441f;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161273t;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        View view = this.f153437b.getView();
        if (view != null) {
            this.f153440e.mo137445a(view, this.f153437b.mo137502a());
        }
        this.f153442g.m139365f();
        this.f153439d.m141916b(u52.f159124c);
    }

    /* JADX INFO: renamed from: e */
    public final void m137204e() {
        this.f153436a.resumeAd();
    }

    /* JADX INFO: renamed from: f */
    public final void m137205f() {
        this.f153436a.mo134220a();
    }
}
