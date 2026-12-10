package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class ap0 implements y02 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22577uq f150027a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hp0 f150028b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final w32 f150029c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final dp0 f150030d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final bi0 f150031e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private cp0 f150032f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private InterfaceC22776xq f150033g;

    public ap0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22577uq instreamAdBreak, @NotNull C22349r2 adBreakStatusController, @NotNull ci0 instreamAdPlayerReuseControllerFactory, @NotNull hp0 manualPlaybackEventListener, @NotNull w32 videoAdCreativePlaybackProxyListener, @NotNull dp0 presenterProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamAdBreak, "instreamAdBreak");
        Intrinsics.m151744j(adBreakStatusController, "adBreakStatusController");
        Intrinsics.m151744j(instreamAdPlayerReuseControllerFactory, "instreamAdPlayerReuseControllerFactory");
        Intrinsics.m151744j(manualPlaybackEventListener, "manualPlaybackEventListener");
        Intrinsics.m151744j(videoAdCreativePlaybackProxyListener, "videoAdCreativePlaybackProxyListener");
        Intrinsics.m151744j(presenterProvider, "presenterProvider");
        this.f150027a = instreamAdBreak;
        this.f150028b = manualPlaybackEventListener;
        this.f150029c = videoAdCreativePlaybackProxyListener;
        this.f150030d = presenterProvider;
        instreamAdPlayerReuseControllerFactory.getClass();
        this.f150031e = ci0.m134940a(this);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22577uq m134068a() {
        return this.f150027a;
    }

    /* JADX INFO: renamed from: a */
    public final void m134069a(@NotNull a40 instreamAdView) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        cp0 cp0Var = this.f150032f;
        if (cp0Var != null) {
            cp0Var.m134986a(instreamAdView);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134070a(@NotNull ce2 player) {
        Intrinsics.m151744j(player, "player");
        cp0 cp0Var = this.f150032f;
        if (cp0Var != null) {
            cp0Var.m134985a();
        }
        InterfaceC22776xq interfaceC22776xq = this.f150033g;
        if (interfaceC22776xq != null) {
            this.f150031e.m134487b(interfaceC22776xq);
        }
        this.f150032f = null;
        this.f150033g = player;
        this.f150031e.m134486a(player);
        cp0 cp0VarM135526a = this.f150030d.m135526a(player);
        cp0VarM135526a.m134987a(this.f150029c);
        cp0VarM135526a.m134989c();
        this.f150032f = cp0VarM135526a;
    }

    /* JADX INFO: renamed from: a */
    public final void m134071a(@Nullable xd2 xd2Var) {
        this.f150028b.m137086a(xd2Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m134072a(@Nullable yj0 yj0Var) {
        this.f150029c.m142294a(yj0Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m134073b() {
        cp0 cp0Var = this.f150032f;
        if (cp0Var != null) {
            cp0Var.m134985a();
        }
        InterfaceC22776xq interfaceC22776xq = this.f150033g;
        if (interfaceC22776xq != null) {
            this.f150031e.m134487b(interfaceC22776xq);
        }
        this.f150032f = null;
        this.f150033g = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m134074c() {
        cp0 cp0Var = this.f150032f;
        if (cp0Var != null) {
            cp0Var.m134988b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m134075d() {
        cp0 cp0Var = this.f150032f;
        if (cp0Var != null) {
            cp0Var.m134990d();
        }
    }

    @Override // com.yandex.mobile.ads.impl.y02
    public final void invalidateAdPlayer() {
        cp0 cp0Var = this.f150032f;
        if (cp0Var != null) {
            cp0Var.m134985a();
        }
        InterfaceC22776xq interfaceC22776xq = this.f150033g;
        if (interfaceC22776xq != null) {
            this.f150031e.m134487b(interfaceC22776xq);
        }
        this.f150032f = null;
        this.f150033g = null;
    }
}
