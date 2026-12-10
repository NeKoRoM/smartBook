package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.BiConsumer;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.V2 */
/* JADX INFO: loaded from: classes13.dex */
public final class C23839V2 implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23863W2 f163937a;

    public C23839V2(C23863W2 c23863w2) {
        this.f163937a = c23863w2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.BiConsumer
    public final void consume(Object obj, Object obj2) {
        Intent intent = (Intent) obj2;
        synchronized (this.f163937a) {
            try {
                C23863W2 c23863w2 = this.f163937a;
                c23863w2.f163990b = intent;
                Iterator it = c23863w2.f163989a.iterator();
                while (it.hasNext()) {
                    ((Consumer) it.next()).consume(intent);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
