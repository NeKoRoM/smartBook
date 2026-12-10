package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class xj0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashMap f160969a = new LinkedHashMap();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final bj0 m142792a(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        return (bj0) this.f160969a.get(videoAdInfo);
    }

    /* JADX INFO: renamed from: a */
    public final void m142793a(@NotNull i42<tj0> videoAdInfo, @NotNull bj0 controlsState) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(controlsState, "controlsState");
        this.f160969a.put(videoAdInfo, controlsState);
    }
}
