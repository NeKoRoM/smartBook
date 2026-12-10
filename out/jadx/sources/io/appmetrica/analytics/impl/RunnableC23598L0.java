package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.L0 */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC23598L0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Revenue f163510a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163511b;

    public RunnableC23598L0(C24173i1 c24173i1, Revenue revenue) {
        this.f163511b = c24173i1;
        this.f163510a = revenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f163511b).reportRevenue(this.f163510a);
    }
}
