package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableSkipUntil<T, U> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final ObservableSource f174051c;

    /* JADX INFO: loaded from: classes11.dex */
    final class SkipUntil implements Observer<U> {

        /* JADX INFO: renamed from: b */
        final ArrayCompositeDisposable f174052b;

        /* JADX INFO: renamed from: c */
        final SkipUntilObserver f174053c;

        /* JADX INFO: renamed from: d */
        final SerializedObserver f174054d;

        /* JADX INFO: renamed from: f */
        Disposable f174055f;

        SkipUntil(ArrayCompositeDisposable arrayCompositeDisposable, SkipUntilObserver skipUntilObserver, SerializedObserver serializedObserver) {
            this.f174052b = arrayCompositeDisposable;
            this.f174053c = skipUntilObserver;
            this.f174054d = serializedObserver;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174055f, disposable)) {
                this.f174055f = disposable;
                this.f174052b.m149486a(1, disposable);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174053c.f174060f = true;
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174052b.dispose();
            this.f174054d.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174055f.dispose();
            this.f174053c.f174060f = true;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class SkipUntilObserver<T> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final Observer f174057b;

        /* JADX INFO: renamed from: c */
        final ArrayCompositeDisposable f174058c;

        /* JADX INFO: renamed from: d */
        Disposable f174059d;

        /* JADX INFO: renamed from: f */
        volatile boolean f174060f;

        /* JADX INFO: renamed from: g */
        boolean f174061g;

        SkipUntilObserver(Observer observer, ArrayCompositeDisposable arrayCompositeDisposable) {
            this.f174057b = observer;
            this.f174058c = arrayCompositeDisposable;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174059d, disposable)) {
                this.f174059d = disposable;
                this.f174058c.m149486a(0, disposable);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174058c.dispose();
            this.f174057b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174058c.dispose();
            this.f174057b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174061g) {
                this.f174057b.onNext(obj);
            } else if (this.f174060f) {
                this.f174061g = true;
                this.f174057b.onNext(obj);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        ArrayCompositeDisposable arrayCompositeDisposable = new ArrayCompositeDisposable(2);
        serializedObserver.mo104236a(arrayCompositeDisposable);
        SkipUntilObserver skipUntilObserver = new SkipUntilObserver(serializedObserver, arrayCompositeDisposable);
        this.f174051c.mo149407b(new SkipUntil(arrayCompositeDisposable, skipUntilObserver, serializedObserver));
        this.f173099b.mo149407b(skipUntilObserver);
    }
}
