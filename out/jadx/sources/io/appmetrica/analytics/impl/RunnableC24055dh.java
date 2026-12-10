package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.dh */
/* JADX INFO: loaded from: classes7.dex */
public final class RunnableC24055dh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24606yh f164600a;

    public RunnableC24055dh(C24606yh c24606yh) {
        this.f164600a = c24606yh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f164600a;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).pauseSession();
    }
}
