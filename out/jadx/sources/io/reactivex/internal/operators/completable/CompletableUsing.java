package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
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

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableUsing<R> extends Completable {

    /* JADX INFO: renamed from: b */
    final Callable f170998b;

    /* JADX INFO: renamed from: c */
    final Function f170999c;

    /* JADX INFO: renamed from: d */
    final Consumer f171000d;

    /* JADX INFO: renamed from: f */
    final boolean f171001f;

    /* JADX INFO: loaded from: classes6.dex */
    static final class UsingObserver<R> extends AtomicReference<Object> implements CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f171002b;

        /* JADX INFO: renamed from: c */
        final Consumer f171003c;

        /* JADX INFO: renamed from: d */
        final boolean f171004d;

        /* JADX INFO: renamed from: f */
        Disposable f171005f;

        UsingObserver(CompletableObserver completableObserver, Object obj, Consumer consumer, boolean z2) {
            super(obj);
            this.f171002b = completableObserver;
            this.f171003c = consumer;
            this.f171004d = z2;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f171005f, disposable)) {
                this.f171005f = disposable;
                this.f171002b.mo149358a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149581b() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.f171003c.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171005f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171005f.dispose();
            this.f171005f = DisposableHelper.DISPOSED;
            m149581b();
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            this.f171005f = DisposableHelper.DISPOSED;
            if (this.f171004d) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f171003c.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f171002b.onError(th);
                    return;
                }
            }
            this.f171002b.onComplete();
            if (this.f171004d) {
                return;
            }
            m149581b();
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f171005f = DisposableHelper.DISPOSED;
            if (this.f171004d) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f171003c.accept(andSet);
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.f171002b.onError(th);
            if (this.f171004d) {
                return;
            }
            m149581b();
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        try {
            Object objCall = this.f170998b.call();
            try {
                ((CompletableSource) ObjectHelper.m149532d(this.f170999c.apply(objCall), "The completableFunction returned a null CompletableSource")).mo149356b(new UsingObserver(completableObserver, objCall, this.f171000d, this.f171001f));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                if (this.f171001f) {
                    try {
                        this.f171000d.accept(objCall);
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        EmptyDisposable.m149498e(new CompositeException(th, th2), completableObserver);
                        return;
                    }
                }
                EmptyDisposable.m149498e(th, completableObserver);
                if (this.f171001f) {
                    return;
                }
                try {
                    this.f171000d.accept(objCall);
                } catch (Throwable th3) {
                    Exceptions.m149474b(th3);
                    RxJavaPlugins.m150538s(th3);
                }
            }
        } catch (Throwable th4) {
            Exceptions.m149474b(th4);
            EmptyDisposable.m149498e(th4, completableObserver);
        }
    }
}
