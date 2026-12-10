package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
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
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class ObservableUsing<T, D> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final Callable f174229b;

    /* JADX INFO: renamed from: c */
    final Function f174230c;

    /* JADX INFO: renamed from: d */
    final Consumer f174231d;

    /* JADX INFO: renamed from: f */
    final boolean f174232f;

    /* JADX INFO: loaded from: classes5.dex */
    static final class UsingObserver<T, D> extends AtomicBoolean implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174233b;

        /* JADX INFO: renamed from: c */
        final Object f174234c;

        /* JADX INFO: renamed from: d */
        final Consumer f174235d;

        /* JADX INFO: renamed from: f */
        final boolean f174236f;

        /* JADX INFO: renamed from: g */
        Disposable f174237g;

        UsingObserver(Observer observer, Object obj, Consumer consumer, boolean z2) {
            this.f174233b = observer;
            this.f174234c = obj;
            this.f174235d = consumer;
            this.f174236f = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174237g, disposable)) {
                this.f174237g = disposable;
                this.f174233b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150214b() {
            if (compareAndSet(false, true)) {
                try {
                    this.f174235d.accept(this.f174234c);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            m150214b();
            this.f174237g.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (!this.f174236f) {
                this.f174233b.onComplete();
                this.f174237g.dispose();
                m150214b();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f174235d.accept(this.f174234c);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f174233b.onError(th);
                    return;
                }
            }
            this.f174237g.dispose();
            this.f174233b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f174236f) {
                this.f174233b.onError(th);
                this.f174237g.dispose();
                m150214b();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f174235d.accept(this.f174234c);
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.f174237g.dispose();
            this.f174233b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174233b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        try {
            Object objCall = this.f174229b.call();
            try {
                ((ObservableSource) ObjectHelper.m149532d(this.f174230c.apply(objCall), "The sourceSupplier returned a null ObservableSource")).mo149407b(new UsingObserver(observer, objCall, this.f174231d, this.f174232f));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                try {
                    this.f174231d.accept(objCall);
                    EmptyDisposable.m149500n(th, observer);
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    EmptyDisposable.m149500n(new CompositeException(th, th2), observer);
                }
            }
        } catch (Throwable th3) {
            Exceptions.m149474b(th3);
            EmptyDisposable.m149500n(th3, observer);
        }
    }
}
