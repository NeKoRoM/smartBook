package io.reactivex.internal.operators.observable;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableConcatWithMaybe<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final MaybeSource f173351c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class ConcatWithObserver<T> extends AtomicReference<Disposable> implements Observer<T>, MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173352b;

        /* JADX INFO: renamed from: c */
        MaybeSource f173353c;

        /* JADX INFO: renamed from: d */
        boolean f173354d;

        ConcatWithObserver(Observer observer, MaybeSource maybeSource) {
            this.f173352b = observer;
            this.f173353c = maybeSource;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (!DisposableHelper.m149492i(this, disposable) || this.f173354d) {
                return;
            }
            this.f173352b.mo104236a(this);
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
            if (this.f173354d) {
                this.f173352b.onComplete();
                return;
            }
            this.f173354d = true;
            DisposableHelper.m149489c(this, null);
            MaybeSource maybeSource = this.f173353c;
            this.f173353c = null;
            maybeSource.mo149385b(this);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173352b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173352b.onNext(obj);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f173352b.onNext(obj);
            this.f173352b.onComplete();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new ConcatWithObserver(observer, this.f173351c));
    }
}
