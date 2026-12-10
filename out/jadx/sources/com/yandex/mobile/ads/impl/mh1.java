package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class mh1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zm1 f155530a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22349r2 f155531b;

    public mh1(@NotNull zm1 schedulePlaylistItemsProvider, @NotNull C22349r2 adBreakStatusController) {
        Intrinsics.m151744j(schedulePlaylistItemsProvider, "schedulePlaylistItemsProvider");
        Intrinsics.m151744j(adBreakStatusController, "adBreakStatusController");
        this.f155530a = schedulePlaylistItemsProvider;
        this.f155531b = adBreakStatusController;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22577uq m138894a(long j3) {
        for (dd1 dd1Var : this.f155530a.m143596a()) {
            C22577uq c22577uqM135432a = dd1Var.m135432a();
            boolean z2 = Math.abs(dd1Var.m135433b() - j3) < 200;
            EnumC22286q2 enumC22286q2M140220a = this.f155531b.m140220a(c22577uqM135432a);
            if (z2 && EnumC22286q2.f157053d == enumC22286q2M140220a) {
                return c22577uqM135432a;
            }
        }
        return null;
    }
}
