package io.appmetrica.analytics.coreapi.internal.executors;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public class InterruptionSafeThread extends Thread implements IInterruptionSafeThread {

    /* JADX INFO: renamed from: a */
    private volatile boolean f162731a;

    public InterruptionSafeThread() {
        this.f162731a = true;
    }

    @VisibleForTesting
    public InterruptionSafeThread(@NonNull Runnable runnable) {
        super(runnable);
        this.f162731a = true;
    }

    public InterruptionSafeThread(@NonNull Runnable runnable, @NonNull String str) {
        super(runnable, str);
        this.f162731a = true;
    }

    public InterruptionSafeThread(@NonNull String str) {
        super(str);
        this.f162731a = true;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public synchronized boolean isRunning() {
        return this.f162731a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public synchronized void stopRunning() {
        this.f162731a = false;
        interrupt();
    }
}
