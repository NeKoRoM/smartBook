package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class vb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final gi0 f159838a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ub1 f159839b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private cs1 f159840c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private wv0 f159841d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private cs1 f159842e;

    public /* synthetic */ vb1(Context context, lo1 lo1Var, C22458sq c22458sq, zh0 zh0Var, si0 si0Var, i72 i72Var, e72 e72Var) {
        this(context, lo1Var, c22458sq, zh0Var, si0Var, i72Var, e72Var, new gi0(c22458sq, i72Var));
    }

    @JvmOverloads
    public vb1(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22458sq instreamVideoAd, @NotNull zh0 instreamAdPlayerController, @NotNull si0 instreamAdViewHolderProvider, @NotNull i72 videoPlayerController, @NotNull e72 videoPlaybackController, @NotNull gi0 instreamAdPlaylistHolder) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamVideoAd, "instreamVideoAd");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(instreamAdViewHolderProvider, "instreamAdViewHolderProvider");
        Intrinsics.m151744j(videoPlayerController, "videoPlayerController");
        Intrinsics.m151744j(videoPlaybackController, "videoPlaybackController");
        Intrinsics.m151744j(instreamAdPlaylistHolder, "instreamAdPlaylistHolder");
        this.f159838a = instreamAdPlaylistHolder;
        this.f159839b = new ub1(context, sdkEnvironmentModule, instreamAdPlayerController, videoPlayerController, videoPlaybackController, instreamAdViewHolderProvider, instreamAdPlaylistHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC22544u7 m141971a() {
        wv0 wv0Var = this.f159841d;
        if (wv0Var != null) {
            return wv0Var;
        }
        wv0 wv0VarM141385a = this.f159839b.m141385a(this.f159838a.m136711a());
        this.f159841d = wv0VarM141385a;
        return wv0VarM141385a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final InterfaceC22544u7 m141972b() {
        cs1 cs1VarM141384a = this.f159842e;
        if (cs1VarM141384a == null) {
            C22577uq c22577uqM135794b = this.f159838a.m136711a().m135794b();
            cs1VarM141384a = c22577uqM135794b != null ? this.f159839b.m141384a(c22577uqM135794b) : null;
            this.f159842e = cs1VarM141384a;
        }
        return cs1VarM141384a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final InterfaceC22544u7 m141973c() {
        cs1 cs1VarM141384a = this.f159840c;
        if (cs1VarM141384a == null) {
            C22577uq c22577uqM135795c = this.f159838a.m136711a().m135795c();
            cs1VarM141384a = c22577uqM135795c != null ? this.f159839b.m141384a(c22577uqM135795c) : null;
            this.f159840c = cs1VarM141384a;
        }
        return cs1VarM141384a;
    }
}
