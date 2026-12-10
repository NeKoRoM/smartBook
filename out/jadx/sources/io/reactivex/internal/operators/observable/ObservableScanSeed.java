package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableScanSeed<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final BiFunction f173973c;

    /* JADX INFO: renamed from: d */
    final Callable f173974d;

    /* JADX INFO: loaded from: classes11.dex */
    static final class ScanSeedObserver<T, R> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173975b;

        /* JADX INFO: renamed from: c */
        final BiFunction f173976c;

        /* JADX INFO: renamed from: d */
        Object f173977d;

        /* JADX INFO: renamed from: f */
        Disposable f173978f;

        /* JADX INFO: renamed from: g */
        boolean f173979g;

        ScanSeedObserver(Observer observer, BiFunction biFunction, Object obj) {
            this.f173975b = observer;
            this.f173976c = biFunction;
            this.f173977d = obj;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173978f, disposable)) {
                this.f173978f = disposable;
                this.f173975b.mo104236a(this);
                this.f173975b.onNext(this.f173977d);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173978f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173978f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173979g) {
                return;
            }
            this.f173979g = true;
            this.f173975b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173979g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173979g = true;
                this.f173975b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173979g) {
                return;
            }
            try {
                Object objM149532d = ObjectHelper.m149532d(this.f173976c.apply(this.f173977d, obj), "The accumulator returned a null value");
                this.f173977d = objM149532d;
                this.f173975b.onNext(objM149532d);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173978f.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        try {
            this.f173099b.mo149407b(new ScanSeedObserver(observer, this.f173973c, ObjectHelper.m149532d(this.f173974d.call(), "The seed supplied is null")));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149500n(th, observer);
        }
    }
}
