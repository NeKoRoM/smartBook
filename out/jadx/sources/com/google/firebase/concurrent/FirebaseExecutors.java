package com.google.firebase.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes14.dex */
public class FirebaseExecutors {

    /* JADX INFO: loaded from: classes12.dex */
    private enum DirectExecutor implements Executor {
        INSTANCE;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m82623a() {
        return DirectExecutor.INSTANCE;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m82624b(Executor executor, int i3) {
        return new LimitedConcurrencyExecutor(executor, i3);
    }

    /* JADX INFO: renamed from: c */
    public static Executor m82625c(Executor executor) {
        return new SequentialExecutor(executor);
    }
}
