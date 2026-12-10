package com.yandex.metrica.impl.p356ob;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.on */
/* JADX INFO: loaded from: classes9.dex */
public class ExecutorC20897on implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }
}
