package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.V0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC23837V0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f163933a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f163934b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24173i1 f163935c;

    public RunnableC23837V0(C24173i1 c24173i1, String str, String str2) {
        this.f163935c = c24173i1;
        this.f163933a = str;
        this.f163934b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24329o0 c24329o0 = this.f163935c.f165001a;
        String str = this.f163933a;
        String str2 = this.f163934b;
        c24329o0.getClass();
        C24303n0.m145522g().putAppEnvironmentValue(str, str2);
    }
}
