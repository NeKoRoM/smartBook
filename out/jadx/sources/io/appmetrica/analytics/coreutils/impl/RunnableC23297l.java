package io.appmetrica.analytics.coreutils.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.impl.l */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC23297l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ActivationBarrierCallback f162797a;

    public RunnableC23297l(ActivationBarrierCallback activationBarrierCallback) {
        this.f162797a = activationBarrierCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f162797a.onWaitFinished();
    }
}
