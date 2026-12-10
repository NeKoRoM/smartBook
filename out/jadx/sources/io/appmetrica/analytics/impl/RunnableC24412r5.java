package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r5 */
/* JADX INFO: loaded from: classes7.dex */
public final class RunnableC24412r5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC24524vd f165633a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24438s5 f165634b;

    public RunnableC24412r5(C24438s5 c24438s5, InterfaceC24524vd interfaceC24524vd) {
        this.f165634b = c24438s5;
        this.f165633a = interfaceC24524vd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f165634b) {
            try {
                C24438s5 c24438s5 = this.f165634b;
                Object obj = c24438s5.f165670a;
                if (obj == null) {
                    c24438s5.f165671b.add(this.f165633a);
                } else {
                    this.f165633a.consume(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
