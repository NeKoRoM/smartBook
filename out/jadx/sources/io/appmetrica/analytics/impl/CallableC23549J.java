package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.J */
/* JADX INFO: loaded from: classes10.dex */
public final class CallableC23549J implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23764S f163422a;

    public CallableC23549J(C23764S c23764s) {
        this.f163422a = c23764s;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C23764S c23764s = this.f163422a;
        AdTrackingInfoResult adTrackingInfoResultM144538a = C23764S.m144538a(c23764s, c23764s.f163813k);
        C23764S c23764s2 = this.f163422a;
        AdTrackingInfoResult adTrackingInfoResultM144539b = C23764S.m144539b(c23764s2, c23764s2.f163813k);
        C23764S c23764s3 = this.f163422a;
        c23764s.f163815m = new AdvertisingIdsHolder(adTrackingInfoResultM144538a, adTrackingInfoResultM144539b, c23764s3.f163809g.mo144310a(c23764s3.f163805c) ? c23764s3.f163812j.mo144055a(c23764s3.f163813k, new C24446sd()) : new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "identifiers collecting is forbidden for unknown reason"));
        return null;
    }
}
