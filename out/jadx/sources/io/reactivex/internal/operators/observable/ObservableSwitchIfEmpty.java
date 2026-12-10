package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableSwitchIfEmpty<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final ObservableSource f174072c;

    /* JADX INFO: loaded from: classes10.dex */
    static final class SwitchIfEmptyObserver<T> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final Observer f174073b;

        /* JADX INFO: renamed from: c */
        final ObservableSource f174074c;

        /* JADX INFO: renamed from: f */
        boolean f174076f = true;

        /* JADX INFO: renamed from: d */
        final SequentialDisposable f174075d = new SequentialDisposable();

        SwitchIfEmptyObserver(Observer observer, ObservableSource observableSource) {
            this.f174073b = observer;
            this.f174074c = observableSource;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f174075d.m149506b(disposable);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (!this.f174076f) {
                this.f174073b.onComplete();
            } else {
                this.f174076f = false;
                this.f174074c.mo149407b(this);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174073b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174076f) {
                this.f174076f = false;
            }
            this.f174073b.onNext(obj);
        }
    }

    public ObservableSwitchIfEmpty(ObservableSource observableSource, ObservableSource observableSource2) {
        super(observableSource);
        this.f174072c = observableSource2;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SwitchIfEmptyObserver switchIfEmptyObserver = new SwitchIfEmptyObserver(observer, this.f174072c);
        observer.mo104236a(switchIfEmptyObserver.f174075d);
        this.f173099b.mo149407b(switchIfEmptyObserver);
    }
}
