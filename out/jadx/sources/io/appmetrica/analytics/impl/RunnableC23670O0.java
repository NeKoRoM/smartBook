package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.O0 */
/* JADX INFO: loaded from: classes11.dex */
public final class RunnableC23670O0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ECommerceEvent f163635a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163636b;

    public RunnableC23670O0(C24173i1 c24173i1, ECommerceEvent eCommerceEvent) {
        this.f163636b = c24173i1;
        this.f163635a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f163636b).reportECommerce(this.f163635a);
    }
}
