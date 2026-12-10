package io.appmetrica.analytics.impl;

import android.os.HandlerThread;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Xa */
/* JADX INFO: loaded from: classes13.dex */
public final class HandlerThreadC23895Xa extends HandlerThread implements IInterruptionSafeThread {

    /* JADX INFO: renamed from: a */
    public volatile boolean f164125a;

    public HandlerThreadC23895Xa(@NonNull String str) {
        super(str);
        this.f164125a = true;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final synchronized boolean isRunning() {
        return this.f164125a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final synchronized void stopRunning() {
        this.f164125a = false;
        interrupt();
    }
}
