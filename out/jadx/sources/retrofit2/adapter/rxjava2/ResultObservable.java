package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
final class ResultObservable<T> extends Observable<Result<T>> {

    /* JADX INFO: renamed from: b */
    private final Observable f187809b;

    /* JADX INFO: loaded from: classes14.dex */
    private static class ResultObserver<R> implements Observer<Response<R>> {

        /* JADX INFO: renamed from: b */
        private final Observer f187810b;

        ResultObserver(Observer observer) {
            this.f187810b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f187810b.mo104236a(disposable);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(Response response) {
            this.f187810b.onNext(Result.m165567b(response));
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f187810b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            try {
                this.f187810b.onNext(Result.m165566a(th));
                this.f187810b.onComplete();
            } catch (Throwable th2) {
                try {
                    this.f187810b.onError(th2);
                } catch (Throwable th3) {
                    Exceptions.m149474b(th3);
                    RxJavaPlugins.m150538s(new CompositeException(th2, th3));
                }
            }
        }
    }

    ResultObservable(Observable observable) {
        this.f187809b = observable;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f187809b.mo149407b(new ResultObserver(observer));
    }
}
