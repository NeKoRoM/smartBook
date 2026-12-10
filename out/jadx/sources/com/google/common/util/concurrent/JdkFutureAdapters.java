package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
@Beta
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class JdkFutureAdapters {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    static class ListenableFutureAdapter<V> extends ForwardingFuture<V> implements ListenableFuture<V> {

        /* JADX INFO: renamed from: g */
        private static final ThreadFactory f88508g;

        /* JADX INFO: renamed from: h */
        private static final Executor f88509h;

        /* JADX INFO: renamed from: b */
        private final Executor f88510b;

        /* JADX INFO: renamed from: c */
        private final ExecutionList f88511c;

        /* JADX INFO: renamed from: d */
        private final AtomicBoolean f88512d;

        /* JADX INFO: renamed from: f */
        private final Future f88513f;

        static {
            ThreadFactory threadFactoryM82223b = new ThreadFactoryBuilder().m82224e(true).m82225f("ListenableFutureAdapter-thread-%d").m82223b();
            f88508g = threadFactoryM82223b;
            f88509h = Executors.newCachedThreadPool(threadFactoryM82223b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: D */
        public /* synthetic */ void m82149D() {
            try {
                Uninterruptibles.m82233a(this.f88513f);
            } catch (Throwable unused) {
            }
            this.f88511c.m82110b();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public Future mo80088M() {
            return this.f88513f;
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public void addListener(Runnable runnable, Executor executor) {
            this.f88511c.m82109a(runnable, executor);
            if (this.f88512d.compareAndSet(false, true)) {
                if (this.f88513f.isDone()) {
                    this.f88511c.m82110b();
                } else {
                    this.f88510b.execute(new Runnable() { // from class: com.google.common.util.concurrent.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f88623b.m82149D();
                        }
                    });
                }
            }
        }
    }
}
