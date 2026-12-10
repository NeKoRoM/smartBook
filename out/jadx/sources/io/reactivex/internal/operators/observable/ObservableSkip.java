package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableSkip<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f174028c;

    /* JADX INFO: loaded from: classes10.dex */
    static final class SkipObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174029b;

        /* JADX INFO: renamed from: c */
        long f174030c;

        /* JADX INFO: renamed from: d */
        Disposable f174031d;

        SkipObserver(Observer observer, long j3) {
            this.f174029b = observer;
            this.f174030c = j3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174031d, disposable)) {
                this.f174031d = disposable;
                this.f174029b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174031d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174031d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174029b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174029b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            long j3 = this.f174030c;
            if (j3 != 0) {
                this.f174030c = j3 - 1;
            } else {
                this.f174029b.onNext(obj);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new SkipObserver(observer, this.f174028c));
    }
}
