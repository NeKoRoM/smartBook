package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC24092f1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164762a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Throwable f164763b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24173i1 f164764c;

    public RunnableC24092f1(C24173i1 c24173i1, String str, Throwable th) {
        this.f164764c = c24173i1;
        this.f164762a = str;
        this.f164763b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f164764c).reportError(this.f164762a, this.f164763b);
    }
}
