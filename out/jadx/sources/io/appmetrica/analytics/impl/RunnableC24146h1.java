package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.h1 */
/* JADX INFO: loaded from: classes9.dex */
public final class RunnableC24146h1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Throwable f164935a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f164936b;

    public RunnableC24146h1(C24173i1 c24173i1, Throwable th) {
        this.f164936b = c24173i1;
        this.f164935a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f164936b).reportUnhandledException(this.f164935a);
    }
}
