package com.yandex.metrica.impl.p356ob;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xn */
/* JADX INFO: loaded from: classes9.dex */
class ExecutorC21140xn implements Executor {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Handler f149219a;

    ExecutorC21140xn(C21167yn c21167yn, Handler handler) {
        this.f149219a = handler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f149219a.post(runnable);
    }
}
