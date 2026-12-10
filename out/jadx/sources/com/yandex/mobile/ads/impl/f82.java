package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class f82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final uc1 f152320a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final o62 f152321b;

    public f82(@NotNull uc1 playerStateHolder, @NotNull o62 videoCompletedNotifier) {
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(videoCompletedNotifier, "videoCompletedNotifier");
        this.f152320a = playerStateHolder;
        this.f152321b = videoCompletedNotifier;
    }

    /* JADX INFO: renamed from: a */
    public final void m136117a(@NotNull Player player) {
        Intrinsics.m151744j(player, "player");
        if (this.f152320a.m141391c() || player.isPlayingAd()) {
            return;
        }
        this.f152321b.m139368c();
        boolean zM139367b = this.f152321b.m139367b();
        Timeline timelineM141390b = this.f152320a.m141390b();
        if (zM139367b || timelineM141390b.m68261u()) {
            return;
        }
        timelineM141390b.m68257j(0, this.f152320a.m141387a());
    }
}
