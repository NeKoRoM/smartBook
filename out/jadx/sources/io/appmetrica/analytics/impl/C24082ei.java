package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ei */
/* JADX INFO: loaded from: classes8.dex */
public final class C24082ei {

    /* JADX INFO: renamed from: a */
    public final Revenue f164717a;

    /* JADX INFO: renamed from: b */
    public final C23858Vl f164718b;

    /* JADX INFO: renamed from: c */
    public final C24060dm f164719c;

    /* JADX INFO: renamed from: d */
    public final C24060dm f164720d;

    /* JADX INFO: renamed from: e */
    public final PublicLogger f164721e;

    public C24082ei(Revenue revenue, PublicLogger publicLogger) {
        this.f164721e = publicLogger;
        this.f164717a = revenue;
        this.f164718b = new C23858Vl(30720, "revenue payload", publicLogger);
        this.f164719c = new C24060dm(new C23858Vl(184320, "receipt data", publicLogger), "<truncated data was not sent, exceeded the limit of 180kb>");
        this.f164720d = new C24060dm(new C23906Xl(1000, "receipt signature", publicLogger), "<truncated data was not sent, exceeded the limit of 180kb>");
    }
}
