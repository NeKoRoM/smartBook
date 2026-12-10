package io.appmetrica.analytics.billingv6.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.n */
/* JADX INFO: loaded from: classes11.dex */
public final class C23276n extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23278p f162701a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23273k f162702b;

    public C23276n(C23278p c23278p, C23273k c23273k) {
        this.f162701a = c23278p;
        this.f162702b = c23273k;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f162701a.f162710e.m143901a(this.f162702b);
    }
}
