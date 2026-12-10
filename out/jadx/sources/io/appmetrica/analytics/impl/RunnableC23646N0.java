package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.N0 */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC23646N0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AdRevenue f163594a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163595b;

    public RunnableC23646N0(C24173i1 c24173i1, AdRevenue adRevenue) {
        this.f163595b = c24173i1;
        this.f163594a = adRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f163595b).reportAdRevenue(this.f163594a);
    }
}
