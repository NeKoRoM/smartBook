package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes9.dex */
public final class CompletableFromObservable<T> extends Completable {

    /* JADX INFO: renamed from: b */
    final ObservableSource f170897b;

    /* JADX INFO: loaded from: classes2.dex */
    static final class CompletableFromObservableObserver<T> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170898b;

        CompletableFromObservableObserver(CompletableObserver completableObserver) {
            this.f170898b = completableObserver;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f170898b.mo149358a(disposable);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f170898b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f170898b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170897b.mo149407b(new CompletableFromObservableObserver(completableObserver));
    }
}
