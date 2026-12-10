package io.appmetrica.analytics.coreutils.internal.services;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.internal.services.b */
/* JADX INFO: loaded from: classes10.dex */
public final class RunnableC23301b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaitForActivationDelayBarrier.ActivationBarrierHelper f162849a;

    public RunnableC23301b(WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper) {
        this.f162849a = activationBarrierHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C23300a c23300a = this.f162849a.f162845b;
        c23300a.f162848b.f162844a = true;
        c23300a.f162847a.run();
    }
}
