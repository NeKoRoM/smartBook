package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.T0 */
/* JADX INFO: loaded from: classes9.dex */
public final class RunnableC23789T0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f163852a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f163853b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24173i1 f163854c;

    public RunnableC23789T0(C24173i1 c24173i1, String str, String str2) {
        this.f163854c = c24173i1;
        this.f163852a = str;
        this.f163853b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f163854c).mo143936b(this.f163852a, this.f163853b);
    }
}
