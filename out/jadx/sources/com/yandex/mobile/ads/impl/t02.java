package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class t02 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ri0 f158554a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final r02 f158555b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i42<tj0> f158556c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final wj0 f158557d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final vj0 f158558e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private bj0 f158559f;

    @JvmOverloads
    public t02(@NotNull ri0 instreamAdViewsHolder, @NotNull r02 uiElementBinder, @NotNull i42<tj0> videoAdInfo, @NotNull xj0 videoAdControlsStateStorage, @NotNull zc1 playerVolumeProvider, @NotNull qj0 instreamVastAdPlayer, @NotNull wj0 videoAdControlsStateProvider, @NotNull vj0 instreamVideoAdControlsStateManager) {
        Intrinsics.m151744j(instreamAdViewsHolder, "instreamAdViewsHolder");
        Intrinsics.m151744j(uiElementBinder, "uiElementBinder");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoAdControlsStateStorage, "videoAdControlsStateStorage");
        Intrinsics.m151744j(playerVolumeProvider, "playerVolumeProvider");
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        Intrinsics.m151744j(videoAdControlsStateProvider, "videoAdControlsStateProvider");
        Intrinsics.m151744j(instreamVideoAdControlsStateManager, "instreamVideoAdControlsStateManager");
        this.f158554a = instreamAdViewsHolder;
        this.f158555b = uiElementBinder;
        this.f158556c = videoAdInfo;
        this.f158557d = videoAdControlsStateProvider;
        this.f158558e = instreamVideoAdControlsStateManager;
    }

    /* JADX INFO: renamed from: a */
    public final void m140925a() {
        a40 a40VarM140343b = this.f158554a.m140343b();
        if (this.f158559f != null || a40VarM140343b == null) {
            return;
        }
        bj0 bj0VarM142441a = this.f158557d.m142441a(this.f158556c);
        this.f158555b.mo134077a(a40VarM140343b, bj0VarM142441a);
        this.f158559f = bj0VarM142441a;
    }

    /* JADX INFO: renamed from: a */
    public final void m140926a(@NotNull i42<tj0> nextVideo) {
        bj0 bj0Var;
        Intrinsics.m151744j(nextVideo, "nextVideo");
        a40 a40VarM140343b = this.f158554a.m140343b();
        if (a40VarM140343b == null || (bj0Var = this.f158559f) == null) {
            return;
        }
        this.f158558e.m142011a(nextVideo, a40VarM140343b, bj0Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m140927b() {
        bj0 bj0Var;
        a40 a40VarM140343b = this.f158554a.m140343b();
        if (a40VarM140343b == null || (bj0Var = this.f158559f) == null) {
            return;
        }
        this.f158558e.m142012b(this.f158556c, a40VarM140343b, bj0Var);
        this.f158559f = null;
        this.f158555b.mo134076a(a40VarM140343b);
    }
}
