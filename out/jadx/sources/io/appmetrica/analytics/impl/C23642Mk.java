package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.StartupParamsCallback;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Mk */
/* JADX INFO: loaded from: classes.dex */
public final class C23642Mk extends HashMap {
    public C23642Mk() {
        put(EnumC23594Kk.UNKNOWN, StartupParamsCallback.Reason.UNKNOWN);
        put(EnumC23594Kk.NETWORK, StartupParamsCallback.Reason.NETWORK);
        put(EnumC23594Kk.PARSE, StartupParamsCallback.Reason.INVALID_RESPONSE);
    }
}
