package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ph */
/* JADX INFO: loaded from: classes10.dex */
public final class RunnableC24372ph implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AdRevenue f165531a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f165532b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24606yh f165533c;

    public RunnableC24372ph(C24606yh c24606yh, AdRevenue adRevenue, boolean z2) {
        this.f165533c = c24606yh;
        this.f165531a = adRevenue;
        this.f165532b = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165533c;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportAdRevenue(this.f165531a, this.f165532b);
    }
}
