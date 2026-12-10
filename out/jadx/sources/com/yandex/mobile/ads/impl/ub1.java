package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ub1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f159165a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final zh0 f159166b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i72 f159167c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final e72 f159168d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final si0 f159169e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final oi0 f159170f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C22418s2 f159171g;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ub1(Context context, lo1 lo1Var, zh0 zh0Var, i72 i72Var, e72 e72Var, si0 si0Var, gi0 gi0Var) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, lo1Var, zh0Var, i72Var, e72Var, si0Var, gi0Var, new oi0(applicationContext, lo1Var, si0Var, i72Var, zh0Var), new C22418s2(gi0Var));
    }

    @JvmOverloads
    public ub1(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull zh0 instreamAdPlayerController, @NotNull i72 videoPlayerController, @NotNull e72 videoPlaybackController, @NotNull si0 instreamAdViewsHolderManager, @NotNull gi0 instreamAdPlaylistHolder, @NotNull oi0 instreamAdUiElementsManager, @NotNull C22418s2 adBreakStatusControllerHolder) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(videoPlayerController, "videoPlayerController");
        Intrinsics.m151744j(videoPlaybackController, "videoPlaybackController");
        Intrinsics.m151744j(instreamAdViewsHolderManager, "instreamAdViewsHolderManager");
        Intrinsics.m151744j(instreamAdPlaylistHolder, "instreamAdPlaylistHolder");
        Intrinsics.m151744j(instreamAdUiElementsManager, "instreamAdUiElementsManager");
        Intrinsics.m151744j(adBreakStatusControllerHolder, "adBreakStatusControllerHolder");
        this.f159165a = context;
        this.f159166b = instreamAdPlayerController;
        this.f159167c = videoPlayerController;
        this.f159168d = videoPlaybackController;
        this.f159169e = instreamAdViewsHolderManager;
        this.f159170f = instreamAdUiElementsManager;
        this.f159171g = adBreakStatusControllerHolder;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final cs1 m141384a(@NotNull C22577uq adBreak) {
        Intrinsics.m151744j(adBreak, "adBreak");
        Context applicationContext = this.f159165a.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        zh0 zh0Var = this.f159166b;
        oi0 oi0Var = this.f159170f;
        si0 si0Var = this.f159169e;
        C22349r2 c22349r2M140604a = this.f159171g.m140604a();
        return new cs1(applicationContext, adBreak, zh0Var, oi0Var, si0Var, c22349r2M140604a, new C22035m2(applicationContext, adBreak, zh0Var, oi0Var, si0Var, c22349r2M140604a));
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final wv0 m141385a(@NotNull ei0 instreamAdPlaylist) {
        Intrinsics.m151744j(instreamAdPlaylist, "instreamAdPlaylist");
        Context applicationContext = this.f159165a.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        C22349r2 c22349r2M140604a = this.f159171g.m140604a();
        zh0 zh0Var = this.f159166b;
        oi0 oi0Var = this.f159170f;
        si0 si0Var = this.f159169e;
        i72 i72Var = this.f159167c;
        return new wv0(applicationContext, instreamAdPlaylist, c22349r2M140604a, zh0Var, oi0Var, si0Var, i72Var, this.f159168d, new w32(), new fd1(i72Var, c22349r2M140604a));
    }
}
