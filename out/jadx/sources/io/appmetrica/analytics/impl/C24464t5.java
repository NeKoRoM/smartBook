package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t5 */
/* JADX INFO: loaded from: classes8.dex */
public final class C24464t5 {

    /* JADX INFO: renamed from: a */
    public final PublicLogger f165755a;

    public C24464t5(String str) {
        this.f165755a = LoggerStorage.getOrCreatePublicLogger(str);
    }

    /* JADX INFO: renamed from: a */
    public final int m145829a(int i3) {
        if (i3 < 100) {
            this.f165755a.warning("Value passed as maxReportsInDatabaseCount is invalid. Should be greater than or equal to 100, but was: " + i3 + ". Default value (100) will be used", new Object[0]);
            return 100;
        }
        if (i3 <= 10000) {
            return i3;
        }
        this.f165755a.warning("Value passed as maxReportsInDatabaseCount is invalid. Should be less than or equal to 10000, but was: " + i3 + ". Default value (10000) will be used", new Object[0]);
        return 10000;
    }
}
