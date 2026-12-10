package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w9 */
/* JADX INFO: loaded from: classes.dex */
public final class C24546w9 implements IHandlerExecutor {

    /* JADX INFO: renamed from: a */
    public final Looper f165899a;

    /* JADX INFO: renamed from: b */
    public final Handler f165900b;

    /* JADX INFO: renamed from: c */
    public final HandlerThreadC23895Xa f165901c;

    public C24546w9(HandlerThreadC23895Xa handlerThreadC23895Xa) {
        this(handlerThreadC23895Xa, handlerThreadC23895Xa.getLooper(), new Handler(handlerThreadC23895Xa.getLooper()));
    }

    @VisibleForTesting
    public C24546w9(@NonNull HandlerThreadC23895Xa handlerThreadC23895Xa, @NonNull Looper looper, @NonNull Handler handler) {
        this.f165901c = handlerThreadC23895Xa;
        this.f165899a = looper;
        this.f165900b = handler;
    }

    public C24546w9(@NonNull String str) {
        this(m145932a(str));
    }

    /* JADX INFO: renamed from: a */
    public static HandlerThreadC23895Xa m145932a(String str) {
        HandlerThreadC23895Xa handlerThreadC23895Xa = new HandlerThreadC23895Xa(str + "-" + ThreadFactoryC24024cd.f164520a.incrementAndGet());
        handlerThreadC23895Xa.start();
        return handlerThreadC23895Xa;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor, java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f165900b.post(runnable);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void executeDelayed(@NonNull Runnable runnable, long j3) {
        this.f165900b.postDelayed(runnable, TimeUnit.MILLISECONDS.toMillis(j3));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void executeDelayed(@NonNull Runnable runnable, long j3, @NonNull TimeUnit timeUnit) {
        this.f165900b.postDelayed(runnable, timeUnit.toMillis(j3));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor
    @NonNull
    public final Handler getHandler() {
        return this.f165900b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor
    @NonNull
    public final Looper getLooper() {
        return this.f165899a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final boolean isRunning() {
        boolean z2;
        HandlerThreadC23895Xa handlerThreadC23895Xa = this.f165901c;
        synchronized (handlerThreadC23895Xa) {
            z2 = handlerThreadC23895Xa.f164125a;
        }
        return z2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void remove(@NonNull Runnable runnable) {
        this.f165900b.removeCallbacks(runnable);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void removeAll() {
        this.f165900b.removeCallbacksAndMessages(null);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final void stopRunning() {
        HandlerThreadC23895Xa handlerThreadC23895Xa = this.f165901c;
        synchronized (handlerThreadC23895Xa) {
            handlerThreadC23895Xa.f164125a = false;
            handlerThreadC23895Xa.interrupt();
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final <T> Future<T> submit(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        this.f165900b.post(futureTask);
        return futureTask;
    }
}
