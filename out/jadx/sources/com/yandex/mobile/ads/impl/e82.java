package com.yandex.mobile.ads.impl;

import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final tc1 f151873a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final n62 f151874b;

    public e82(@NotNull tc1 playerStateHolder, @NotNull n62 videoCompletedNotifier) {
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(videoCompletedNotifier, "videoCompletedNotifier");
        this.f151873a = playerStateHolder;
        this.f151874b = videoCompletedNotifier;
    }

    /* JADX INFO: renamed from: a */
    public final void m135728a(@NotNull Player player) {
        Intrinsics.m151744j(player, "player");
        if (this.f151873a.m141049c() || player.isPlayingAd()) {
            return;
        }
        this.f151874b.m139039c();
        boolean zM139038b = this.f151874b.m139038b();
        Timeline timelineM141048b = this.f151873a.m141048b();
        if (zM139038b || timelineM141048b.m32362u()) {
            return;
        }
        timelineM141048b.m32358j(0, this.f151873a.m141045a());
    }
}
