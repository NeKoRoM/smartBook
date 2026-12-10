package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkParametersListener;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.P0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC23694P0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DeferredDeeplinkParametersListener f163688a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163689b;

    public RunnableC23694P0(C24173i1 c24173i1, DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.f163689b = c24173i1;
        this.f163688a = deferredDeeplinkParametersListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f163689b.f165001a.getClass();
        C24303n0 c24303n0 = C24303n0.f165363e;
        c24303n0.m145544k().mo145747a(this.f163688a);
    }
}
