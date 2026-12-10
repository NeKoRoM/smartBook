package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24460t1 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f165746a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24616z1 f165747b;

    public C24460t1(C24616z1 c24616z1, Intent intent) {
        this.f165747b = c24616z1;
        this.f165746a = intent;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f165747b.f166044b.mo143999a(this.f165746a);
    }
}
