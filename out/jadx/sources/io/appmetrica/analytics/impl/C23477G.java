package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.G */
/* JADX INFO: loaded from: classes10.dex */
public final class C23477G implements InterfaceC23404D {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23404D f163252a;

    public C23477G(@NonNull InterfaceC23404D interfaceC23404D) {
        this.f163252a = interfaceC23404D;
    }

    /* JADX INFO: renamed from: a */
    public static AdTrackingInfoResult m144176a(Provider provider) {
        AdTrackingInfoResult adTrackingInfoResult = (AdTrackingInfoResult) provider.get();
        AdTrackingInfo adTrackingInfo = adTrackingInfoResult.mAdTrackingInfo;
        return (adTrackingInfo == null || !"00000000-0000-0000-0000-000000000000".equals(adTrackingInfo.advId)) ? adTrackingInfoResult : new AdTrackingInfoResult(null, IdentifierStatus.INVALID_ADV_ID, "AdvId is invalid: 00000000-0000-0000-0000-000000000000");
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23404D
    @NonNull
    /* JADX INFO: renamed from: a */
    public final AdTrackingInfoResult mo144054a(@NonNull Context context) {
        return m144176a(new C23429E(this, context));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23404D
    @NonNull
    /* JADX INFO: renamed from: a */
    public final AdTrackingInfoResult mo144055a(@NonNull Context context, @NonNull InterfaceC23878Wh interfaceC23878Wh) {
        return m144176a(new C23453F(this, context, interfaceC23878Wh));
    }
}
