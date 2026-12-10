package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sh */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC24450sh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24606yh f165707a;

    public RunnableC24450sh(C24606yh c24606yh) {
        this.f165707a = c24606yh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165707a;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).sendEventsBuffer();
    }
}
