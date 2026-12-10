package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Player;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ic1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i30 f153725a;

    public ic1(@NotNull i30 playerProvider) {
        Intrinsics.m151744j(playerProvider, "playerProvider");
        this.f153725a = playerProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m137423a() {
        Player playerM137209a = this.f153725a.m137209a();
        if (playerM137209a == null) {
            return;
        }
        playerM137209a.setPlayWhenReady(false);
    }

    /* JADX INFO: renamed from: b */
    public final void m137424b() {
        Player playerM137209a = this.f153725a.m137209a();
        if (playerM137209a == null) {
            return;
        }
        playerM137209a.setPlayWhenReady(true);
    }
}
