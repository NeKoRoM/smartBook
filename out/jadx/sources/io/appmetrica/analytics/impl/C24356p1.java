package io.appmetrica.analytics.impl;

import android.content.res.Configuration;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.p1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C24356p1 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Configuration f165504a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24616z1 f165505b;

    public C24356p1(C24616z1 c24616z1, Configuration configuration) {
        this.f165505b = c24616z1;
        this.f165504a = configuration;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f165505b.f166044b.onConfigurationChanged(this.f165504a);
    }
}
