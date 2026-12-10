package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.j5 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24204j5 {

    /* JADX INFO: renamed from: a */
    public final String f165081a;

    public C24204j5(String str) {
        this.f165081a = str;
    }

    /* JADX INFO: renamed from: a */
    public final PublicLogger m145340a() {
        return LoggerStorage.getOrCreatePublicLogger(this.f165081a);
    }
}
