package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.logging.Logging;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class SafeLoggingExecutor implements Executor {

    /* JADX INFO: renamed from: b */
    private final Executor f73033b;

    /* JADX INFO: loaded from: classes10.dex */
    static class SafeLoggingRunnable implements Runnable {

        /* JADX INFO: renamed from: b */
        private final Runnable f73034b;

        SafeLoggingRunnable(Runnable runnable) {
            this.f73034b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f73034b.run();
            } catch (Exception e3) {
                Logging.m66904d("Executor", "Background execution failure.", e3);
            }
        }
    }

    SafeLoggingExecutor(Executor executor) {
        this.f73033b = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f73033b.execute(new SafeLoggingRunnable(runnable));
    }
}
