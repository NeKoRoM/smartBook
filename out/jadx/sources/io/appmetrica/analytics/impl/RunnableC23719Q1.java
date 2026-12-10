package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Q1 */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC23719Q1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC24524vd f163736a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24622z7 f163737b;

    public RunnableC23719Q1(C23766S1 c23766s1, C24622z7 c24622z7) {
        this.f163736a = c23766s1;
        this.f163737b = c24622z7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f163736a.consume(this.f163737b);
    }
}
