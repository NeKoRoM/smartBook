package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q1 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24382q1 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24616z1 f165547a;

    public C24382q1(C24616z1 c24616z1) {
        this.f165547a = c24616z1;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        synchronized (this.f165547a) {
            try {
                C24616z1 c24616z1 = this.f165547a;
                if (c24616z1.f166045c) {
                    c24616z1.f166044b.onCreate();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
