package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g1 */
/* JADX INFO: loaded from: classes12.dex */
public final class RunnableC24119g1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164830a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f164831b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Throwable f164832c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24173i1 f164833d;

    public RunnableC24119g1(C24173i1 c24173i1, String str, String str2, Throwable th) {
        this.f164833d = c24173i1;
        this.f164830a = str;
        this.f164831b = str2;
        this.f164832c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f164833d).reportError(this.f164830a, this.f164831b, this.f164832c);
    }
}
