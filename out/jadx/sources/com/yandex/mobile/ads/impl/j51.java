package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final f51 f154070a;

    public j51(@NotNull f51 videoAdPlayer) {
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        this.f154070a = videoAdPlayer;
    }

    /* JADX INFO: renamed from: a */
    public final void m137683a(@Nullable Double d3) {
        this.f154070a.setVolume((float) (d3 != null ? d3.doubleValue() : 0.0d));
    }
}
