package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.An */
/* JADX INFO: loaded from: classes6.dex */
public final class C23353An implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f162975a = "WebView interface setup failed because javascript is disabled for the WebView.";

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        ((PublicLogger) obj).warning(this.f162975a, new Object[0]);
    }
}
