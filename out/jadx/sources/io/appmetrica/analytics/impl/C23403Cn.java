package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Cn */
/* JADX INFO: loaded from: classes13.dex */
public final class C23403Cn {

    /* JADX INFO: renamed from: a */
    public final ArrayList f163076a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public PublicLogger f163077b;

    /* JADX INFO: renamed from: a */
    public final synchronized void m144053a(Consumer consumer) {
        try {
            PublicLogger publicLogger = this.f163077b;
            if (publicLogger == null) {
                this.f163076a.add(consumer);
            } else {
                consumer.consume(publicLogger);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
