package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ng1 implements bm1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private bm1 f155905a;

    /* JADX INFO: renamed from: a */
    public final void m139124a(@NotNull bm1 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f155905a = listener;
    }

    @Override // com.yandex.mobile.ads.impl.bm1
    /* JADX INFO: renamed from: a */
    public final void mo134537a(@NotNull vp1 reward) {
        Intrinsics.m151744j(reward, "reward");
        bm1 bm1Var = this.f155905a;
        if (bm1Var != null) {
            bm1Var.mo134537a(reward);
        }
    }
}
