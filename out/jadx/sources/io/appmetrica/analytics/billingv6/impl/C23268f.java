package io.appmetrica.analytics.billingv6.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C23268f extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23269g f162678a;

    public C23268f(C23269g c23269g) {
        this.f162678a = c23269g;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f162678a.f162679a.endConnection();
    }
}
