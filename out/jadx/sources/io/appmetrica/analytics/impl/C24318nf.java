package io.appmetrica.analytics.impl;

import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nf */
/* JADX INFO: loaded from: classes2.dex */
public final class C24318nf implements InterfaceC24266lf {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24474tf f165421a;

    public C24318nf(C24474tf c24474tf) {
        this.f165421a = c24474tf;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24266lf
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void mo145447a() {
        C24474tf c24474tf = this.f165421a;
        C24547wa c24547wa = c24474tf.f165772b;
        C24292mf c24292mf = new C24292mf(c24474tf);
        c24547wa.getClass();
        try {
            FutureTask futureTask = new FutureTask(new CallableC24521va(c24547wa));
            C24235ka.f165164C.f165170d.f165836a.getClass();
            new InterruptionSafeThread(futureTask, "IAA-SHMSR-" + ThreadFactoryC24024cd.f164520a.incrementAndGet()).start();
            C23445Ef c23445Ef = (C23445Ef) futureTask.get(5L, TimeUnit.SECONDS);
            AbstractC24168hn.m145262a(c24547wa.f165903b);
            C24474tf.m145836a(c24474tf, c23445Ef, C24474tf.m145835a(c24474tf));
        } catch (Throwable th) {
            try {
                c24292mf.mo144285a(th);
            } finally {
                AbstractC24168hn.m145262a(c24547wa.f165903b);
            }
        }
    }
}
