package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zn */
/* JADX INFO: loaded from: classes12.dex */
public final class C24638zn implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f166084a = "WebView interface setup is successful.";

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        ((PublicLogger) obj).info(this.f166084a, new Object[0]);
    }
}
