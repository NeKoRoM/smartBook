package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class sc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final uc1 f158297a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final r62 f158298b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i30 f158299c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final yc1 f158300d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ic1 f158301e;

    public sc1(@NotNull uc1 stateHolder, @NotNull r62 durationHolder, @NotNull i30 playerProvider, @NotNull yc1 volumeController, @NotNull ic1 playerPlaybackController) {
        Intrinsics.m151744j(stateHolder, "stateHolder");
        Intrinsics.m151744j(durationHolder, "durationHolder");
        Intrinsics.m151744j(playerProvider, "playerProvider");
        Intrinsics.m151744j(volumeController, "volumeController");
        Intrinsics.m151744j(playerPlaybackController, "playerPlaybackController");
        this.f158297a = stateHolder;
        this.f158298b = durationHolder;
        this.f158299c = playerProvider;
        this.f158300d = volumeController;
        this.f158301e = playerPlaybackController;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final r62 m140687a() {
        return this.f158298b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final ic1 m140688b() {
        return this.f158301e;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final i30 m140689c() {
        return this.f158299c;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final uc1 m140690d() {
        return this.f158297a;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final yc1 m140691e() {
        return this.f158300d;
    }
}
