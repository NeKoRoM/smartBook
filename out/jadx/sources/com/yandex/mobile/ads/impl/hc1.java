package com.yandex.mobile.ads.impl;

import androidx.media3.common.Player;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class hc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final h30 f153156a;

    public hc1(@NotNull h30 playerProvider) {
        Intrinsics.m151744j(playerProvider, "playerProvider");
        this.f153156a = playerProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m136964a() {
        Player playerM136892a = this.f153156a.m136892a();
        if (playerM136892a == null) {
            return;
        }
        playerM136892a.setPlayWhenReady(false);
    }

    /* JADX INFO: renamed from: b */
    public final void m136965b() {
        Player playerM136892a = this.f153156a.m136892a();
        if (playerM136892a == null) {
            return;
        }
        playerM136892a.setPlayWhenReady(true);
    }
}
