package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c1 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC24012c1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164456a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f164457b;

    public RunnableC24012c1(C24173i1 c24173i1, String str) {
        this.f164457b = c24173i1;
        this.f164456a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f164457b).reportEvent(this.f164456a);
    }
}
