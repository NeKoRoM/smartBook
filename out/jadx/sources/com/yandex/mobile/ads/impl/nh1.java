package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class nh1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zm1 f155913a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22349r2 f155914b;

    public nh1(@NotNull zm1 schedulePlaylistItemsProvider, @NotNull C22349r2 adBreakStatusController) {
        Intrinsics.m151744j(schedulePlaylistItemsProvider, "schedulePlaylistItemsProvider");
        Intrinsics.m151744j(adBreakStatusController, "adBreakStatusController");
        this.f155913a = schedulePlaylistItemsProvider;
        this.f155914b = adBreakStatusController;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22577uq m139128a(long j3) {
        boolean z2;
        ArrayList arrayListM143596a = this.f155913a.m143596a();
        int size = arrayListM143596a.size();
        for (int i3 = 0; i3 < size; i3++) {
            C22577uq c22577uqM135432a = ((dd1) arrayListM143596a.get(i3)).m135432a();
            if (i3 <= 0 ? j3 < 0 : j3 <= ((dd1) arrayListM143596a.get(i3 - 1)).m135433b()) {
                z2 = true;
            } else if (j3 > ((dd1) arrayListM143596a.get(i3)).m135433b()) {
                z2 = true;
            } else {
                z2 = false;
            }
            EnumC22286q2 enumC22286q2M140220a = this.f155914b.m140220a(c22577uqM135432a);
            if (!z2 && EnumC22286q2.f157051b == enumC22286q2M140220a) {
                return c22577uqM135432a;
            }
        }
        return null;
    }
}
