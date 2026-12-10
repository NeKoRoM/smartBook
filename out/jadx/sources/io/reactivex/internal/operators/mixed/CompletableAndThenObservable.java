package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class CompletableAndThenObservable<R> extends Observable<R> {

    /* JADX INFO: renamed from: b */
    final CompletableSource f172884b;

    /* JADX INFO: renamed from: c */
    final ObservableSource f172885c;

    /* JADX INFO: loaded from: classes11.dex */
    static final class AndThenObservableObserver<R> extends AtomicReference<Disposable> implements Observer<R>, CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f172886b;

        /* JADX INFO: renamed from: c */
        ObservableSource f172887c;

        AndThenObservableObserver(Observer observer, ObservableSource observableSource) {
            this.f172887c = observableSource;
            this.f172886b = observer;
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
            ObservableSource observableSource = this.f172887c;
            if (observableSource == null) {
                this.f172886b.onComplete();
            } else {
                this.f172887c = null;
                observableSource.mo149407b(this);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f172886b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f172886b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        AndThenObservableObserver andThenObservableObserver = new AndThenObservableObserver(observer, this.f172885c);
        observer.mo104236a(andThenObservableObserver);
        this.f172884b.mo149356b(andThenObservableObserver);
    }
}
