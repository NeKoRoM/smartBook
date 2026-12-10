package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d1 */
/* JADX INFO: loaded from: classes11.dex */
public final class RunnableC24039d1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164569a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f164570b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24173i1 f164571c;

    public RunnableC24039d1(C24173i1 c24173i1, String str, String str2) {
        this.f164571c = c24173i1;
        this.f164569a = str;
        this.f164570b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f164571c).reportEvent(this.f164569a, this.f164570b);
    }
}
