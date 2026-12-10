package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.I */
/* JADX INFO: loaded from: classes4.dex */
public final class C23525I {
    /* JADX INFO: renamed from: a */
    public static AdvIdentifiersResult.AdvId m144230a(IdentifiersResult identifiersResult) {
        AdvIdentifiersResult.Details details;
        String str = identifiersResult == null ? null : identifiersResult.f166092id;
        if (identifiersResult == null) {
            details = AdvIdentifiersResult.Details.INTERNAL_ERROR;
        } else {
            int i3 = AbstractC23501H.f163302a[identifiersResult.status.ordinal()];
            if (i3 == 1) {
                details = AdvIdentifiersResult.Details.OK;
            } else if (i3 == 2) {
                details = AdvIdentifiersResult.Details.NO_STARTUP;
            } else if (i3 == 3) {
                details = AdvIdentifiersResult.Details.FEATURE_DISABLED;
            } else if (i3 != 4) {
                details = i3 != 5 ? AdvIdentifiersResult.Details.INTERNAL_ERROR : AdvIdentifiersResult.Details.INVALID_ADV_ID;
            } else {
                details = AdvIdentifiersResult.Details.IDENTIFIER_PROVIDER_UNAVAILABLE;
            }
        }
        return new AdvIdentifiersResult.AdvId(str, details, identifiersResult != null ? identifiersResult.errorExplanation : null);
    }
}
