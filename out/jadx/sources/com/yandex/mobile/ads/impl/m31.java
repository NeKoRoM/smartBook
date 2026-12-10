package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class m31 implements r01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final j80 f155372a;

    public m31(@NotNull f51 forcePausablePlayer) {
        Intrinsics.m151744j(forcePausablePlayer, "forcePausablePlayer");
        this.f155372a = forcePausablePlayer;
    }

    @Override // com.yandex.mobile.ads.impl.r01
    /* JADX INFO: renamed from: a */
    public final void mo138797a() {
        this.f155372a.mo137701d();
    }

    @Override // com.yandex.mobile.ads.impl.r01
    /* JADX INFO: renamed from: b */
    public final void mo138798b() {
        this.f155372a.mo137702f();
    }
}
