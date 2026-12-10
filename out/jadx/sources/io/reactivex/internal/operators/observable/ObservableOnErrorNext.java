package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableOnErrorNext<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Function f173783c;

    /* JADX INFO: renamed from: d */
    final boolean f173784d;

    /* JADX INFO: loaded from: classes9.dex */
    static final class OnErrorNextObserver<T> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final Observer f173785b;

        /* JADX INFO: renamed from: c */
        final Function f173786c;

        /* JADX INFO: renamed from: d */
        final boolean f173787d;

        /* JADX INFO: renamed from: f */
        final SequentialDisposable f173788f = new SequentialDisposable();

        /* JADX INFO: renamed from: g */
        boolean f173789g;

        /* JADX INFO: renamed from: h */
        boolean f173790h;

        OnErrorNextObserver(Observer observer, Function function, boolean z2) {
            this.f173785b = observer;
            this.f173786c = function;
            this.f173787d = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f173788f.m149505a(disposable);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173790h) {
                return;
            }
            this.f173790h = true;
            this.f173789g = true;
            this.f173785b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173789g) {
                if (this.f173790h) {
                    RxJavaPlugins.m150538s(th);
                    return;
                } else {
                    this.f173785b.onError(th);
                    return;
                }
            }
            this.f173789g = true;
            if (this.f173787d && !(th instanceof Exception)) {
                this.f173785b.onError(th);
                return;
            }
            try {
                ObservableSource observableSource = (ObservableSource) this.f173786c.apply(th);
                if (observableSource != null) {
                    observableSource.mo149407b(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th);
                this.f173785b.onError(nullPointerException);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f173785b.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173790h) {
                return;
            }
            this.f173785b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        OnErrorNextObserver onErrorNextObserver = new OnErrorNextObserver(observer, this.f173783c, this.f173784d);
        observer.mo104236a(onErrorNextObserver.f173788f);
        this.f173099b.mo149407b(onErrorNextObserver);
    }
}
