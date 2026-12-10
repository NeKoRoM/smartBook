package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final n82 f149803a;

    /* JADX INFO: renamed from: b */
    private boolean f149804b;

    public a52(@NotNull b52<?> videoAdPlayer, @NotNull n82 videoTracker) {
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        this.f149803a = videoTracker;
        this.f149804b = videoAdPlayer.getVolume() == 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public final void m133840a(float f3) {
        if (f3 == 0.0f) {
            if (this.f149804b) {
                return;
            }
            this.f149804b = true;
            this.f149803a.mo137459l();
            return;
        }
        if (this.f149804b) {
            this.f149804b = false;
            this.f149803a.mo137442a();
        }
    }
}
