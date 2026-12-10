package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.StartupParamsItem;
import io.appmetrica.analytics.StartupParamsItemStatus;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Uk */
/* JADX INFO: loaded from: classes12.dex */
public final class C23833Uk {

    /* JADX INFO: renamed from: a */
    public final C23881Wk f163930a = new C23881Wk();

    /* JADX INFO: renamed from: a */
    public final StartupParamsItem m144645a(IdentifiersResult identifiersResult) {
        StartupParamsItemStatus startupParamsItemStatus;
        String str = identifiersResult.f166092id;
        C23881Wk c23881Wk = this.f163930a;
        IdentifierStatus identifierStatus = identifiersResult.status;
        c23881Wk.getClass();
        int i3 = AbstractC23857Vk.f163972a[identifierStatus.ordinal()];
        if (i3 == 1) {
            startupParamsItemStatus = StartupParamsItemStatus.OK;
        } else if (i3 == 2) {
            startupParamsItemStatus = StartupParamsItemStatus.PROVIDER_UNAVAILABLE;
        } else if (i3 == 3) {
            startupParamsItemStatus = StartupParamsItemStatus.INVALID_VALUE_FROM_PROVIDER;
        } else if (i3 != 4) {
            startupParamsItemStatus = i3 != 5 ? StartupParamsItemStatus.UNKNOWN_ERROR : StartupParamsItemStatus.FEATURE_DISABLED;
        } else {
            startupParamsItemStatus = StartupParamsItemStatus.NETWORK_ERROR;
        }
        return new StartupParamsItem(str, startupParamsItemStatus, identifiersResult.errorExplanation);
    }
}
