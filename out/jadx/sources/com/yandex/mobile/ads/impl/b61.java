package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class b61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final n31 f150215a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final z51 f150216b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final f62 f150217c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final i51 f150218d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private y51 f150219e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private m31 f150220f;

    public /* synthetic */ b61(Context context, s82 s82Var, z62 z62Var, C21645g3 c21645g3, C21976l7 c21976l7, w62 w62Var, p51 p51Var, n31 n31Var, er1 er1Var) {
        this(context, s82Var, z62Var, c21645g3, c21976l7, w62Var, p51Var, n31Var, new z51(s82Var, z62Var, c21645g3, c21976l7, w62Var, p51Var, er1Var), new f62(), new i51(context, c21645g3, c21976l7));
    }

    @JvmOverloads
    public b61(@NotNull Context context, @NotNull s82 viewAdapter, @NotNull z62 videoOptions, @NotNull C21645g3 adConfiguration, @NotNull C21976l7 adResponse, @NotNull w62 impressionTrackingListener, @NotNull p51 nativeVideoPlaybackEventListener, @NotNull n31 nativeForcePauseObserver, @NotNull z51 presenterCreator, @NotNull f62 aspectRatioProvider, @NotNull i51 nativeVideoAdPlayerProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(viewAdapter, "viewAdapter");
        Intrinsics.m151744j(videoOptions, "videoOptions");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(impressionTrackingListener, "impressionTrackingListener");
        Intrinsics.m151744j(nativeVideoPlaybackEventListener, "nativeVideoPlaybackEventListener");
        Intrinsics.m151744j(nativeForcePauseObserver, "nativeForcePauseObserver");
        Intrinsics.m151744j(presenterCreator, "presenterCreator");
        Intrinsics.m151744j(aspectRatioProvider, "aspectRatioProvider");
        Intrinsics.m151744j(nativeVideoAdPlayerProvider, "nativeVideoAdPlayerProvider");
        this.f150215a = nativeForcePauseObserver;
        this.f150216b = presenterCreator;
        this.f150217c = aspectRatioProvider;
        this.f150218d = nativeVideoAdPlayerProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m134226a(@NotNull j61 videoView) {
        Intrinsics.m151744j(videoView, "videoView");
        y51 y51Var = this.f150219e;
        if (y51Var != null) {
            y51Var.m143094b(videoView);
        }
        m31 m31Var = this.f150220f;
        if (m31Var != null) {
            this.f150215a.m139017b(m31Var);
            this.f150220f = null;
        }
        videoView.setOnAttachStateChangeListener(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m134227a(@NotNull j61 videoView, @NotNull i42<v51> videoAdInfo) {
        Intrinsics.m151744j(videoView, "videoView");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f150217c.getClass();
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        v51 v51VarM137222d = videoAdInfo.m137222d();
        videoView.setAspectRatio(v51VarM137222d.getAdHeight() != 0 ? v51VarM137222d.getAdWidth() / v51VarM137222d.getAdHeight() : 1.7777778f);
        y51 y51Var = this.f150219e;
        if (y51Var != null) {
            y51Var.m143092a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134228a(@NotNull j61 videoView, @NotNull i42 videoAdInfo, @NotNull o82 videoTracker) {
        Intrinsics.m151744j(videoView, "videoView");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        f51 f51VarM137231a = this.f150218d.m137231a(videoAdInfo);
        Context context = videoView.getContext();
        z51 z51Var = this.f150216b;
        Intrinsics.m151741g(context);
        y51 y51VarM143505a = z51Var.m143505a(context, f51VarM137231a, videoAdInfo, videoTracker);
        this.f150219e = y51VarM143505a;
        y51VarM143505a.m143093a(videoView);
        m31 m31Var = new m31(f51VarM137231a);
        this.f150220f = m31Var;
        this.f150215a.m139016a(m31Var);
        videoView.setOnAttachStateChangeListener(new m51(f51VarM137231a, videoView));
    }
}
