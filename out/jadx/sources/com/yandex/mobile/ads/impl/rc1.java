package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class rc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final tc1 f157630a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final q62 f157631b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final h30 f157632c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final xc1 f157633d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final hc1 f157634e;

    public rc1(@NotNull tc1 stateHolder, @NotNull q62 durationHolder, @NotNull h30 playerProvider, @NotNull xc1 volumeController, @NotNull hc1 playerPlaybackController) {
        Intrinsics.m151744j(stateHolder, "stateHolder");
        Intrinsics.m151744j(durationHolder, "durationHolder");
        Intrinsics.m151744j(playerProvider, "playerProvider");
        Intrinsics.m151744j(volumeController, "volumeController");
        Intrinsics.m151744j(playerPlaybackController, "playerPlaybackController");
        this.f157630a = stateHolder;
        this.f157631b = durationHolder;
        this.f157632c = playerProvider;
        this.f157633d = volumeController;
        this.f157634e = playerPlaybackController;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final q62 m140287a() {
        return this.f157631b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final hc1 m140288b() {
        return this.f157634e;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final h30 m140289c() {
        return this.f157632c;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final tc1 m140290d() {
        return this.f157630a;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final xc1 m140291e() {
        return this.f157633d;
    }
}
