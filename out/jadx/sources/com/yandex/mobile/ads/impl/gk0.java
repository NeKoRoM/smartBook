package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class gk0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zh0 f152820a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i72 f152821b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final si0 f152822c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ek0 f152823d;

    public /* synthetic */ gk0(Context context, lo1 lo1Var, C22458sq c22458sq, zh0 zh0Var, i72 i72Var) {
        si0 si0Var = new si0();
        this(context, lo1Var, c22458sq, zh0Var, i72Var, si0Var, new ek0(context, lo1Var, c22458sq, zh0Var, si0Var, i72Var));
    }

    public gk0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22458sq instreamVideoAd, @NotNull zh0 instreamAdPlayerController, @NotNull i72 videoPlayerController, @NotNull si0 instreamAdViewsHolderManager, @NotNull ek0 instreamVideoPresenter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamVideoAd, "instreamVideoAd");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(videoPlayerController, "videoPlayerController");
        Intrinsics.m151744j(instreamAdViewsHolderManager, "instreamAdViewsHolderManager");
        Intrinsics.m151744j(instreamVideoPresenter, "instreamVideoPresenter");
        this.f152820a = instreamAdPlayerController;
        this.f152821b = videoPlayerController;
        this.f152822c = instreamAdViewsHolderManager;
        this.f152823d = instreamVideoPresenter;
    }

    /* JADX INFO: renamed from: a */
    public final void m136728a() {
        this.f152823d.m135846c();
    }

    /* JADX INFO: renamed from: a */
    public final void m136729a(@NotNull a40 instreamAdView, @NotNull List<g42> friendlyOverlays) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        this.f152822c.m140750a(instreamAdView, friendlyOverlays);
        this.f152820a.m143561a();
        this.f152821b.m137375g();
        this.f152823d.m135842a();
    }

    /* JADX INFO: renamed from: a */
    public final void m136730a(@Nullable fk0 fk0Var) {
        this.f152823d.m135843a(fk0Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m136731a(@Nullable C22641vo c22641vo) {
        this.f152823d.m135844a(c22641vo);
    }

    /* JADX INFO: renamed from: b */
    public final void m136732b() {
        this.f152823d.m135847d();
    }

    /* JADX INFO: renamed from: c */
    public final void m136733c() {
        this.f152820a.m143561a();
        this.f152823d.m135851h();
    }

    /* JADX INFO: renamed from: d */
    public final void m136734d() {
        this.f152823d.m135853j();
        this.f152822c.m140751b();
    }
}
