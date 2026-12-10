package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class oc1 implements rd1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Player f156243a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final uc1 f156244b;

    public oc1(@NotNull Player player, @NotNull uc1 playerStateHolder) {
        Intrinsics.m151744j(player, "player");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        this.f156243a = player;
        this.f156244b = playerStateHolder;
    }

    @Override // com.yandex.mobile.ads.impl.rd1
    /* JADX INFO: renamed from: a */
    public final long mo139405a() {
        Timeline timelineM141390b = this.f156244b.m141390b();
        return this.f156243a.getContentPosition() - (!timelineM141390b.m68261u() ? timelineM141390b.m68257j(0, this.f156244b.m141387a()).m68279q() : 0L);
    }
}
