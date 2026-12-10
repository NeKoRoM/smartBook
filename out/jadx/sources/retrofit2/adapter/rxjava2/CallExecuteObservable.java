package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes9.dex */
final class CallExecuteObservable<T> extends Observable<Response<T>> {

    /* JADX INFO: renamed from: b */
    private final Call f187804b;

    private static final class CallDisposable implements Disposable {

        /* JADX INFO: renamed from: b */
        private final Call f187805b;

        /* JADX INFO: renamed from: c */
        private volatile boolean f187806c;

        CallDisposable(Call call) {
            this.f187805b = call;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f187806c;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f187806c = true;
            this.f187805b.cancel();
        }
    }

    CallExecuteObservable(Call call) {
        this.f187804b = call;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        boolean z2;
        Call callClone = this.f187804b.clone();
        CallDisposable callDisposable = new CallDisposable(callClone);
        observer.mo104236a(callDisposable);
        if (callDisposable.mo149435d()) {
            return;
        }
        try {
            Response responseExecute = callClone.execute();
            if (!callDisposable.mo149435d()) {
                observer.onNext(responseExecute);
            }
            if (callDisposable.mo149435d()) {
                return;
            }
            try {
                observer.onComplete();
            } catch (Throwable th) {
                th = th;
                z2 = true;
                Exceptions.m149474b(th);
                if (z2) {
                    RxJavaPlugins.m150538s(th);
                    return;
                }
                if (callDisposable.mo149435d()) {
                    return;
                }
                try {
                    observer.onError(th);
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    RxJavaPlugins.m150538s(new CompositeException(th, th2));
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z2 = false;
        }
    }
}
