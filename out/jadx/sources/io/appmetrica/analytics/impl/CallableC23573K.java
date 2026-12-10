package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.K */
/* JADX INFO: loaded from: classes13.dex */
public final class CallableC23573K implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f163474a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC23878Wh f163475b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23764S f163476c;

    public CallableC23573K(C23764S c23764s, Context context, InterfaceC23878Wh interfaceC23878Wh) {
        this.f163476c = c23764s;
        this.f163474a = context;
        this.f163475b = interfaceC23878Wh;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        AdvertisingIdsHolder advertisingIdsHolder = this.f163476c.f163815m;
        C23764S c23764s = this.f163476c;
        AdTrackingInfoResult adTrackingInfoResultM144538a = C23764S.m144538a(c23764s, this.f163474a);
        AdTrackingInfoResult google = advertisingIdsHolder.getGoogle();
        IdentifierStatus identifierStatus = adTrackingInfoResultM144538a.mStatus;
        IdentifierStatus identifierStatus2 = IdentifierStatus.OK;
        if (identifierStatus != identifierStatus2) {
            adTrackingInfoResultM144538a = new AdTrackingInfoResult(google.mAdTrackingInfo, identifierStatus, adTrackingInfoResultM144538a.mErrorExplanation);
        }
        AdTrackingInfoResult adTrackingInfoResultM144539b = C23764S.m144539b(this.f163476c, this.f163474a);
        AdTrackingInfoResult huawei = advertisingIdsHolder.getHuawei();
        IdentifierStatus identifierStatus3 = adTrackingInfoResultM144539b.mStatus;
        if (identifierStatus3 != identifierStatus2) {
            adTrackingInfoResultM144539b = new AdTrackingInfoResult(huawei.mAdTrackingInfo, identifierStatus3, adTrackingInfoResultM144539b.mErrorExplanation);
        }
        C23764S c23764s2 = this.f163476c;
        AdTrackingInfoResult adTrackingInfoResultMo144055a = c23764s2.f163809g.mo144310a(c23764s2.f163805c) ? c23764s2.f163812j.mo144055a(this.f163474a, this.f163475b) : new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
        AdTrackingInfoResult yandex = advertisingIdsHolder.getYandex();
        IdentifierStatus identifierStatus4 = adTrackingInfoResultMo144055a.mStatus;
        if (identifierStatus4 != identifierStatus2) {
            adTrackingInfoResultMo144055a = new AdTrackingInfoResult(yandex.mAdTrackingInfo, identifierStatus4, adTrackingInfoResultMo144055a.mErrorExplanation);
        }
        c23764s.f163815m = new AdvertisingIdsHolder(adTrackingInfoResultM144538a, adTrackingInfoResultM144539b, adTrackingInfoResultMo144055a);
        return null;
    }
}
