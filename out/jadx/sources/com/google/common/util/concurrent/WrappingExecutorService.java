package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@CanIgnoreReturnValue
@ElementTypesAreNonnullByDefault
@GwtIncompatible
abstract class WrappingExecutorService implements ExecutorService {

    /* JADX INFO: renamed from: b */
    private final ExecutorService f88617b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m82236b(Callable callable) {
        try {
            callable.call();
        } catch (Exception e3) {
            Throwables.m79387o(e3);
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: e */
    private ImmutableList m82237e(Collection collection) {
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            builderM80202o.mo80186a(mo82171d((Callable) it.next()));
        }
        return builderM80202o.m80218m();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j3, TimeUnit timeUnit) {
        return this.f88617b.awaitTermination(j3, timeUnit);
    }

    /* JADX INFO: renamed from: c */
    protected Runnable mo82170c(Runnable runnable) {
        final Callable callableMo82171d = mo82171d(Executors.callable(runnable, null));
        return new Runnable() { // from class: com.google.common.util.concurrent.e
            @Override // java.lang.Runnable
            public final void run() {
                WrappingExecutorService.m82236b(callableMo82171d);
            }
        };
    }

    /* JADX INFO: renamed from: d */
    protected abstract Callable mo82171d(Callable callable);

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f88617b.execute(mo82170c(runnable));
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection collection) {
        return this.f88617b.invokeAll(m82237e(collection));
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection collection, long j3, TimeUnit timeUnit) {
        return this.f88617b.invokeAll(m82237e(collection), j3, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection) {
        return this.f88617b.invokeAny(m82237e(collection));
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection, long j3, TimeUnit timeUnit) {
        return this.f88617b.invokeAny(m82237e(collection), j3, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f88617b.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f88617b.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.f88617b.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        return this.f88617b.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        return this.f88617b.submit(mo82170c(runnable));
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable, Object obj) {
        return this.f88617b.submit(mo82170c(runnable), obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        return this.f88617b.submit(mo82171d((Callable) Preconditions.m79303q(callable)));
    }
}
