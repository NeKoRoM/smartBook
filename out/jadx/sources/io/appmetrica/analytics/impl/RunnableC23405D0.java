package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.D0 */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC23405D0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f163078a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163079b;

    public RunnableC23405D0(C24173i1 c24173i1, String str) {
        this.f163079b = c24173i1;
        this.f163078a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f163079b.m145310d().f164202b.m145987a(this.f163078a, false);
    }
}
