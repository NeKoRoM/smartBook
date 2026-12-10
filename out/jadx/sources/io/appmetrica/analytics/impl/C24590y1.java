package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24590y1 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bundle f165976a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24616z1 f165977b;

    public C24590y1(C24616z1 c24616z1, Bundle bundle) {
        this.f165977b = c24616z1;
        this.f165976a = bundle;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f165977b.f166044b.pauseUserSession(this.f165976a);
    }
}
