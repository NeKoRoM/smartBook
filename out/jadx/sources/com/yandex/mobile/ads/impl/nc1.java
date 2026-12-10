package com.yandex.mobile.ads.impl;

import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class nc1 implements qd1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Player f155864a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final tc1 f155865b;

    public nc1(@NotNull Player player, @NotNull tc1 playerStateHolder) {
        Intrinsics.m151744j(player, "player");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        this.f155864a = player;
        this.f155865b = playerStateHolder;
    }

    @Override // com.yandex.mobile.ads.impl.qd1
    /* JADX INFO: renamed from: a */
    public final long mo139112a() {
        Timeline timelineM141048b = this.f155865b.m141048b();
        return this.f155864a.getContentPosition() - (!timelineM141048b.m32362u() ? timelineM141048b.m32358j(0, this.f155865b.m141045a()).m32380q() : 0L);
    }
}
