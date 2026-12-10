package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.bh */
/* JADX INFO: loaded from: classes9.dex */
public final class RunnableC24001bh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Throwable f164428a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24606yh f164429b;

    public RunnableC24001bh(C24606yh c24606yh, Throwable th) {
        this.f164429b = c24606yh;
        this.f164428a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f164429b;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportUnhandledException(this.f164428a);
    }
}
