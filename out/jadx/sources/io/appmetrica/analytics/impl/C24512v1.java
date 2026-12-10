package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v1 */
/* JADX INFO: loaded from: classes11.dex */
public final class C24512v1 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f165856a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24616z1 f165857b;

    public C24512v1(C24616z1 c24616z1, Intent intent) {
        this.f165857b = c24616z1;
        this.f165856a = intent;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f165857b.f166044b.mo144005b(this.f165856a);
    }
}
