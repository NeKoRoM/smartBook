package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableSingleMaybe<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f174016b;

    /* JADX INFO: loaded from: classes5.dex */
    static final class SingleElementObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f174017b;

        /* JADX INFO: renamed from: c */
        Disposable f174018c;

        /* JADX INFO: renamed from: d */
        Object f174019d;

        /* JADX INFO: renamed from: f */
        boolean f174020f;

        SingleElementObserver(MaybeObserver maybeObserver) {
            this.f174017b = maybeObserver;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174018c, disposable)) {
                this.f174018c = disposable;
                this.f174017b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174018c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174018c.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174020f) {
                return;
            }
            this.f174020f = true;
            Object obj = this.f174019d;
            this.f174019d = null;
            if (obj == null) {
                this.f174017b.onComplete();
            } else {
                this.f174017b.onSuccess(obj);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174020f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174020f = true;
                this.f174017b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174020f) {
                return;
            }
            if (this.f174019d == null) {
                this.f174019d = obj;
                return;
            }
            this.f174020f = true;
            this.f174018c.dispose();
            this.f174017b.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }
    }

    public ObservableSingleMaybe(ObservableSource observableSource) {
        this.f174016b = observableSource;
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    public void mo149386c(MaybeObserver maybeObserver) {
        this.f174016b.mo149407b(new SingleElementObserver(maybeObserver));
    }
}
