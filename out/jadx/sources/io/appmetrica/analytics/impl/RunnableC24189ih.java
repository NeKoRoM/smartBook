package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ih */
/* JADX INFO: loaded from: classes14.dex */
public final class RunnableC24189ih implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ECommerceEvent f165064a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24606yh f165065b;

    public RunnableC24189ih(C24606yh c24606yh, ECommerceEvent eCommerceEvent) {
        this.f165065b = c24606yh;
        this.f165064a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165065b;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportECommerce(this.f165064a);
    }
}
