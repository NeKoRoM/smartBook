package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import io.reactivex.internal.observers.DeferredScalarDisposable;

/* JADX INFO: loaded from: classes9.dex */
public final class MaybeToObservable<T> extends Observable<T> implements HasUpstreamMaybeSource<T> {

    /* JADX INFO: renamed from: b */
    final MaybeSource f172851b;

    /* JADX INFO: loaded from: classes2.dex */
    static final class MaybeToObservableObserver<T> extends DeferredScalarDisposable<T> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: d */
        Disposable f172852d;

        MaybeToObservableObserver(Observer observer) {
            super(observer);
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172852d, disposable)) {
                this.f172852d = disposable;
                this.f170781b.mo104236a(this);
            }
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
        public void dispose() {
            super.dispose();
            this.f172852d.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            m149540b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            m149542e(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            m149541c(obj);
        }
    }

    /* JADX INFO: renamed from: F */
    public static MaybeObserver m149928F(Observer observer) {
        return new MaybeToObservableObserver(observer);
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f172851b.mo149385b(m149928F(observer));
    }
}
