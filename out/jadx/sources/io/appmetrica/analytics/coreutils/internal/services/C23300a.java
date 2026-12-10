package io.appmetrica.analytics.coreutils.internal.services;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.internal.services.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C23300a implements ActivationBarrierCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Runnable f162847a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WaitForActivationDelayBarrier.ActivationBarrierHelper f162848b;

    public C23300a(WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, Runnable runnable) {
        this.f162848b = activationBarrierHelper;
        this.f162847a = runnable;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback
    public final void onWaitFinished() {
        this.f162848b.f162844a = true;
        this.f162847a.run();
    }
}
