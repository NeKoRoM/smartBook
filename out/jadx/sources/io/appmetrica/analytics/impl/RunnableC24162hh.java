package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hh */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC24162hh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AdRevenue f164978a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24606yh f164979b;

    public RunnableC24162hh(C24606yh c24606yh, AdRevenue adRevenue) {
        this.f164979b = c24606yh;
        this.f164978a = adRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f164979b;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportAdRevenue(this.f164978a);
    }
}
