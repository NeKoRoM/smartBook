package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e0 */
/* JADX INFO: loaded from: classes10.dex */
public final class RunnableC24064e0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24118g0 f164626a;

    public RunnableC24064e0(C24118g0 c24118g0) {
        this.f164626a = c24118g0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24118g0 c24118g0 = this.f164626a;
        synchronized (c24118g0) {
            if (c24118g0.f164821a != null && c24118g0.m145155a()) {
                try {
                    c24118g0.f164824d = null;
                    c24118g0.f164821a.unbindService(c24118g0.f164829i);
                } catch (Throwable unused) {
                }
            }
            c24118g0.f164824d = null;
        }
    }
}
