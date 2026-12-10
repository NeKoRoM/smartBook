package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class ObservableConcatWithSingle<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final SingleSource f173355c;

    /* JADX INFO: loaded from: classes10.dex */
    static final class ConcatWithObserver<T> extends AtomicReference<Disposable> implements Observer<T>, SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173356b;

        /* JADX INFO: renamed from: c */
        SingleSource f173357c;

        /* JADX INFO: renamed from: d */
        boolean f173358d;

        ConcatWithObserver(Observer observer, SingleSource singleSource) {
            this.f173356b = observer;
            this.f173357c = singleSource;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (!DisposableHelper.m149492i(this, disposable) || this.f173358d) {
                return;
            }
            this.f173356b.mo104236a(this);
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
            this.f173358d = true;
            DisposableHelper.m149489c(this, null);
            SingleSource singleSource = this.f173357c;
            this.f173357c = null;
            singleSource.mo149440b(this);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173356b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173356b.onNext(obj);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f173356b.onNext(obj);
            this.f173356b.onComplete();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new ConcatWithObserver(observer, this.f173355c));
    }
}
