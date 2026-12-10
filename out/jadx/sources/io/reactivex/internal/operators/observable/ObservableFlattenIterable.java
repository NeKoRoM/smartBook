package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public final class ObservableFlattenIterable<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final Function f173559c;

    /* JADX INFO: loaded from: classes10.dex */
    static final class FlattenIterableObserver<T, R> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173560b;

        /* JADX INFO: renamed from: c */
        final Function f173561c;

        /* JADX INFO: renamed from: d */
        Disposable f173562d;

        FlattenIterableObserver(Observer observer, Function function) {
            this.f173560b = observer;
            this.f173561c = function;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173562d, disposable)) {
                this.f173562d = disposable;
                this.f173560b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173562d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173562d.dispose();
            this.f173562d = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            Disposable disposable = this.f173562d;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper) {
                return;
            }
            this.f173562d = disposableHelper;
            this.f173560b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            Disposable disposable = this.f173562d;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173562d = disposableHelper;
                this.f173560b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173562d == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                Iterator<T> it = ((Iterable) this.f173561c.apply(obj)).iterator();
                Observer observer = this.f173560b;
                while (it.hasNext()) {
                    try {
                        try {
                            observer.onNext(ObjectHelper.m149532d(it.next(), "The iterator returned a null value"));
                        } catch (Throwable th) {
                            Exceptions.m149474b(th);
                            this.f173562d.dispose();
                            onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        this.f173562d.dispose();
                        onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                this.f173562d.dispose();
                onError(th3);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new FlattenIterableObserver(observer, this.f173559c));
    }
}
