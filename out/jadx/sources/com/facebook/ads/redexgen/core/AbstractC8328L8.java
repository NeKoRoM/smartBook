package com.facebook.ads.redexgen.core;

import com.facebook.ads.AdError;
import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.L8 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8328L8 {
    public static AdError A00(C8242Jg c8242Jg) {
        if (c8242Jg.A03().isPublicError()) {
            return new AdError(c8242Jg.A03().getErrorCode(), c8242Jg.A04());
        }
        return new AdError(AdErrorType.UNKNOWN_ERROR.getErrorCode(), AdErrorType.UNKNOWN_ERROR.getDefaultErrorMessage());
    }
}
