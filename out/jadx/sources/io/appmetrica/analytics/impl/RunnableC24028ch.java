package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ch */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC24028ch implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24606yh f164523a;

    public RunnableC24028ch(C24606yh c24606yh) {
        this.f164523a = c24606yh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f164523a;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).resumeSession();
    }
}
