package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Zg */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC23949Zg implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164296a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Throwable f164297b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24606yh f164298c;

    public RunnableC23949Zg(C24606yh c24606yh, String str, Throwable th) {
        this.f164298c = c24606yh;
        this.f164296a = str;
        this.f164297b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f164298c;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportError(this.f164296a, this.f164297b);
    }
}
