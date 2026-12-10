package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public final class MaybeUsing<T, D> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final Callable f172864b;

    /* JADX INFO: renamed from: c */
    final Function f172865c;

    /* JADX INFO: renamed from: d */
    final Consumer f172866d;

    /* JADX INFO: renamed from: f */
    final boolean f172867f;

    /* JADX INFO: loaded from: classes7.dex */
    static final class UsingObserver<T, D> extends AtomicReference<Object> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172868b;

        /* JADX INFO: renamed from: c */
        final Consumer f172869c;

        /* JADX INFO: renamed from: d */
        final boolean f172870d;

        /* JADX INFO: renamed from: f */
        Disposable f172871f;

        UsingObserver(MaybeObserver maybeObserver, Object obj, Consumer consumer, boolean z2) {
            super(obj);
            this.f172868b = maybeObserver;
            this.f172869c = consumer;
            this.f172870d = z2;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172871f, disposable)) {
                this.f172871f = disposable;
                this.f172868b.mo149387a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149930b() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.f172869c.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172871f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172871f.dispose();
            this.f172871f = DisposableHelper.DISPOSED;
            m149930b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172871f = DisposableHelper.DISPOSED;
            if (this.f172870d) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f172869c.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f172868b.onError(th);
                    return;
                }
            }
            this.f172868b.onComplete();
            if (this.f172870d) {
                return;
            }
            m149930b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172871f = DisposableHelper.DISPOSED;
            if (this.f172870d) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f172869c.accept(andSet);
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.f172868b.onError(th);
            if (this.f172870d) {
                return;
            }
            m149930b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172871f = DisposableHelper.DISPOSED;
            if (this.f172870d) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f172869c.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f172868b.onError(th);
                    return;
                }
            }
            this.f172868b.onSuccess(obj);
            if (this.f172870d) {
                return;
            }
            m149930b();
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        try {
            Object objCall = this.f172864b.call();
            try {
                ((MaybeSource) ObjectHelper.m149532d(this.f172865c.apply(objCall), "The sourceSupplier returned a null MaybeSource")).mo149385b(new UsingObserver(maybeObserver, objCall, this.f172866d, this.f172867f));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                if (this.f172867f) {
                    try {
                        this.f172866d.accept(objCall);
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        EmptyDisposable.m149499i(new CompositeException(th, th2), maybeObserver);
                        return;
                    }
                }
                EmptyDisposable.m149499i(th, maybeObserver);
                if (this.f172867f) {
                    return;
                }
                try {
                    this.f172866d.accept(objCall);
                } catch (Throwable th3) {
                    Exceptions.m149474b(th3);
                    RxJavaPlugins.m150538s(th3);
                }
            }
        } catch (Throwable th4) {
            Exceptions.m149474b(th4);
            EmptyDisposable.m149499i(th4, maybeObserver);
        }
    }
}
