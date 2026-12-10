package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24564x1 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bundle f165932a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24616z1 f165933b;

    public C24564x1(C24616z1 c24616z1, Bundle bundle) {
        this.f165933b = c24616z1;
        this.f165932a = bundle;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f165933b.f166044b.resumeUserSession(this.f165932a);
    }
}
