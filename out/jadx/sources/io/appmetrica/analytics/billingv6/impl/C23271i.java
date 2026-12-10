package io.appmetrica.analytics.billingv6.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C23271i extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23273k f162685a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23280r f162686b;

    public C23271i(C23273k c23273k, C23280r c23280r) {
        this.f162685a = c23273k;
        this.f162686b = c23280r;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f162685a.f162694f.m143901a(this.f162686b);
    }
}
