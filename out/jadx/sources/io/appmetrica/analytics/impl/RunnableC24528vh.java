package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.vh */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC24528vh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f165879a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24606yh f165880b;

    public RunnableC24528vh(C24606yh c24606yh, String str) {
        this.f165880b = c24606yh;
        this.f165879a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165880b;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportEvent(this.f165879a);
    }
}
