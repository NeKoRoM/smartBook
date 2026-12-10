package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class bi0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final y02 f150424a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final yh0 f150425b;

    public bi0(@NotNull y02 unifiedInstreamAdBinder) {
        Intrinsics.m151744j(unifiedInstreamAdBinder, "unifiedInstreamAdBinder");
        this.f150424a = unifiedInstreamAdBinder;
        this.f150425b = yh0.f161438c.m143248a();
    }

    /* JADX INFO: renamed from: a */
    public final void m134486a(@NotNull InterfaceC22776xq player) {
        Intrinsics.m151744j(player, "player");
        y02 y02VarM143245a = this.f150425b.m143245a(player);
        if (Intrinsics.m151739e(this.f150424a, y02VarM143245a)) {
            return;
        }
        if (y02VarM143245a != null) {
            y02VarM143245a.invalidateAdPlayer();
        }
        this.f150425b.m143246a(player, this.f150424a);
    }

    /* JADX INFO: renamed from: b */
    public final void m134487b(@NotNull InterfaceC22776xq player) {
        Intrinsics.m151744j(player, "player");
        this.f150425b.m143247b(player);
    }
}
