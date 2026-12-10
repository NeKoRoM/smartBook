package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ah */
/* JADX INFO: loaded from: classes7.dex */
public final class RunnableC23974ah implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164356a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f164357b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Throwable f164358c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24606yh f164359d;

    public RunnableC23974ah(C24606yh c24606yh, String str, String str2, Throwable th) {
        this.f164359d = c24606yh;
        this.f164356a = str;
        this.f164357b = str2;
        this.f164358c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f164359d;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportError(this.f164356a, this.f164357b, this.f164358c);
    }
}
