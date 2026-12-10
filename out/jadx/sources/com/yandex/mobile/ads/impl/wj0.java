package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class wj0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final xj0 f160551a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21630fx f160552b;

    public wj0(@NotNull xj0 instreamVideoAdControlsStateStorage, @NotNull zc1 playerVolumeProvider) {
        Intrinsics.m151744j(instreamVideoAdControlsStateStorage, "instreamVideoAdControlsStateStorage");
        Intrinsics.m151744j(playerVolumeProvider, "playerVolumeProvider");
        this.f160551a = instreamVideoAdControlsStateStorage;
        this.f160552b = new C21630fx(playerVolumeProvider);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final bj0 m142441a(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        bj0 bj0VarM142792a = this.f160551a.m142792a(videoAdInfo);
        return bj0VarM142792a == null ? this.f160552b.m136475a() : bj0VarM142792a;
    }
}
