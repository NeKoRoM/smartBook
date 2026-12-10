package io.reactivex.internal.operators.mixed;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public final class SingleFlatMapObservable<T, R> extends Observable<R> {

    /* JADX INFO: renamed from: b */
    final SingleSource f173095b;

    /* JADX INFO: renamed from: c */
    final Function f173096c;

    /* JADX INFO: loaded from: classes11.dex */
    static final class FlatMapObserver<T, R> extends AtomicReference<Disposable> implements Observer<R>, SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173097b;

        /* JADX INFO: renamed from: c */
        final Function f173098c;

        FlatMapObserver(Observer observer, Function function) {
            this.f173097b = observer;
            this.f173098c = function;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149489c(this, disposable);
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
            this.f173097b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173097b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173097b.onNext(obj);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                ((ObservableSource) ObjectHelper.m149532d(this.f173098c.apply(obj), "The mapper returned a null Publisher")).mo149407b(this);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173097b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        FlatMapObserver flatMapObserver = new FlatMapObserver(observer, this.f173096c);
        observer.mo104236a(flatMapObserver);
        this.f173095b.mo149440b(flatMapObserver);
    }
}
