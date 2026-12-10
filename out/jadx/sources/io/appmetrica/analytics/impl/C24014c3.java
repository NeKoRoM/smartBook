package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.billinginterface.internal.ProductInfo;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c3 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24014c3 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ProductInfo f164458a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24041d3 f164459b;

    public C24014c3(C24041d3 c24041d3, ProductInfo productInfo) {
        this.f164459b = c24041d3;
        this.f164458a = productInfo;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        ((C24123g5) this.f164459b.f164572a).mo144385a(C23794T5.m144590a(new C23851Ve(this.f164458a)));
    }
}
