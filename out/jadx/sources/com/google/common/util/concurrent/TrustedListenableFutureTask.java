package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.json.C14170v8;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
class TrustedListenableFutureTask<V> extends FluentFuture.TrustedFuture<V> implements RunnableFuture<V> {

    /* JADX INFO: renamed from: j */
    private volatile InterruptibleTask f88610j;

    /* JADX INFO: loaded from: classes14.dex */
    private final class TrustedFutureInterruptibleAsyncTask extends InterruptibleTask<ListenableFuture<V>> {

        /* JADX INFO: renamed from: d */
        private final AsyncCallable f88611d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ TrustedListenableFutureTask f88612f;

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: a */
        void mo82089a(Throwable th) {
            this.f88612f.mo81939C(th);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: d */
        final boolean mo82091d() {
            return this.f88612f.isDone();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: f */
        String mo82085f() {
            return this.f88611d.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo82090b(ListenableFuture listenableFuture) {
            this.f88612f.mo81940D(listenableFuture);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public ListenableFuture mo82084e() {
            return (ListenableFuture) Preconditions.m79305s(this.f88611d.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.f88611d);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private final class TrustedFutureInterruptibleTask extends InterruptibleTask<V> {

        /* JADX INFO: renamed from: d */
        private final Callable f88613d;

        TrustedFutureInterruptibleTask(Callable callable) {
            this.f88613d = (Callable) Preconditions.m79303q(callable);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: a */
        void mo82089a(Throwable th) {
            TrustedListenableFutureTask.this.mo81939C(th);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: b */
        void mo82090b(Object obj) {
            TrustedListenableFutureTask.this.mo81938B(obj);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: d */
        final boolean mo82091d() {
            return TrustedListenableFutureTask.this.isDone();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: e */
        Object mo82084e() {
            return this.f88613d.call();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: f */
        String mo82085f() {
            return this.f88613d.toString();
        }
    }

    TrustedListenableFutureTask(Callable callable) {
        this.f88610j = new TrustedFutureInterruptibleTask(callable);
    }

    /* JADX INFO: renamed from: G */
    static TrustedListenableFutureTask m82229G(Runnable runnable, Object obj) {
        return new TrustedListenableFutureTask(Executors.callable(runnable, obj));
    }

    /* JADX INFO: renamed from: H */
    static TrustedListenableFutureTask m82230H(Callable callable) {
        return new TrustedListenableFutureTask(callable);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: m */
    protected void mo81902m() {
        InterruptibleTask interruptibleTask;
        super.mo81902m();
        if (m81941E() && (interruptibleTask = this.f88610j) != null) {
            interruptibleTask.m82145c();
        }
        this.f88610j = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        InterruptibleTask interruptibleTask = this.f88610j;
        if (interruptibleTask != null) {
            interruptibleTask.run();
        }
        this.f88610j = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: y */
    protected String mo81903y() {
        InterruptibleTask interruptibleTask = this.f88610j;
        if (interruptibleTask == null) {
            return super.mo81903y();
        }
        String strValueOf = String.valueOf(interruptibleTask);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 7);
        sb.append("task=[");
        sb.append(strValueOf);
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
