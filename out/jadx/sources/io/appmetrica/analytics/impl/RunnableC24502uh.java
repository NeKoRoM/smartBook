package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.uh */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24502uh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24606yh f165830a;

    public RunnableC24502uh(C24606yh c24606yh) {
        this.f165830a = c24606yh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165830a;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).clearAppEnvironment();
    }
}
