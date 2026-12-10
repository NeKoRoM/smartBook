package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final f51 f152687a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final j51 f152688b;

    public /* synthetic */ g51(f51 f51Var) {
        this(f51Var, new j51(f51Var));
    }

    @JvmOverloads
    public g51(@NotNull f51 nativeVideoAdPlayer, @NotNull j51 playerVolumeManager) {
        Intrinsics.m151744j(nativeVideoAdPlayer, "nativeVideoAdPlayer");
        Intrinsics.m151744j(playerVolumeManager, "playerVolumeManager");
        this.f152687a = nativeVideoAdPlayer;
        this.f152688b = playerVolumeManager;
    }

    /* JADX INFO: renamed from: a */
    public final void m136598a(@NotNull z62 options) {
        Intrinsics.m151744j(options, "options");
        this.f152688b.m137683a(options.m143510a());
        this.f152687a.mo136096a(options.m143512c());
    }
}
