package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

/* JADX INFO: loaded from: classes9.dex */
final class BodyObservable<T> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    private final Observable f187796b;

    /* JADX INFO: loaded from: classes3.dex */
    private static class BodyObserver<R> implements Observer<Response<R>> {

        /* JADX INFO: renamed from: b */
        private final Observer f187797b;

        /* JADX INFO: renamed from: c */
        private boolean f187798c;

        BodyObserver(Observer observer) {
            this.f187797b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f187797b.mo104236a(disposable);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(Response response) {
            if (response.m165521e()) {
                this.f187797b.onNext(response.m165518a());
                return;
            }
            this.f187798c = true;
            HttpException httpException = new HttpException(response);
            try {
                this.f187797b.onError(httpException);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(new CompositeException(httpException, th));
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f187798c) {
                return;
            }
            this.f187797b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f187798c) {
                this.f187797b.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            RxJavaPlugins.m150538s(assertionError);
        }
    }

    BodyObservable(Observable observable) {
        this.f187796b = observable;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f187796b.mo149407b(new BodyObserver(observer));
    }
}
