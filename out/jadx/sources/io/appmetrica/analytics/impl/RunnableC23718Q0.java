package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkListener;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Q0 */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC23718Q0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DeferredDeeplinkListener f163734a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163735b;

    public RunnableC23718Q0(C24173i1 c24173i1, DeferredDeeplinkListener deferredDeeplinkListener) {
        this.f163735b = c24173i1;
        this.f163734a = deferredDeeplinkListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f163735b.f165001a.getClass();
        C24303n0 c24303n0 = C24303n0.f165363e;
        c24303n0.m145544k().mo145746a(this.f163734a);
    }
}
