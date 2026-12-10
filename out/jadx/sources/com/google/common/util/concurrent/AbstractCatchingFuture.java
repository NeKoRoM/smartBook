package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import com.google.common.util.concurrent.internal.InternalFutures;
import com.json.C14170v8;
import java.lang.Throwable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
abstract class AbstractCatchingFuture<V, X extends Throwable, F, T> extends FluentFuture.TrustedFuture<V> implements Runnable {

    /* JADX INFO: renamed from: j */
    ListenableFuture f88231j;

    /* JADX INFO: renamed from: k */
    Class f88232k;

    /* JADX INFO: renamed from: l */
    Object f88233l;

    /* JADX INFO: loaded from: classes14.dex */
    private static final class AsyncCatchingFuture<V, X extends Throwable> extends AbstractCatchingFuture<V, X, AsyncFunction<? super X, ? extends V>, ListenableFuture<? extends V>> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public ListenableFuture mo81900G(AsyncFunction asyncFunction, Throwable th) {
            ListenableFuture listenableFutureApply = asyncFunction.apply(th);
            Preconditions.m79305s(listenableFutureApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", asyncFunction);
            return listenableFutureApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public void mo81901H(ListenableFuture listenableFuture) {
            mo81940D(listenableFuture);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class CatchingFuture<V, X extends Throwable> extends AbstractCatchingFuture<V, X, Function<? super X, ? extends V>, V> {
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* JADX INFO: renamed from: H */
        void mo81901H(Object obj) {
            mo81938B(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public Object mo81900G(Function function, Throwable th) {
            return function.apply(th);
        }
    }

    /* JADX INFO: renamed from: G */
    abstract Object mo81900G(Object obj, Throwable th);

    /* JADX INFO: renamed from: H */
    abstract void mo81901H(Object obj);

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: m */
    protected final void mo81902m() {
        m81944x(this.f88231j);
        this.f88231j = null;
        this.f88232k = null;
        this.f88233l = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM82126b;
        ListenableFuture listenableFuture = this.f88231j;
        Class cls = this.f88232k;
        Object obj = this.f88233l;
        if (((obj == null) || ((listenableFuture == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.f88231j = null;
        try {
            th = listenableFuture instanceof InternalFutureFailureAccess ? InternalFutures.m82238a((InternalFutureFailureAccess) listenableFuture) : null;
            objM82126b = th == null ? Futures.m82126b(listenableFuture) : null;
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(listenableFuture.getClass());
                String strValueOf2 = String.valueOf(e3.getClass());
                StringBuilder sb = new StringBuilder(strValueOf.length() + 35 + strValueOf2.length());
                sb.append("Future type ");
                sb.append(strValueOf);
                sb.append(" threw ");
                sb.append(strValueOf2);
                sb.append(" without a cause");
                cause = new NullPointerException(sb.toString());
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            mo81938B(NullnessCasts.m82179a(objM82126b));
            return;
        }
        if (!Platform.m82182a(th, cls)) {
            mo81940D(listenableFuture);
            return;
        }
        try {
            Object objMo81900G = mo81900G(obj, th);
            this.f88232k = null;
            this.f88233l = null;
            mo81901H(objMo81900G);
        } catch (Throwable th2) {
            try {
                mo81939C(th2);
            } finally {
                this.f88232k = null;
                this.f88233l = null;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: y */
    protected String mo81903y() {
        String string;
        ListenableFuture listenableFuture = this.f88231j;
        Class cls = this.f88232k;
        Object obj = this.f88233l;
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
        if (cls == null || obj == null) {
            if (strMo81903y == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strMo81903y.length() != 0 ? strValueOf2.concat(strMo81903y) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(cls);
        String strValueOf4 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 29 + strValueOf3.length() + strValueOf4.length());
        sb2.append(string);
        sb2.append("exceptionType=[");
        sb2.append(strValueOf3);
        sb2.append("], fallback=[");
        sb2.append(strValueOf4);
        sb2.append(C14170v8.i.f104248e);
        return sb2.toString();
    }
}
