package io.reactivex.internal.operators.single;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ResumeSingleObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class SingleDelayWithObservable<T, U> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174607b;

    /* JADX INFO: renamed from: c */
    final ObservableSource f174608c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class OtherSubscriber<T, U> extends AtomicReference<Disposable> implements Observer<U>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174609b;

        /* JADX INFO: renamed from: c */
        final SingleSource f174610c;

        /* JADX INFO: renamed from: d */
        boolean f174611d;

        OtherSubscriber(SingleObserver singleObserver, SingleSource singleSource) {
            this.f174609b = singleObserver;
            this.f174610c = singleSource;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149491g(this, disposable)) {
                this.f174609b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174611d) {
                return;
            }
            this.f174611d = true;
            this.f174610c.mo149440b(new ResumeSingleObserver(this, this.f174609b));
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174611d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174611d = true;
                this.f174609b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            get().dispose();
            onComplete();
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174608c.mo149407b(new OtherSubscriber(singleObserver, this.f174607b));
    }
}
