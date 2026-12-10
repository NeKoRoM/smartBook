package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.n6 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC22110n6 implements Runnable {

    /* JADX INFO: renamed from: b */
    @Nullable
    private zc0 f155806b;

    /* JADX INFO: renamed from: a */
    public final void m139036a(@Nullable zc0 zc0Var) {
        this.f155806b = zc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zc0 zc0Var = this.f155806b;
        if (zc0Var != null) {
            zc0Var.mo136924a(C22485t6.m141002j());
        }
    }
}
