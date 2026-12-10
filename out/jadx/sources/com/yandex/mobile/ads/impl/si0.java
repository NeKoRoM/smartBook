package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class si0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private ri0 f158373a;

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ri0 m140749a() {
        return this.f158373a;
    }

    /* JADX INFO: renamed from: a */
    public final void m140750a(@NotNull a40 instreamAdView, @NotNull List<g42> friendlyOverlays) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        this.f158373a = new ri0(instreamAdView, friendlyOverlays);
    }

    /* JADX INFO: renamed from: b */
    public final void m140751b() {
        this.f158373a = null;
    }
}
