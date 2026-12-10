package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableElementAtSingle<T> extends Single<T> implements FuseToObservable<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173474b;

    /* JADX INFO: renamed from: c */
    final long f173475c;

    /* JADX INFO: renamed from: d */
    final Object f173476d;

    /* JADX INFO: loaded from: classes13.dex */
    static final class ElementAtObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f173477b;

        /* JADX INFO: renamed from: c */
        final long f173478c;

        /* JADX INFO: renamed from: d */
        final Object f173479d;

        /* JADX INFO: renamed from: f */
        Disposable f173480f;

        /* JADX INFO: renamed from: g */
        long f173481g;

        /* JADX INFO: renamed from: h */
        boolean f173482h;

        ElementAtObserver(SingleObserver singleObserver, long j3, Object obj) {
            this.f173477b = singleObserver;
            this.f173478c = j3;
            this.f173479d = obj;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173480f, disposable)) {
                this.f173480f = disposable;
                this.f173477b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173480f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173480f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173482h) {
                return;
            }
            this.f173482h = true;
            Object obj = this.f173479d;
            if (obj != null) {
                this.f173477b.onSuccess(obj);
            } else {
                this.f173477b.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173482h) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173482h = true;
                this.f173477b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173482h) {
                return;
            }
            long j3 = this.f173481g;
            if (j3 != this.f173478c) {
                this.f173481g = j3 + 1;
                return;
            }
            this.f173482h = true;
            this.f173480f.dispose();
            this.f173477b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    public void mo149441c(SingleObserver singleObserver) {
        this.f173474b.mo149407b(new ElementAtObserver(singleObserver, this.f173475c, this.f173476d));
    }
}
