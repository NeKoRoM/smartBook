package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class vj0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final xj0 f159889a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final qi0 f159890b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final nh0 f159891c;

    public /* synthetic */ vj0(xj0 xj0Var, qj0 qj0Var) {
        this(xj0Var, qj0Var, new qi0(), new nh0(qj0Var));
    }

    @JvmOverloads
    public vj0(@NotNull xj0 videoAdControlsStateStorage, @NotNull qj0 instreamVastAdPlayer, @NotNull qi0 instreamAdViewUiElementsManager, @NotNull nh0 videoAdControlsStateProvider) {
        Intrinsics.m151744j(videoAdControlsStateStorage, "videoAdControlsStateStorage");
        Intrinsics.m151744j(instreamVastAdPlayer, "instreamVastAdPlayer");
        Intrinsics.m151744j(instreamAdViewUiElementsManager, "instreamAdViewUiElementsManager");
        Intrinsics.m151744j(videoAdControlsStateProvider, "videoAdControlsStateProvider");
        this.f159889a = videoAdControlsStateStorage;
        this.f159890b = instreamAdViewUiElementsManager;
        this.f159891c = videoAdControlsStateProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m142011a(@NotNull i42<tj0> videoAdInfo, @NotNull a40 instreamAdView, @NotNull bj0 initialControlsState) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        Intrinsics.m151744j(initialControlsState, "initialControlsState");
        this.f159890b.getClass();
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        x32 adUiElements = instreamAdView.getAdUiElements();
        if (adUiElements != null) {
            this.f159889a.m142793a(videoAdInfo, new bj0(new bj0.C21347a().m134506b(this.f159891c.m139127a(adUiElements, initialControlsState).m134501d()).m134502a(initialControlsState.m134498a())));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m142012b(@NotNull i42<tj0> videoAdInfo, @NotNull a40 instreamAdView, @NotNull bj0 initialControlsState) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        Intrinsics.m151744j(initialControlsState, "initialControlsState");
        this.f159890b.getClass();
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        x32 adUiElements = instreamAdView.getAdUiElements();
        if (adUiElements != null) {
            this.f159889a.m142793a(videoAdInfo, this.f159891c.m139127a(adUiElements, initialControlsState));
        }
    }
}
