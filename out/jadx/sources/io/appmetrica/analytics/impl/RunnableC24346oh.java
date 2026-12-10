package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.oh */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC24346oh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f165481a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte[] f165482b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24606yh f165483c;

    public RunnableC24346oh(C24606yh c24606yh, String str, byte[] bArr) {
        this.f165483c = c24606yh;
        this.f165481a = str;
        this.f165482b = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165483c;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).setSessionExtra(this.f165481a, this.f165482b);
    }
}
