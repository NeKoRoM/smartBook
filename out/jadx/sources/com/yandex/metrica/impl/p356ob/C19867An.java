package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.An */
/* JADX INFO: loaded from: classes8.dex */
public class C19867An extends ExecutorC20897on {
    @Override // com.yandex.metrica.impl.p356ob.ExecutorC20897on, java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }
}
