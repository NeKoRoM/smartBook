package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.I0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC23526I0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f163360a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163361b;

    public RunnableC23526I0(C24173i1 c24173i1, boolean z2) {
        this.f163361b = c24173i1;
        this.f163360a = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24329o0 c24329o0 = this.f163361b.f165001a;
        boolean z2 = this.f163360a;
        c24329o0.getClass();
        C24303n0.m145522g().setDataSendingEnabled(z2);
    }
}
