package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kh */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC24242kh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f165204a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24606yh f165205b;

    public RunnableC24242kh(C24606yh c24606yh, boolean z2) {
        this.f165205b = c24606yh;
        this.f165204a = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165205b;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).setDataSendingEnabled(this.f165204a);
    }
}
