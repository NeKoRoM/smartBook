package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C24486u1 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f165802a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24616z1 f165803b;

    public C24486u1(C24616z1 c24616z1, Intent intent) {
        this.f165803b = c24616z1;
        this.f165802a = intent;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f165803b.f166044b.mo144007c(this.f165802a);
    }
}
