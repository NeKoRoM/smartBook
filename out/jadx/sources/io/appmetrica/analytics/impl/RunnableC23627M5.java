package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.M5 */
/* JADX INFO: loaded from: classes14.dex */
public final class RunnableC23627M5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final List f163558a;

    /* JADX INFO: renamed from: b */
    public final IHandlerExecutor f163559b = C24235ka.m145367h().m145389u().m145893a();

    /* JADX INFO: renamed from: c */
    public final WaitForActivationDelayBarrier f163560c = C24235ka.m145367h().m145370a();

    public RunnableC23627M5(List list) {
        this.f163558a = list;
    }

    /* JADX INFO: renamed from: a */
    public static final void m144377a(RunnableC23627M5 runnableC23627M5) {
        Iterator it = runnableC23627M5.f163558a.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f163560c.subscribe(TimeUnit.SECONDS.toMillis(10L), this.f163559b, new ActivationBarrierCallback() { // from class: io.appmetrica.analytics.impl.lo
            @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback
            public final void onWaitFinished() {
                RunnableC23627M5.m144377a(this.f165283a);
            }
        });
    }
}
