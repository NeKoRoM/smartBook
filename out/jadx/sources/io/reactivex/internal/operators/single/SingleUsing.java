package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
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

/* JADX INFO: loaded from: classes.dex */
public final class SingleUsing<T, U> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final Callable f174795b;

    /* JADX INFO: renamed from: c */
    final Function f174796c;

    /* JADX INFO: renamed from: d */
    final Consumer f174797d;

    /* JADX INFO: renamed from: f */
    final boolean f174798f;

    /* JADX INFO: loaded from: classes2.dex */
    static final class UsingSingleObserver<T, U> extends AtomicReference<Object> implements SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174799b;

        /* JADX INFO: renamed from: c */
        final Consumer f174800c;

        /* JADX INFO: renamed from: d */
        final boolean f174801d;

        /* JADX INFO: renamed from: f */
        Disposable f174802f;

        UsingSingleObserver(SingleObserver singleObserver, Object obj, boolean z2, Consumer consumer) {
            super(obj);
            this.f174799b = singleObserver;
            this.f174801d = z2;
            this.f174800c = consumer;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174802f, disposable)) {
                this.f174802f = disposable;
                this.f174799b.mo149442a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150305b() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.f174800c.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174802f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174802f.dispose();
            this.f174802f = DisposableHelper.DISPOSED;
            m150305b();
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174802f = DisposableHelper.DISPOSED;
            if (this.f174801d) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f174800c.accept(andSet);
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.f174799b.onError(th);
            if (this.f174801d) {
                return;
            }
            m150305b();
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174802f = DisposableHelper.DISPOSED;
            if (this.f174801d) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f174800c.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f174799b.onError(th);
                    return;
                }
            }
            this.f174799b.onSuccess(obj);
            if (this.f174801d) {
                return;
            }
            m150305b();
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        try {
            Object objCall = this.f174795b.call();
            try {
                ((SingleSource) ObjectHelper.m149532d(this.f174796c.apply(objCall), "The singleFunction returned a null SingleSource")).mo149440b(new UsingSingleObserver(singleObserver, objCall, this.f174798f, this.f174797d));
            } catch (Throwable th) {
                th = th;
                Exceptions.m149474b(th);
                if (this.f174798f) {
                    try {
                        this.f174797d.accept(objCall);
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        th = new CompositeException(th, th2);
                    }
                }
                EmptyDisposable.m149501p(th, singleObserver);
                if (this.f174798f) {
                    return;
                }
                try {
                    this.f174797d.accept(objCall);
                } catch (Throwable th3) {
                    Exceptions.m149474b(th3);
                    RxJavaPlugins.m150538s(th3);
                }
            }
        } catch (Throwable th4) {
            Exceptions.m149474b(th4);
            EmptyDisposable.m149501p(th4, singleObserver);
        }
    }
}
