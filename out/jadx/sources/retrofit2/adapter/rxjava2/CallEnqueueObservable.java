package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
final class CallEnqueueObservable<T> extends Observable<Response<T>> {

    /* JADX INFO: renamed from: b */
    private final Call f187799b;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class CallCallback<T> implements Disposable, Callback<T> {

        /* JADX INFO: renamed from: b */
        private final Call f187800b;

        /* JADX INFO: renamed from: c */
        private final Observer f187801c;

        /* JADX INFO: renamed from: d */
        private volatile boolean f187802d;

        /* JADX INFO: renamed from: f */
        boolean f187803f = false;

        CallCallback(Call call, Observer observer) {
            this.f187800b = call;
            this.f187801c = observer;
        }

        @Override // retrofit2.Callback
        /* JADX INFO: renamed from: a */
        public void mo165444a(Call call, Throwable th) {
            if (call.isCanceled()) {
                return;
            }
            try {
                this.f187801c.onError(th);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                RxJavaPlugins.m150538s(new CompositeException(th, th2));
            }
        }

        @Override // retrofit2.Callback
        /* JADX INFO: renamed from: b */
        public void mo165445b(Call call, Response response) {
            if (this.f187802d) {
                return;
            }
            try {
                this.f187801c.onNext(response);
                if (this.f187802d) {
                    return;
                }
                this.f187803f = true;
                this.f187801c.onComplete();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                if (this.f187803f) {
                    RxJavaPlugins.m150538s(th);
                    return;
                }
                if (this.f187802d) {
                    return;
                }
                try {
                    this.f187801c.onError(th);
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    RxJavaPlugins.m150538s(new CompositeException(th, th2));
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f187802d;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f187802d = true;
            this.f187800b.cancel();
        }
    }

    CallEnqueueObservable(Call call) {
        this.f187799b = call;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        Call callClone = this.f187799b.clone();
        CallCallback callCallback = new CallCallback(callClone, observer);
        observer.mo104236a(callCallback);
        if (callCallback.mo149435d()) {
            return;
        }
        callClone.mo165438k(callCallback);
    }
}
