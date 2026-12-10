package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.J0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC23550J0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f163423a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163424b;

    public RunnableC23550J0(C24173i1 c24173i1, String str) {
        this.f163424b = c24173i1;
        this.f163423a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24329o0 c24329o0 = this.f163424b.f165001a;
        String str = this.f163423a;
        c24329o0.getClass();
        C24303n0.m145522g().setUserProfileID(str);
    }
}
