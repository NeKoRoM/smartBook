package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableWithLatestFrom<T, U, R> extends AbstractObservableWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final BiFunction f174351c;

    /* JADX INFO: renamed from: d */
    final ObservableSource f174352d;

    /* JADX INFO: loaded from: classes10.dex */
    static final class WithLatestFromObserver<T, U, R> extends AtomicReference<U> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174353b;

        /* JADX INFO: renamed from: c */
        final BiFunction f174354c;

        /* JADX INFO: renamed from: d */
        final AtomicReference f174355d = new AtomicReference();

        /* JADX INFO: renamed from: f */
        final AtomicReference f174356f = new AtomicReference();

        WithLatestFromObserver(Observer observer, BiFunction biFunction) {
            this.f174353b = observer;
            this.f174354c = biFunction;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f174355d, disposable);
        }

        /* JADX INFO: renamed from: b */
        public void m150236b(Throwable th) {
            DisposableHelper.m149487a(this.f174355d);
            this.f174353b.onError(th);
        }

        /* JADX INFO: renamed from: c */
        public boolean m150237c(Disposable disposable) {
            return DisposableHelper.m149492i(this.f174356f, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b((Disposable) this.f174355d.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f174355d);
            DisposableHelper.m149487a(this.f174356f);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.m149487a(this.f174356f);
            this.f174353b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this.f174356f);
            this.f174353b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            U u2 = get();
            if (u2 != null) {
                try {
                    this.f174353b.onNext(ObjectHelper.m149532d(this.f174354c.apply(obj, u2), "The combiner returned a null value"));
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    dispose();
                    this.f174353b.onError(th);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    final class WithLatestFromOtherObserver implements Observer<U> {

        /* JADX INFO: renamed from: b */
        private final WithLatestFromObserver f174357b;

        WithLatestFromOtherObserver(WithLatestFromObserver withLatestFromObserver) {
            this.f174357b = withLatestFromObserver;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f174357b.m150237c(disposable);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174357b.m150236b(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174357b.lazySet(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        WithLatestFromObserver withLatestFromObserver = new WithLatestFromObserver(serializedObserver, this.f174351c);
        serializedObserver.mo104236a(withLatestFromObserver);
        this.f174352d.mo149407b(new WithLatestFromOtherObserver(withLatestFromObserver));
        this.f173099b.mo149407b(withLatestFromObserver);
    }
}
