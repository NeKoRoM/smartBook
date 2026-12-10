package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableConcatWithCompletable<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final CompletableSource f173347c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class ConcatWithObserver<T> extends AtomicReference<Disposable> implements Observer<T>, CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173348b;

        /* JADX INFO: renamed from: c */
        CompletableSource f173349c;

        /* JADX INFO: renamed from: d */
        boolean f173350d;

        ConcatWithObserver(Observer observer, CompletableSource completableSource) {
            this.f173348b = observer;
            this.f173349c = completableSource;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (!DisposableHelper.m149492i(this, disposable) || this.f173350d) {
                return;
            }
            this.f173348b.mo104236a(this);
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
            if (this.f173350d) {
                this.f173348b.onComplete();
                return;
            }
            this.f173350d = true;
            DisposableHelper.m149489c(this, null);
            CompletableSource completableSource = this.f173349c;
            this.f173349c = null;
            completableSource.mo149356b(this);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173348b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173348b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new ConcatWithObserver(observer, this.f173347c));
    }
}
