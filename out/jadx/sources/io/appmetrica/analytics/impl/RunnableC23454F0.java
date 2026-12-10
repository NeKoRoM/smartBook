package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.F0 */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC23454F0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f163212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163213b;

    public RunnableC23454F0(C24173i1 c24173i1, String str) {
        this.f163213b = c24173i1;
        this.f163212a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f163213b).mo144159b(this.f163212a);
    }
}
