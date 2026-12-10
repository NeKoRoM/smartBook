package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wh */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC24554wh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f165915a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f165916b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24606yh f165917c;

    public RunnableC24554wh(C24606yh c24606yh, String str, String str2) {
        this.f165917c = c24606yh;
        this.f165915a = str;
        this.f165916b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165917c;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportEvent(this.f165915a, this.f165916b);
    }
}
