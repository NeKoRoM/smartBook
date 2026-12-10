package io.appmetrica.analytics.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sj */
/* JADX INFO: loaded from: classes6.dex */
public final class ExecutorC24452sj implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Handler f165712a;

    public ExecutorC24452sj(Handler handler) {
        this.f165712a = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f165712a.post(runnable);
    }
}
