package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableLastMaybe<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173715b;

    /* JADX INFO: loaded from: classes7.dex */
    static final class LastObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f173716b;

        /* JADX INFO: renamed from: c */
        Disposable f173717c;

        /* JADX INFO: renamed from: d */
        Object f173718d;

        LastObserver(MaybeObserver maybeObserver) {
            this.f173716b = maybeObserver;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173717c, disposable)) {
                this.f173717c = disposable;
                this.f173716b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173717c == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173717c.dispose();
            this.f173717c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173717c = DisposableHelper.DISPOSED;
            Object obj = this.f173718d;
            if (obj == null) {
                this.f173716b.onComplete();
            } else {
                this.f173718d = null;
                this.f173716b.onSuccess(obj);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173717c = DisposableHelper.DISPOSED;
            this.f173718d = null;
            this.f173716b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173718d = obj;
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f173715b.mo149407b(new LastObserver(maybeObserver));
    }
}
