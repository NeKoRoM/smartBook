package io.appmetrica.analytics.billingv6.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.b */
/* JADX INFO: loaded from: classes11.dex */
public final class C23264b extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23266d f162666a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23278p f162667b;

    public C23264b(C23266d c23266d, C23278p c23278p) {
        this.f162666a = c23266d;
        this.f162667b = c23278p;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f162666a.f162674d.m143901a(this.f162667b);
    }
}
