package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Bn */
/* JADX INFO: loaded from: classes13.dex */
public final class C23378Bn implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Throwable f163015a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f163016b = "WebView interface setup failed because of an exception.";

    public C23378Bn(Throwable th) {
        this.f163015a = th;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        ((PublicLogger) obj).error(this.f163015a, this.f163016b, new Object[0]);
    }
}
