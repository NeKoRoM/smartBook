package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.json.C14170v8;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
abstract class AbstractTransformFuture<I, O, F, T> extends FluentFuture.TrustedFuture<O> implements Runnable {

    /* JADX INFO: renamed from: j */
    ListenableFuture f88333j;

    /* JADX INFO: renamed from: k */
    Object f88334k;

    /* JADX INFO: loaded from: classes14.dex */
    private static final class AsyncTransformFuture<I, O> extends AbstractTransformFuture<I, O, AsyncFunction<? super I, ? extends O>, ListenableFuture<? extends O>> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public ListenableFuture mo82005H(AsyncFunction asyncFunction, Object obj) {
            ListenableFuture listenableFutureApply = asyncFunction.apply(obj);
            Preconditions.m79305s(listenableFutureApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", asyncFunction);
            return listenableFutureApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public void mo82006I(ListenableFuture listenableFuture) {
            mo81940D(listenableFuture);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class TransformFuture<I, O> extends AbstractTransformFuture<I, O, Function<? super I, ? extends O>, O> {
        TransformFuture(ListenableFuture listenableFuture, Function function) {
            super(listenableFuture, function);
        }

        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        /* JADX INFO: renamed from: I */
        void mo82006I(Object obj) {
            mo81938B(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public Object mo82005H(Function function, Object obj) {
            return function.apply(obj);
        }
    }

    AbstractTransformFuture(ListenableFuture listenableFuture, Object obj) {
        this.f88333j = (ListenableFuture) Preconditions.m79303q(listenableFuture);
        this.f88334k = Preconditions.m79303q(obj);
    }

    /* JADX INFO: renamed from: G */
    static ListenableFuture m82004G(ListenableFuture listenableFuture, Function function, Executor executor) {
        Preconditions.m79303q(function);
        TransformFuture transformFuture = new TransformFuture(listenableFuture, function);
        listenableFuture.addListener(transformFuture, MoreExecutors.m82168f(executor, transformFuture));
        return transformFuture;
    }

    /* JADX INFO: renamed from: H */
    abstract Object mo82005H(Object obj, Object obj2);

    /* JADX INFO: renamed from: I */
    abstract void mo82006I(Object obj);

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: m */
    protected final void mo81902m() {
        m81944x(this.f88333j);
        this.f88333j = null;
        this.f88334k = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.f88333j;
        Object obj = this.f88334k;
        if ((isCancelled() | (listenableFuture == null)) || (obj == null)) {
            return;
        }
        this.f88333j = null;
        if (listenableFuture.isCancelled()) {
            mo81940D(listenableFuture);
            return;
        }
        try {
            try {
                Object objMo82005H = mo82005H(obj, Futures.m82126b(listenableFuture));
                this.f88334k = null;
                mo82006I(objMo82005H);
            } catch (Throwable th) {
                try {
                    mo81939C(th);
                } finally {
                    this.f88334k = null;
                }
            }
        } catch (Error e3) {
            mo81939C(e3);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e4) {
            mo81939C(e4);
        } catch (ExecutionException e5) {
            mo81939C(e5.getCause());
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: y */
    protected String mo81903y() {
        String string;
        ListenableFuture listenableFuture = this.f88333j;
        Object obj = this.f88334k;
        String strMo81903y = super.mo81903y();
        if (listenableFuture != null) {
            String strValueOf = String.valueOf(listenableFuture);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 16);
            sb.append("inputFuture=[");
            sb.append(strValueOf);
            sb.append("], ");
            string = sb.toString();
        } else {
            string = "";
        }
        if (obj == null) {
            if (strMo81903y == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strMo81903y.length() != 0 ? strValueOf2.concat(strMo81903y) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 11 + strValueOf3.length());
        sb2.append(string);
        sb2.append("function=[");
        sb2.append(strValueOf3);
        sb2.append(C14170v8.i.f104248e);
        return sb2.toString();
    }
}
