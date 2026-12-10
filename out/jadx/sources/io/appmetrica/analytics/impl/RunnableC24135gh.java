package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gh */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC24135gh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Revenue f164890a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24606yh f164891b;

    public RunnableC24135gh(C24606yh c24606yh, Revenue revenue) {
        this.f164891b = c24606yh;
        this.f164890a = revenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f164891b;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportRevenue(this.f164890a);
    }
}
