package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes13.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class CombinedFuture<V> extends AggregateFuture<Object, V> {

    /* JADX INFO: renamed from: p */
    private CombinedFutureInterruptibleTask f88425p;

    /* JADX INFO: loaded from: classes.dex */
    private final class AsyncCallableInterruptibleTask extends CombinedFuture<V>.CombinedFutureInterruptibleTask<ListenableFuture<V>> {

        /* JADX INFO: renamed from: f */
        private final AsyncCallable f88426f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ CombinedFuture f88427g;

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: f */
        String mo82085f() {
            return this.f88426f.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public ListenableFuture mo82084e() {
            return (ListenableFuture) Preconditions.m79305s(this.f88426f.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.f88426f);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.CombinedFuture.CombinedFutureInterruptibleTask
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo82086i(ListenableFuture listenableFuture) {
            this.f88427g.mo81940D(listenableFuture);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private final class CallableInterruptibleTask extends CombinedFuture<V>.CombinedFutureInterruptibleTask<V> {

        /* JADX INFO: renamed from: f */
        private final Callable f88428f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ CombinedFuture f88429g;

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: e */
        Object mo82084e() {
            return this.f88428f.call();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: f */
        String mo82085f() {
            return this.f88428f.toString();
        }

        @Override // com.google.common.util.concurrent.CombinedFuture.CombinedFutureInterruptibleTask
        /* JADX INFO: renamed from: i */
        void mo82086i(Object obj) {
            this.f88429g.mo81938B(obj);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private abstract class CombinedFutureInterruptibleTask<T> extends InterruptibleTask<T> {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ CombinedFuture f88430d;

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: a */
        final void mo82089a(Throwable th) {
            this.f88430d.f88425p = null;
            if (th instanceof ExecutionException) {
                this.f88430d.mo81939C(((ExecutionException) th).getCause());
            } else if (th instanceof CancellationException) {
                this.f88430d.cancel(false);
            } else {
                this.f88430d.mo81939C(th);
            }
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: b */
        final void mo82090b(Object obj) {
            this.f88430d.f88425p = null;
            mo82086i(obj);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        /* JADX INFO: renamed from: d */
        final boolean mo82091d() {
            return this.f88430d.isDone();
        }

        /* JADX INFO: renamed from: i */
        abstract void mo82086i(Object obj);
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    /* JADX INFO: renamed from: F */
    void mo82010F(AggregateFuture.ReleaseResourcesReason releaseResourcesReason) {
        super.mo82010F(releaseResourcesReason);
        if (releaseResourcesReason == AggregateFuture.ReleaseResourcesReason.OUTPUT_FUTURE_DONE) {
            this.f88425p = null;
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: w */
    protected void mo81943w() {
        CombinedFutureInterruptibleTask combinedFutureInterruptibleTask = this.f88425p;
        if (combinedFutureInterruptibleTask != null) {
            combinedFutureInterruptibleTask.m82145c();
        }
    }
}
