package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ns1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private ms1 f156003a;

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ms1 m139220a() {
        return this.f156003a;
    }

    /* JADX INFO: renamed from: a */
    public final void m139221a(@Nullable ms1 ms1Var) {
        if (ms1Var == null) {
            tk0.m141124c("Ad size can't be null or empty.", new Object[0]);
            return;
        }
        ms1 ms1Var2 = this.f156003a;
        if (ms1Var2 == null || Intrinsics.m151739e(ms1Var2, ms1Var)) {
            this.f156003a = ms1Var;
        } else {
            tk0.m141124c("Ad size can't be set twice.", new Object[0]);
        }
    }
}
