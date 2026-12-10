package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yf */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24604yf implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC23565Jf f165996a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Throwable f165997b;

    public RunnableC24604yf(InterfaceC23565Jf interfaceC23565Jf, Throwable th) {
        this.f165996a = interfaceC23565Jf;
        this.f165997b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f165996a.mo144285a(this.f165997b);
    }
}
