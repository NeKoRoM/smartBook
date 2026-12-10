package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import com.google.common.util.concurrent.internal.InternalFutures;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.json.C14170v8;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Futures extends GwtFuturesCatchingSpecialization {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.Futures$1 */
    /* JADX INFO: loaded from: classes5.dex */
    class RunnableC114561 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Future f88480b;

        @Override // java.lang.Runnable
        public void run() {
            this.f88480b.cancel(false);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.Futures$2 */
    /* JADX INFO: loaded from: classes5.dex */
    class FutureC114572 implements Future<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Future f88481b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Function f88482c;

        /* JADX INFO: renamed from: a */
        private Object m82131a(Object obj) throws ExecutionException {
            try {
                return this.f88482c.apply(obj);
            } catch (Throwable th) {
                throw new ExecutionException(th);
            }
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z2) {
            return this.f88481b.cancel(z2);
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return m82131a(this.f88481b.get());
        }

        @Override // java.util.concurrent.Future
        public Object get(long j3, TimeUnit timeUnit) {
            return m82131a(this.f88481b.get(j3, timeUnit));
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f88481b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f88481b.isDone();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.Futures$3 */
    /* JADX INFO: loaded from: classes13.dex */
    class RunnableC114583 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InCompletionOrderState f88483b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ImmutableList f88484c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f88485d;

        @Override // java.lang.Runnable
        public void run() {
            this.f88483b.m82138f(this.f88484c, this.f88485d);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class CallbackListener<V> implements Runnable {

        /* JADX INFO: renamed from: b */
        final Future f88486b;

        /* JADX INFO: renamed from: c */
        final FutureCallback f88487c;

        CallbackListener(Future future, FutureCallback futureCallback) {
            this.f88486b = future;
            this.f88487c = futureCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thM82238a;
            Object obj = this.f88486b;
            if ((obj instanceof InternalFutureFailureAccess) && (thM82238a = InternalFutures.m82238a((InternalFutureFailureAccess) obj)) != null) {
                this.f88487c.onFailure(thM82238a);
                return;
            }
            try {
                this.f88487c.onSuccess(Futures.m82126b(this.f88486b));
            } catch (Error e3) {
                e = e3;
                this.f88487c.onFailure(e);
            } catch (RuntimeException e4) {
                e = e4;
                this.f88487c.onFailure(e);
            } catch (ExecutionException e5) {
                this.f88487c.onFailure(e5.getCause());
            }
        }

        public String toString() {
            return MoreObjects.m79259c(this).m79270j(this.f88487c).toString();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Beta
    @GwtCompatible
    @CanIgnoreReturnValue
    public static final class FutureCombiner<V> {

        /* JADX INFO: renamed from: com.google.common.util.concurrent.Futures$FutureCombiner$1 */
        /* JADX INFO: loaded from: classes11.dex */
        class CallableC114591 implements Callable<Void> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Runnable f88488b;

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.f88488b.run();
                return null;
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class InCompletionOrderFuture<T> extends AbstractFuture<T> {

        /* JADX INFO: renamed from: j */
        private InCompletionOrderState f88489j;

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean cancel(boolean z2) {
            InCompletionOrderState inCompletionOrderState = this.f88489j;
            if (!super.cancel(z2)) {
                return false;
            }
            Objects.requireNonNull(inCompletionOrderState);
            inCompletionOrderState.m82139g(z2);
            return true;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        /* JADX INFO: renamed from: m */
        protected void mo81902m() {
            this.f88489j = null;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        /* JADX INFO: renamed from: y */
        protected String mo81903y() {
            InCompletionOrderState inCompletionOrderState = this.f88489j;
            if (inCompletionOrderState == null) {
                return null;
            }
            int length = inCompletionOrderState.f88493d.length;
            int i3 = inCompletionOrderState.f88492c.get();
            StringBuilder sb = new StringBuilder(49);
            sb.append("inputCount=[");
            sb.append(length);
            sb.append("], remaining=[");
            sb.append(i3);
            sb.append(C14170v8.i.f104248e);
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class InCompletionOrderState<T> {

        /* JADX INFO: renamed from: a */
        private boolean f88490a;

        /* JADX INFO: renamed from: b */
        private boolean f88491b;

        /* JADX INFO: renamed from: c */
        private final AtomicInteger f88492c;

        /* JADX INFO: renamed from: d */
        private final ListenableFuture[] f88493d;

        /* JADX INFO: renamed from: e */
        private volatile int f88494e;

        /* JADX INFO: renamed from: e */
        private void m82137e() {
            if (this.f88492c.decrementAndGet() == 0 && this.f88490a) {
                for (ListenableFuture listenableFuture : this.f88493d) {
                    if (listenableFuture != null) {
                        listenableFuture.cancel(this.f88491b);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: f */
        public void m82138f(ImmutableList immutableList, int i3) {
            ListenableFuture listenableFuture = this.f88493d[i3];
            Objects.requireNonNull(listenableFuture);
            ListenableFuture listenableFuture2 = listenableFuture;
            this.f88493d[i3] = null;
            for (int i4 = this.f88494e; i4 < immutableList.size(); i4++) {
                if (((AbstractFuture) immutableList.get(i4)).mo81940D(listenableFuture2)) {
                    m82137e();
                    this.f88494e = i4 + 1;
                    return;
                }
            }
            this.f88494e = immutableList.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public void m82139g(boolean z2) {
            this.f88490a = true;
            if (!z2) {
                this.f88491b = false;
            }
            m82137e();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class NonCancellationPropagatingFuture<V> extends AbstractFuture.TrustedFuture<V> implements Runnable {

        /* JADX INFO: renamed from: j */
        private ListenableFuture f88495j;

        @Override // com.google.common.util.concurrent.AbstractFuture
        /* JADX INFO: renamed from: m */
        protected void mo81902m() {
            this.f88495j = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            ListenableFuture listenableFuture = this.f88495j;
            if (listenableFuture != null) {
                mo81940D(listenableFuture);
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        /* JADX INFO: renamed from: y */
        protected String mo81903y() {
            ListenableFuture listenableFuture = this.f88495j;
            if (listenableFuture == null) {
                return null;
            }
            String strValueOf = String.valueOf(listenableFuture);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 11);
            sb.append("delegate=[");
            sb.append(strValueOf);
            sb.append(C14170v8.i.f104248e);
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m82125a(ListenableFuture listenableFuture, FutureCallback futureCallback, Executor executor) {
        Preconditions.m79303q(futureCallback);
        listenableFuture.addListener(new CallbackListener(listenableFuture, futureCallback), executor);
    }

    /* JADX INFO: renamed from: b */
    public static Object m82126b(Future future) {
        Preconditions.m79312z(future.isDone(), "Future was expected to be done: %s", future);
        return Uninterruptibles.m82233a(future);
    }

    /* JADX INFO: renamed from: c */
    public static ListenableFuture m82127c() {
        ImmediateFuture.ImmediateCancelledFuture immediateCancelledFuture = ImmediateFuture.ImmediateCancelledFuture.f88504j;
        return immediateCancelledFuture != null ? immediateCancelledFuture : new ImmediateFuture.ImmediateCancelledFuture();
    }

    /* JADX INFO: renamed from: d */
    public static ListenableFuture m82128d(Throwable th) {
        Preconditions.m79303q(th);
        return new ImmediateFuture.ImmediateFailedFuture(th);
    }

    /* JADX INFO: renamed from: e */
    public static ListenableFuture m82129e(Object obj) {
        return obj == null ? ImmediateFuture.f88501c : new ImmediateFuture(obj);
    }

    /* JADX INFO: renamed from: f */
    public static ListenableFuture m82130f(ListenableFuture listenableFuture, Function function, Executor executor) {
        return AbstractTransformFuture.m82004G(listenableFuture, function, executor);
    }
}
