package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.eh */
/* JADX INFO: loaded from: classes10.dex */
public final class RunnableC24081eh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164715a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24606yh f164716b;

    public RunnableC24081eh(C24606yh c24606yh, String str) {
        this.f164716b = c24606yh;
        this.f164715a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f164716b;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).setUserProfileID(this.f164715a);
    }
}
